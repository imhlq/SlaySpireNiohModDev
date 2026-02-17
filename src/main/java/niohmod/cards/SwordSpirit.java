package niohmod.cards;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;

import static niohmod.ModFile.makeID;

public class SwordSpirit extends AbstractEasyCard {
    public final static String ID = makeID("SwordSpirit");
    // intellij stuff skill, all_enemy, uncommon, , , 5, , 1, 1

    public SwordSpirit() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.ALL_ENEMY);
        baseBlock = block = 5;
        baseMagicNumber = magicNumber = 1;
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        // Gain block
        AbstractDungeon.actionManager.addToBottom(new GainBlockAction(p, p, block));

        // Apply Vulnerable to all enemies
        for (AbstractMonster monster : AbstractDungeon.getCurrRoom().monsters.monsters) {
            if (!monster.isDeadOrEscaped()) {
                AbstractDungeon.actionManager.addToBottom(
                        new ApplyPowerAction(monster, p, new VulnerablePower(monster, magicNumber, false)));
            }
        }
    }

    @Override
    public void upp() {
        upgradeBlock(3);
        upgradeMagicNumber(1);
    }
}
