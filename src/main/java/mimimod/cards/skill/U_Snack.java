package mimimod.cards.skill;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.actions.GainMaxHPAction;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class U_Snack extends BaseCard {
    public static final String ID = makeID(U_Snack.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public U_Snack() {
        super(ID, info);
        setCostUpgrade(0);
        setMagic(1, 0);
        setExhaust(true);
    }



    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainMaxHPAction(p,p,magicNumber));
    }

}
