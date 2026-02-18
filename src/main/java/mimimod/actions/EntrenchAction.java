package mimimod.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

public class EntrenchAction extends AbstractGameAction {
    private final AbstractPlayer p;
    private final float amount;
    public EntrenchAction(AbstractPlayer p, float amount) {
        this.duration = Settings.ACTION_DUR_FAST;
        this.p=p;
        this.amount=amount;
    }

    public void update() {
        if (this.duration == Settings.ACTION_DUR_FAST) {
            int heal_amount = (int) ((AbstractDungeon.player.maxHealth - AbstractDungeon.player.currentHealth)*amount);
            this.addToTop(new HealAction(p, p, heal_amount));
        }
        this.tickDuration();
    }
}