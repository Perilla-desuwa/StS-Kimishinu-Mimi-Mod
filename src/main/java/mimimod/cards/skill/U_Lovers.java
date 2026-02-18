package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.BufferPower;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.SacrificePower;
import mimimod.util.CardStats;

public class U_Lovers extends BaseCard {
    public static final String ID = makeID(U_Lovers.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            0
    );

    public U_Lovers() {
        super(ID, info);
        setSelfRetain(false,true);
        setMagic(1);
        setExhaust(true);
    }


    public void use(AbstractPlayer p, AbstractMonster m) {
        this.addToBot(new ApplyPowerAction(p, p, new BufferPower(p, this.magicNumber), this.magicNumber));
    }
}
