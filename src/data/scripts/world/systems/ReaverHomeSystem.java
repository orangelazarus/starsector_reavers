package data.scripts.world.systems;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.procgen.StarAge;
import com.fs.starfarer.api.impl.campaign.procgen.StarSystemGenerator;
import com.fs.starfarer.api.impl.campaign.terrain.AsteroidFieldTerrainPlugin;
import com.fs.starfarer.api.impl.campaign.terrain.DebrisFieldTerrainPlugin;
import com.fs.starfarer.api.util.Misc;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Generates the Reaver home system - a nightmare realm filled with debris and danger
 */
public class ReaverHomeSystem {

    public void generate(SectorAPI sector) {
        StarSystemAPI system = sector.createStarSystem("Corpse Shroud");
        LocationAPI hyper = Global.getSector().getHyperspace();

        system.setBackgroundTextureFilename("graphics/backgrounds/background4.jpg");

        // Create a dying red giant star
        PlanetAPI star = system.initStar("corpse_shroud_star",
                "star_red_giant",
                700f,
                400f);
        system.setLightColor(new Color(255, 100, 100));

        // Set system location - far edge of sector
        system.getLocation().set(20000, 20000);

        // Planet 1: Dead barren world with Reaver "base"
        PlanetAPI mirandaPrime = system.addPlanet("miranda_prime",
                star,
                "Miranda Prime",
                "barren-bombarded",
                0,
                150,
                3000,
                180);
        mirandaPrime.setCustomDescriptionId("miranda_prime_desc");

        // Add massive debris field around the planet - representing destroyed civilization
        system.addRingBand(mirandaPrime, "misc", "rings_asteroids0", 256f, 2, Color.white, 256f, 400, 60f);
        system.addRingBand(mirandaPrime, "misc", "rings_dust0", 256f, 3, Color.white, 256f, 500, 80f);

        // Add asteroid field
        system.addAsteroidBelt(star, 150, 4000, 256, 150, 250, Terrain.ASTEROID_BELT, "Corpse Belt");

        // Create massive debris fields throughout system
        SectorEntityToken debris1 = Misc.addDebrisField(system,
                Misc.random.nextFloat() * 360f,
                3,
                2000f,
                3500f,
                star);
        DebrisFieldTerrainPlugin plugin1 = (DebrisFieldTerrainPlugin) debris1.getTerrainCopy().get(0).getPlugin();
        plugin1.getParams().density = DebrisFieldTerrainPlugin.DebrisFieldParams.DebrisFieldSource.MIXED.maxDensity;

        SectorEntityToken debris2 = Misc.addDebrisField(system,
                Misc.random.nextFloat() * 360f,
                4,
                2500f,
                4500f,
                star);
        DebrisFieldTerrainPlugin plugin2 = (DebrisFieldTerrainPlugin) debris2.getTerrainCopy().get(0).getPlugin();
        plugin2.getParams().density = DebrisFieldTerrainPlugin.DebrisFieldParams.DebrisFieldSource.MIXED.maxDensity;

        SectorEntityToken debris3 = Misc.addDebrisField(system,
                Misc.random.nextFloat() * 360f,
                3,
                3000f,
                5000f,
                star);
        DebrisFieldTerrainPlugin plugin3 = (DebrisFieldTerrainPlugin) debris3.getTerrainCopy().get(0).getPlugin();
        plugin3.getParams().density = DebrisFieldTerrainPlugin.DebrisFieldParams.DebrisFieldSource.MIXED.maxDensity;

        // Add some derelict stations in debris
        SectorEntityToken station1 = system.addCustomEntity("reaver_derelict_1",
                "Abandoned Station",
                "station_side06",
                "neutral");
        station1.setCircularOrbitPointingDown(star, 45, 3800, 200);

        SectorEntityToken station2 = system.addCustomEntity("reaver_derelict_2",
                "Ruined Habitat",
                "station_side03",
                "neutral");
        station2.setCircularOrbitPointingDown(star, 200, 4800, 250);

        // Create jump point at outer edge
        JumpPointAPI jumpPoint = Global.getFactory().createJumpPoint("corpse_shroud_jump", "Corpse Shroud Jump-point");
        jumpPoint.setCircularOrbit(star, 160, 7000, 350);
        jumpPoint.setRelatedPlanet(mirandaPrime);
        system.addEntity(jumpPoint);

        // Add Reaver patrols
        system.addScript(new ReaverFleetSpawnScript(system, mirandaPrime));

        // Add description for the dead world
        system.addTag(Tags.THEME_RUINS);
        system.addTag(Tags.THEME_DERELICT);
        system.addTag(Tags.THEME_UNSAFE);

        // Make system accessible from hyperspace
        system.autogenerateHyperspaceJumpPoints(true, true);
    }
}
