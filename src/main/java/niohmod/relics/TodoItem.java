package niohmod.relics;

import niohmod.CharacterFile;

import static niohmod.ModFile.makeID;

public class TodoItem extends AbstractEasyRelic {
    public static final String ID = makeID("TodoItem");

    public TodoItem() {
        super(ID, RelicTier.STARTER, LandingSound.FLAT, CharacterFile.Enums.NIOH_COLOR);
    }
}
