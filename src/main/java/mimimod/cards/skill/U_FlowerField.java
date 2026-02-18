package mimimod.cards.skill;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.actions.DoubleMagicBurnAction;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class U_FlowerField extends BaseCard {
    public static final String ID = makeID(U_FlowerField.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.ALL,
            0
    );

    public U_FlowerField() {
        super(ID, info);
        setMagic(1, 1);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.addToBot(new DoubleMagicBurnAction(m, p, magicNumber));
    }
}
