package mimimod.actions;


import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.monsters.beyond.Donu;
import com.megacrit.cardcrawl.unlock.UnlockTracker;
import com.megacrit.cardcrawl.vfx.combat.FlashAtkImgEffect;


public class GainMaxHPAction extends AbstractGameAction {
    private final int increaseHpAmount;

    public GainMaxHPAction(AbstractCreature target, AbstractCreature source, int maxHPAmount) {
        this.setValues(target, source);
        this.increaseHpAmount = maxHPAmount;
        this.actionType = ActionType.DAMAGE;
        this.duration = 0.1F;
    }

    public void update() {
        if (this.duration == 0.1F && this.target != null) {
            AbstractDungeon.player.increaseMaxHp(this.increaseHpAmount, true);
        }
        this.tickDuration();
    }
}
