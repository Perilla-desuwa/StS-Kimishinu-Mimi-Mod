package mimimod.cards.power;


import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.CuredPower;
import mimimod.powers.MagicFumePower;
import mimimod.util.CardStats;
import sun.util.resources.es.CurrencyNames_es_DO;

public class U_Bath extends BaseCard {
    public static final String ID = makeID(U_Bath.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public U_Bath() {
        super(ID, info);
        setInnate(false,true);
        setMagic(1, 0);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToTop(new ApplyPowerAction(p, p, new CuredPower(p,magicNumber)));
    }

}
