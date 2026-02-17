package niohmod.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import niohmod.powers.MusoukenPower;

import static niohmod.ModFile.makeID;

public class Musouken extends AbstractEasyCard {
    public final static String ID = makeID("Musouken");
    // intellij stuff skill, enemy, rare, , , , , 80, 20

    public Musouken() {
        super(ID, 4, CardType.SKILL, CardRarity.RARE, CardTarget.ENEMY);
        baseMagicNumber = magicNumber = 80;
    }

    public void use(AbstractPlayer p, AbstractMonster m) {
        niohmod.util.Wiz.applyToSelf(new MusoukenPower(p, m, magicNumber));
    }

    @Override
    public void upp() {
        upgradeMagicNumber(20);
    }
}
