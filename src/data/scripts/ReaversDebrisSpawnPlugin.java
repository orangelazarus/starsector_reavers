package data.scripts;

import com.fs.starfarer.api.EveryFrameScript;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.impl.campaign.fleets.FleetFactoryV3;
import com.fs.starfarer.api.impl.campaign.fleets.FleetParamsV3;
import com.fs.starfarer.api.impl.campaign.ids.Terrain;
import com.fs.starfarer.api.impl.campaign.terrain.DebrisFieldTerrainPlugin;
import com.fs.starfarer.api.util.Misc;
import com.fs.starfarer.api.util.IntervalUtil;
import org.lwjgl.util.vector.Vector2f;

import java.util.Random;

/**
 * Plugin that spawns Reaver ambush fleets in debris fields
 */
public class ReaversDebrisSpawnPlugin implements EveryFrameScript {

    private IntervalUtil checkInterval = new IntervalUtil(5f, 10f);
    private Random random = new Random();

    @Override
    public void advance(float amount) {
        SectorAPI sector = Global.getSector();
        if (sector == null) return;

        CampaignFleetAPI playerFleet = sector.getPlayerFleet();
        if (playerFleet == null || !playerFleet.isAlive()) return;

        checkInterval.advance(amount);
        if (checkInterval.intervalElapsed()) {
            LocationAPI location = playerFleet.getContainingLocation();
            if (location == null) return;

            // Check if player is near a debris field
            for (CampaignTerrainAPI terrain : location.getTerrainCopy()) {
                if (Terrain.DEBRIS_FIELD.equals(terrain.getType())) {
                    float distance = Misc.getDistance(terrain.getLocation(), playerFleet.getLocation());

                    // If player is within debris field or close to it
                    if (distance < debrisRadius(terrain) + 500f) {
                        // 10% chance per check when near debris field
                        if (random.nextFloat() < 0.1f) {
                            spawnReaverAmbush(location, terrain);
                        }
                    }
                }
            }
        }
    }

    private void spawnReaverAmbush(LocationAPI location, CampaignTerrainAPI debrisField) {
        SectorAPI sector = Global.getSector();
        CampaignFleetAPI playerFleet = sector.getPlayerFleet();

        // Don't spawn if there are already Reaver fleets nearby
        for (CampaignFleetAPI fleet : location.getFleets()) {
            if (fleet.getFaction().getId().equals("reavers")) {
                float distance = Misc.getDistance(fleet.getLocation(), playerFleet.getLocation());
                if (distance < 2000f) {
                    return; // Already have nearby Reavers
                }
            }
        }

        // Spawn Reaver fleet inside the debris field
        Vector2f spawnLocation = getRandomLocationInDebrisField(debrisField);

        FleetParamsV3 params = new FleetParamsV3(
                null, // market
                spawnLocation,
                "reavers",
                null, // route
                FleetTypes.PATROL_MEDIUM,
                30f, // combat
                15f, // freighter
                5f, // tanker
                0f, // transport
                0f, // liner
                5f, // utility
                0.3f // quality bonus
        );

        params.modeOverride = FactionAPI.ShipPickMode.PRIORITY_THEN_ALL;

        CampaignFleetAPI fleet = FleetFactoryV3.createFleet(params);

        if (fleet != null) {
            fleet.setName("Reaver Ambush");
            fleet.setNoFactionInName(true);

            // Make them aggressive and pursue player
            fleet.getMemoryWithoutUpdate().set("$genericHail", false);
            fleet.getMemoryWithoutUpdate().set("$isReaverAmbush", true);

            // Add them to the location
            location.addEntity(fleet);
            fleet.setLocation(spawnLocation.x, spawnLocation.y);

            // Make them immediately pursue the player
            fleet.addAssignment(FleetAssignment.INTERCEPT, playerFleet, 1000f);

            // Add some flavor text if player is close enough to see
            if (Misc.getDistance(playerFleet.getLocation(), spawnLocation) < 1500f) {
                Global.getSector().getCampaignUI().addMessage(
                    "WARNING: Hostile contacts detected in debris field!",
                    Global.getSector().getFaction("reavers").getBaseUIColor()
                );
            }
        }
    }

    private Vector2f getRandomLocationInDebrisField(CampaignTerrainAPI terrain) {
        Random rand = new Random();
        float angle = rand.nextFloat() * 360f;
        float distance = rand.nextFloat() * debrisRadius(terrain) * 0.7f; // Stay within 70% of radius

        float x = terrain.getLocation().x + (float)(Math.cos(Math.toRadians(angle)) * distance);
        float y = terrain.getLocation().y + (float)(Math.sin(Math.toRadians(angle)) * distance);

        return new Vector2f(x, y);
    }

    /** Outer radius of a debris field (terrain entities themselves report a radius of 0). */
    private static float debrisRadius(CampaignTerrainAPI terrain) {
        if (terrain.getPlugin() instanceof DebrisFieldTerrainPlugin) {
            DebrisFieldTerrainPlugin plugin = (DebrisFieldTerrainPlugin) terrain.getPlugin();
            return plugin.getParams().middleRadius + plugin.getParams().bandWidthInEngine / 2f;
        }
        return terrain.getRadius();
    }

    @Override
    public boolean isDone() {
        return false;
    }

    @Override
    public boolean runWhilePaused() {
        return false;
    }
}
