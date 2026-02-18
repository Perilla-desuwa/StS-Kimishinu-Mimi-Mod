package mimimod.actions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.animations.VFXAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.utility.WaitAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.vfx.combat.RipAndTearEffect;

public class DualStrikeAction extends AbstractGameAction {
    private final AbstractCreature target;
    private final AbstractCreature source;
    private final int damage;

    public DualStrikeAction(AbstractCreature target, AbstractCreature source, int damage) {
        this.target = target;
        this.source = source;
        this.damage = damage;
    }

    public void update() {
        if (!Settings.FAST_MODE) {
            this.addToTop(new WaitAction(0.1F));
        }
        addToTop(new DamageAction(target, new DamageInfo(source, damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.NONE));
        addToTop(new DamageAction(target, new DamageInfo(source, damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.NONE));
        if (Settings.FAST_MODE) {
            this.addToTop(new WaitAction(0.05F));
        } else {
            this.addToTop(new WaitAction(0.2F));
        }
        if (this.target != null) {
            this.addToTop(new VFXAction(new RipAndTearEffect(this.target.hb.cX, this.target.hb.cY, Color.RED, Color.GOLD)));
        }
        this.isDone = true;
    }
}