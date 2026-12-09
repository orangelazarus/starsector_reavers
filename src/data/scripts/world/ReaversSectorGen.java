package data.scripts.world;

import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorAPI;
import com.fs.starfarer.api.campaign.SectorGeneratorPlugin;
import com.fs.starfarer.api.impl.campaign.shared.SharedData;
import data.scripts.world.systems.ReaverHomeSystem;

public class ReaversSectorGen implements SectorGeneratorPlugin {

    @Override
    public void generate(SectorAPI sector) {
        SharedData.getData().getPersonBountyEventData().addParticipatingFaction("reavers");

        // Generate the Reaver home system
        new ReaverHomeSystem().generate(sector);
    }
}
