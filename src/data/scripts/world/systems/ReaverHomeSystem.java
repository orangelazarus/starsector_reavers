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

        // Create massive, permanent debris fields throughout the system
        addDebrisField(system, star, 2750f, 750f);
        addDebrisField(system, star, 3500f, 1000f);
        addDebrisField(system, star, 4000f, 1000f);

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

    /** A dense, permanent debris field orbiting the star at the given distance. */
    private static void addDebrisField(StarSystemAPI system, SectorEntityToken star, float orbitRadius, float width) {
        DebrisFieldTerrainPlugin.DebrisFieldParams params = new DebrisFieldTerrainPlugin.DebrisFieldParams(
                width,        // band width
                1f,           // density (max)
                10000000f,    // lasts (days): effectively forever
                0f);          // no glow
        params.source = DebrisFieldTerrainPlugin.DebrisFieldSource.MIXED;
        params.baseSalvageXP = 500;

        SectorEntityToken debris = Misc.addDebrisField(system, params, StarSystemGenerator.random);
        debris.setSensorProfile(1000f);
        debris.setDiscoverable(null);
        debris.setCircularOrbit(star, Misc.random.nextFloat() * 360f, orbitRadius, 250f);
    }
}
