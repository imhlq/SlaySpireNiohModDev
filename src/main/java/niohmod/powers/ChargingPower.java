package niohmod.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;

import static niohmod.ModFile.makeID;

public class ChargingPower extends AbstractEasyPower {
    public static final String POWER_ID = makeID("ChargingPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    // amount = turns remaining, amount2 = damage to deal
    private int damageAmount;

    public ChargingPower(AbstractCreature owner, int turns, int damage) {
        super(POWER_ID, NAME, PowerType.BUFF, false, owner, turns);
        this.damageAmount = damage;
        this.amount2 = damage;
        this.isTwoAmount = true;
        updateDescription();
    }

    @Override
    public void atStartOfTurn() {
        if (this.amount == 1) {
            // Deal damage to all enemies
            this.flash();
            AbstractDungeon.actionManager.addToBottom(
                    new DamageAllEnemiesAction(
                            null,
                            DamageInfo.createDamageMatrix(damageAmount, true),
                            DamageInfo.DamageType.THORNS,
                            AbstractGameAction.AttackEffect.FIRE));
            // Remove this power
            AbstractDungeon.actionManager.addToBottom(
                    new RemoveSpecificPowerAction(this.owner, this.owner, this));
        } else {
            // Reduce turn counter
            this.amount--;
            updateDescription();
        }
    }

    @Override
    public void updateDescription() {
        if (this.amount == 1) {
            this.description = DESCRIPTIONS[0] + this.damageAmount + DESCRIPTIONS[1];
        } else {
            this.description = DESCRIPTIONS[2] + this.amount + DESCRIPTIONS[3] + this.damageAmount + DESCRIPTIONS[4];
        }
    }
}
