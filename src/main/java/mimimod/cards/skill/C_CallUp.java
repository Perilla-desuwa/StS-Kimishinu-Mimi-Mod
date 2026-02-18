package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class C_CallUp extends BaseCard {
    public static final String ID = makeID(C_CallUp.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1
    );


    public C_CallUp() {
        super(ID, info);
        setMagic(2,0);
        setCustomVar("heal",5,2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.addToBot(new HealAction(p, p, customVar("heal")));
        addToBot(new DrawCardAction(p, this.magicNumber));
    }

}
