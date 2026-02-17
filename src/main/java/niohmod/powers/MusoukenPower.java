package niohmod.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static niohmod.ModFile.makeID;

public class MusoukenPower extends AbstractEasyPower {
    public static final String POWER_ID = makeID("MusoukenPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    private AbstractMonster target;
    private int damageAmount;
    private boolean broken = false;

    public MusoukenPower(AbstractCreature owner, AbstractMonster target, int damage) {
        super(POWER_ID, NAME, PowerType.BUFF, false, owner, 1);
        this.target = target;
        this.damageAmount = damage;
        this.amount2 = damage;
        this.isTwoAmount = true;
        updateDescription();
    }

    public void onAfterUseCard(AbstractCard card, AbstractGameAction action) {
        // Break the buff if any card is played
        if (!broken) {
            broken = true;
            this.flash();
            AbstractDungeon.actionManager.addToBottom(
                    new RemoveSpecificPowerAction(this.owner, this.owner, this));
        }
    }

    @Override
    public void atStartOfTurn() {
        if (!broken && this.amount == 1) {
            // Deal damage to the target if not broken
            this.flash();
            if (target != null && !target.isDeadOrEscaped()) {
                AbstractDungeon.actionManager.addToBottom(
                        new DamageAction(
                                target,
                                new DamageInfo(owner, damageAmount, DamageInfo.DamageType.THORNS),
                                AbstractGameAction.AttackEffect.SLASH_HEAVY));
            }
            // Remove power after activation
            AbstractDungeon.actionManager.addToBottom(
                    new RemoveSpecificPowerAction(this.owner, this.owner, this));
        } else if (!broken) {
            // Reduce turn counter
            this.amount--;
            updateDescription();
        }
    }

    @Override
    public void updateDescription() {
        if (target != null) {
            this.description = DESCRIPTIONS[0] + this.damageAmount + DESCRIPTIONS[1] +
                    target.name + DESCRIPTIONS[2];
        } else {
            this.description = DESCRIPTIONS[0] + this.damageAmount + DESCRIPTIONS[3];
        }
    }
}
