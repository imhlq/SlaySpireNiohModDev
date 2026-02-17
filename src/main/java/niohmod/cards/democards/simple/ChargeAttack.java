package niohmod.cards.democards.simple;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import niohmod.cards.AbstractEasyCard;
import niohmod.powers.ChargingPower;

import static niohmod.ModFile.makeID;

public class ChargeAttack extends AbstractEasyCard {
    public final static String ID = makeID("ChargeAttack");
    // intellij stuff skill, self, uncommon, , , , , 6, 3

    public ChargeAttack() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF);
        baseMagicNumber = magicNumber = 12;
        baseSecondMagic = secondMagic = 2;
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        niohmod.util.Wiz.applyToSelf(new ChargingPower(p, secondMagic, magicNumber));
    }

    @Override
    public void upp() {
        upgradeMagicNumber(4);
    }
}
