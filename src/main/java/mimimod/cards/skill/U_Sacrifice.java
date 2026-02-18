package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.SacrificePower;
import mimimod.util.CardStats;

public class U_Sacrifice extends BaseCard {
    public static final String ID = makeID(U_Sacrifice.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            1
    );

    public U_Sacrifice() {
        super(ID, info);
        setMagic(1, 1);
    }


    public void use(AbstractPlayer p, AbstractMonster m) {
        this.addToBot(new ApplyPowerAction(p, p, new SacrificePower(p, this.magicNumber), this.magicNumber));
    }
}
