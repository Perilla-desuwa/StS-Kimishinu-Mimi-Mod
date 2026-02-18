package mimimod.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

public class CollectAction extends AbstractGameAction {
    private final int divideAmount;

    public CollectAction(int divideAmountNum) {
        this.duration = Settings.ACTION_DUR_FAST;
        this.divideAmount = divideAmountNum;
    }

    public void update() {
        if (this.duration == Settings.ACTION_DUR_FAST) {
            AbstractDungeon.player.gainEnergy((int) ((float) (AbstractDungeon.player.maxHealth - AbstractDungeon.player.currentHealth) /AbstractDungeon.player.maxHealth * 100 / this.divideAmount));
        }

        this.tickDuration();
    }
}