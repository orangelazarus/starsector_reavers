package data.scripts;

import com.fs.starfarer.api.BaseModPlugin;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorAPI;
import data.scripts.world.ReaversSectorGen;

public class ReaversModPlugin extends BaseModPlugin {

    @Override
    public void onNewGame() {
        super.onNewGame();
        // Add the Reaver home system to the new sector.
        new ReaversSectorGen().generate(Global.getSector());
        setRelationships();
    }

    @Override
    public void onGameLoad(boolean newGame) {
        super.onGameLoad(newGame);
        setRelationships();

        // Debris-field ambushes: transient, so it is re-added on every load instead of being saved.
        SectorAPI sector = Global.getSector();
        if (!sector.hasTransientScript(ReaversDebrisSpawnPlugin.class)) {
            sector.addTransientScript(new ReaversDebrisSpawnPlugin());
        }
    }

    /** Reavers are hostile to everyone (only slightly less so to pirates). */
    private void setRelationships() {
        FactionAPI reavers = Global.getSector().getFaction("reavers");
        if (reavers == null) return;

        reavers.setRelationship("player", -1.0f);
        reavers.setRelationship("hegemony", -1.0f);
        reavers.setRelationship("tritachyon", -1.0f);
        reavers.setRelationship("independent", -1.0f);
        reavers.setRelationship("persean", -1.0f);
        reavers.setRelationship("luddic_church", -1.0f);
        reavers.setRelationship("luddic_path", -1.0f);
        reavers.setRelationship("sindrian_diktat", -1.0f);
        reavers.setRelationship("pirates", -0.5f);
    }
}
