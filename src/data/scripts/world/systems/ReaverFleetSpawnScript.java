package data.scripts.world.systems;

import com.fs.starfarer.api.EveryFrameScript;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.impl.campaign.fleets.FleetFactoryV3;
import com.fs.starfarer.api.impl.campaign.fleets.FleetParamsV3;
import com.fs.starfarer.api.util.IntervalUtil;
import com.fs.starfarer.api.util.Misc;
import org.lwjgl.util.vector.Vector2f;

/**
 * Spawns Reaver patrol fleets in their home system
 */
public class ReaverFleetSpawnScript implements EveryFrameScript {

    private StarSystemAPI system;
    private SectorEntityToken planet;
    private IntervalUtil spawnInterval = new IntervalUtil(60f, 120f);

    public ReaverFleetSpawnScript(StarSystemAPI system, SectorEntityToken planet) {
        this.system = system;
        this.planet = planet;
    }

    @Override
    public void advance(float amount) {
        float days = Global.getSector().getClock().convertToDays(amount);
        spawnInterval.advance(days);

        if (spawnInterval.intervalElapsed()) {
            // Count existing Reaver fleets
            int reaverFleets = 0;
            for (CampaignFleetAPI fleet : system.getFleets()) {
                if (fleet.getFaction().getId().equals("reavers")) {
                    reaverFleets++;
                }
            }

            // Maintain 3-5 Reaver fleets in the system
            if (reaverFleets < 5) {
                spawnReaverFleet();
            }
        }
    }

    private void spawnReaverFleet() {
        // Spawn near the planet
        float angle = (float) Math.random() * 360f;
        float distance = 400f + (float) Math.random() * 200f;
        Vector2f loc = Misc.getPointAtRadius(planet.getLocation(), distance);

        FleetParamsV3 params = new FleetParamsV3(
                null,
                loc,
                "reavers",
                null,
                FleetTypes.PATROL_LARGE,
                40f, // combat
                20f, // freighter
                10f, // tanker
                0f, // transport
                0f, // liner
                10f, // utility
                0.5f // quality
        );

        CampaignFleetAPI fleet = FleetFactoryV3.createFleet(params);

        if (fleet != null) {
            system.addEntity(fleet);
            fleet.setLocation(loc.x, loc.y);

            // Set up patrol behavior
            fleet.addAssignment(FleetAssignment.PATROL_SYSTEM, planet, 30f);
            fleet.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, planet, 30f);
        }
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
