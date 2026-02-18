package mimimod.cards.power;


import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.KimishinuPower;
import mimimod.powers.UndyingPower;
import mimimod.util.CardStats;

public class R_Kimishinu extends BaseCard {
    public static final String ID = makeID(R_Kimishinu.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            1
    );


    public R_Kimishinu() {
        super(ID, info);
        setMagic(1, 0);
        setCostUpgrade(0);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new KimishinuPower(p, magicNumber), magicNumber));
    }

}
