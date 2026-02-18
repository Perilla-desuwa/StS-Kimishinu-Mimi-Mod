package mimimod.powers;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static mimimod.MimiMod.makeID;

public class BlockOverflowPower extends BasePower {
    public static final String POWER_ID = makeID(BlockOverflowPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public BlockOverflowPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
        this.amount=-1;
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }

    public int onHeal(int healAmount) {
        int overflow = healAmount + AbstractDungeon.player.currentHealth - AbstractDungeon.player.maxHealth;
        if (overflow>0){
            addToBot(new GainBlockAction(owner, owner, overflow));
        }
        return healAmount;
    }

}