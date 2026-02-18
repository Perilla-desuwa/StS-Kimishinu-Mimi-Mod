//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package mimimod.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DiscardSpecificCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.AbstractCard.CardType;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

public class DiscardNonzeroAction extends AbstractGameAction {
    public DiscardNonzeroAction(AbstractCreature source) {
        this.source = source;
        this.duration = Settings.ACTION_DUR_FAST;
    }

    public void update() {
        if (this.duration == Settings.ACTION_DUR_FAST) {
            for(AbstractCard c : AbstractDungeon.player.hand.group) {
                if (c.costForTurn != 0 && !c.freeToPlayOnce) {
                    this.addToTop(new DiscardSpecificCardAction(c));
                }
            }

            this.isDone = true;
        }

    }
}
