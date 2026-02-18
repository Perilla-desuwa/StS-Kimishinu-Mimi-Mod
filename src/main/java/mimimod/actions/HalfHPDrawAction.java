package mimimod.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

public class HalfHPDrawAction extends AbstractGameAction {
    private int draw;
    private int energy;

    public HalfHPDrawAction(AbstractCreature source, int draw, int energy) {
        this.actionType = ActionType.BLOCK;
        this.source = source;
        this.draw = draw;
        this.energy = energy;
    }

    public void update() {
        if (this.source.maxHealth * 0.5F >= this.source.currentHealth) {
            this.addToTop(new DrawCardAction(AbstractDungeon.player, draw));
            this.addToTop(new GainEnergyAction(energy));
        }
        this.isDone = true;
    }
}