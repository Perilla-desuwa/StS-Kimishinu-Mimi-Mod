package mimimod.cards.power;


import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.EnlightenPower;
import mimimod.util.CardStats;

public class U_Teacher extends BaseCard {
    public static final String ID = makeID(U_Teacher.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public U_Teacher() {
        super(ID, info);
        setInnate(true);
        setCostUpgrade(0);
        setMagic(1);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToTop(new ApplyPowerAction(p, p, new EnlightenPower(p,p,magicNumber)));
    }

}
