package data.scripts;

import com.fs.starfarer.api.BaseModPlugin;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.PluginPick;
import com.fs.starfarer.api.campaign.CampaignPlugin;
import com.fs.starfarer.api.campaign.SectorAPI;
import com.fs.starfarer.api.campaign.SectorGeneratorPlugin;
import data.scripts.world.ReaversSectorGen;

public class ReaversModPlugin extends BaseModPlugin {

    @Override
    public void onApplicationLoad() throws Exception {
        super.onApplicationLoad();
    }

    @Override
    public void onNewGame() {
        super.onNewGame();
        setupReavers();
    }

    @Override
    public void onGameLoad(boolean newGame) {
        super.onGameLoad(newGame);
        setupReavers();
    }

    @Override
    public PluginPick<SectorGeneratorPlugin> pickSectorGenerator() {
        return new PluginPick<SectorGeneratorPlugin>(new ReaversSectorGen(), CampaignPlugin.PickPriority.MOD_GENERAL);
    }

    private void setupReavers() {
        SectorAPI sector = Global.getSector();

        // Make Reavers hostile to everyone
        if (sector.getFaction("reavers") != null) {
            sector.getFaction("reavers").setRelationship("player", -1.0f);
            sector.getFaction("reavers").setRelationship("hegemony", -1.0f);
            sector.getFaction("reavers").setRelationship("tritachyon", -1.0f);
            sector.getFaction("reavers").setRelationship("independent", -1.0f);
            sector.getFaction("reavers").setRelationship("persean", -1.0f);
            sector.getFaction("reavers").setRelationship("luddic_church", -1.0f);
            sector.getFaction("reavers").setRelationship("luddic_path", -1.0f);
            sector.getFaction("reavers").setRelationship("sindrian_diktat", -1.0f);
            sector.getFaction("reavers").setRelationship("pirates", -0.5f);
        }

        // Register listener for debris field spawning
        sector.registerPlugin(new ReaversDebrisSpawnPlugin());
    }
}
