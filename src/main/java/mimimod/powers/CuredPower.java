package mimimod.powers;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import mimimod.actions.GainMaxHPAction;

import static mimimod.MimiMod.makeID;

public class CuredPower extends BasePower {
    public static final String POWER_ID = makeID(CuredPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;
    private static int hploss = 0;

    public CuredPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
    }


    public void wasHPLost(DamageInfo info, int damageAmount) {
        if (info.owner == this.owner) {
            hploss += damageAmount;
            int threshold = 30;
            while (hploss >= threshold) {
                this.flash();
                this.addToTop(new GainMaxHPAction(owner, owner, amount));
                hploss -= threshold;
            }
        }
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];

    }
}