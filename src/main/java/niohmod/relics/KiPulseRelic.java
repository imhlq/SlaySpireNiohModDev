package niohmod.relics;

import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static niohmod.ModFile.makeID;

public class KiPulseRelic extends AbstractEasyRelic {
    public static final String ID = makeID("KiPulseRelic");
    private static final int CARDS_NEEDED = 3;
    private int cardsPlayed = 0;

    public KiPulseRelic() {
        super(ID, RelicTier.STARTER, LandingSound.MAGICAL);
    }

    @Override
    public void onUseCard(AbstractCard targetCard, com.megacrit.cardcrawl.actions.utility.UseCardAction useCardAction) {
        cardsPlayed++;
        if (cardsPlayed >= CARDS_NEEDED) {
            cardsPlayed = 0;
            this.flash();
            AbstractDungeon.actionManager.addToBottom(new RelicAboveCreatureAction(AbstractDungeon.player, this));
            AbstractDungeon.actionManager.addToBottom(new GainEnergyAction(1));
        }
    }

    @Override
    public void atBattleStart() {
        cardsPlayed = 0;
    }

    @Override
    public void onVictory() {
        cardsPlayed = 0;
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
