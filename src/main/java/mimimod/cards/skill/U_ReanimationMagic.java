package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class U_ReanimationMagic extends BaseCard {
    public static final String ID = makeID(U_ReanimationMagic.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            3
    );

    public U_ReanimationMagic() {
        super(ID, info);
        setCostUpgrade(2);
        setMagic(32,0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.addToBot(new HealAction(p, p, magicNumber));
        //this.addToBot(new HealAction(p, p, p.maxHealth-p.currentHealth));
    }

}
