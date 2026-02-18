package mimimod.powers;

import com.badlogic.gdx.graphics.Color;
import com.evacipated.cardcrawl.mod.stslib.powers.interfaces.HealthBarRenderPower;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static mimimod.MimiMod.makeID;


public class MagicScorchPower extends BasePower implements HealthBarRenderPower {
    public static final String POWER_ID = makeID(MagicScorchPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.DEBUFF;
    private static final boolean TURN_BASED = false;

    public MagicScorchPower(AbstractCreature owner, AbstractCreature source, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
    }

    public void updateDescription() {
        if (this.owner != null && !this.owner.isPlayer) {
            this.description = DESCRIPTIONS[2] + this.amount +  DESCRIPTIONS[3];
        } else {
            this.description = DESCRIPTIONS[0] + this.amount +  DESCRIPTIONS[1];
        }
    }

    public void playApplyPowerSfx() {
        CardCrawlGame.sound.play("POWER_POISON", 0.05F);
    }

    public void atStartOfTurn() {
        if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT && !AbstractDungeon.getMonsters().areMonstersBasicallyDead()) {
            this.flash();
            this.playApplyPowerSfx();
            this.addToBot(new LoseHPAction(this.owner, null, amount,  AbstractGameAction.AttackEffect.NONE));
        }
    }

    public void wasHPLost(DamageInfo info, int damageAmount) {
        if (damageAmount > 0 && info.owner == this.owner && this.owner.isPlayer) {
            AbstractPower p = this.owner.getPower(POWER_ID);
            if (p != null) {
                if (p.amount <= damageAmount) {
                    this.addToTop(new RemoveSpecificPowerAction(this.owner,this.owner,POWER_ID));
                } else {
                    p.amount -= damageAmount;
                    p.updateDescription();
                }
            }
        }
    }

    @Override
    public int getHealthBarAmount() {
        return amount;
    }

    @Override
    public Color getColor() {
        return Color.PURPLE;
    }
}
