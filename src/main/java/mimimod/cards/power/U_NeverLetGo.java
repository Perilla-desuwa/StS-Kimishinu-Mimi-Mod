package mimimod.cards.power;


import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.NeverLetGoPower;
import mimimod.util.CardStats;

public class U_NeverLetGo extends BaseCard {
    public static final String ID = makeID(U_NeverLetGo.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            2
    );

    public U_NeverLetGo() {
        super(ID, info);
        setMagic(1, 0);
        setCostUpgrade(1);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToTop(new ApplyPowerAction(p, p, new NeverLetGoPower(p,magicNumber)));
    }

}
