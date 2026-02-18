package mimimod.cards.power;


import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.PresentPower;
import mimimod.util.CardStats;

public class U_Present extends BaseCard {
    public static final String ID = makeID(U_Present.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            0
    );

    public U_Present() {
        super(ID, info);
        setMagic(1);
        setInnate(false,true);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToTop(new ApplyPowerAction(p, p, new PresentPower(p,magicNumber)));
    }

}
