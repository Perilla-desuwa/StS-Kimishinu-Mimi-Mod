package mimimod.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.unique.PoisonLoseHpAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.LocalizedStrings;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static mimimod.MimiMod.makeID;

public class PresentPower extends BasePower {
    public static final String POWER_ID = makeID(PresentPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;
    private static int countThisTurn = 0;

    public PresentPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
    }

    public void atStartOfTurn() {
        countThisTurn = 0;
    }

    public void wasHPLost(DamageInfo info, int damageAmount) {
        if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT &&
                damageAmount >= 0 && info.owner == this.owner) {
            countThisTurn +=1;
        }
        if (countThisTurn==3){
            this.flash();
            this.addToBot(new GainEnergyAction(amount));
        }
    }

    public void updateDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(DESCRIPTIONS[0]);
        for(int i = 0; i < this.amount; ++i) {
            sb.append("[E] ");
        }
        sb.append(LocalizedStrings.PERIOD);
        this.description = sb.toString();
    }
}