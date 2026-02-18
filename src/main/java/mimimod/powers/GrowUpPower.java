package mimimod.powers;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static mimimod.MimiMod.makeID;

public class GrowUpPower extends BasePower {
    public static final String POWER_ID = makeID(GrowUpPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public GrowUpPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
        this.amount=-1;
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }

    public int onHeal(int healAmount) {
        addToBot(new GainBlockAction(owner, owner, healAmount));
        return healAmount;
    }
    public void atEndOfRound() {
        this.addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, POWER_ID));
    }

}