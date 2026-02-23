package mimimod.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.RupturePower;
import com.megacrit.cardcrawl.powers.StrengthPower;

import java.util.logging.Logger;

import static mimimod.MimiMod.makeID;

public class KimishinuPower extends BasePower {
    public static final String POWER_ID = makeID(KimishinuPower.class.getSimpleName());
    private static final PowerType TYPE = PowerType.BUFF;
    private static final boolean TURN_BASED = false;

    public KimishinuPower(AbstractCreature owner, int amount) {
        super(POWER_ID, TYPE, TURN_BASED, owner, amount);
        this.amount=-1;
    }

    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + 1 + DESCRIPTIONS[1] + (owner.maxHealth-owner.currentHealth) + DESCRIPTIONS[2];
    }


    public void wasHPLost(DamageInfo info, int damageAmount) {
        if (damageAmount > 0) {
            this.updateDescription();
        }
    }

    public int onHeal(int healAmount) {
        if (healAmount>0){
            this.updateDescription();
        }
        return healAmount;
    }

    public float atDamageGive(float damage, DamageInfo.DamageType type) {
        System.out.printf("生命值：%d,%d\n",owner.maxHealth,owner.currentHealth);
        System.out.printf("输入伤害：%f\n",damage);
        System.out.printf("Type：%s\n",type);
        return type == DamageInfo.DamageType.NORMAL ? (damage * (1.0F + 0.01F * (owner.maxHealth-owner.currentHealth))) : damage;
    }

}