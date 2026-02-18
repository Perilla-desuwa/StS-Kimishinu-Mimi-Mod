package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.watcher.EndTurnDeathPower;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.TripleDamagePower;
import mimimod.util.CardStats;

public class R_Accomplice extends BaseCard {
    public static final String ID = makeID(R_Accomplice.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.NONE,
            0
    );

    public R_Accomplice() {
        super(ID, info);
        setExhaust(true, true);
        setSelfRetain(false,true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new TripleDamagePower(p,1)));
        addToBot(new ApplyPowerAction(p, p, new EndTurnDeathPower(p)));
    }

}
