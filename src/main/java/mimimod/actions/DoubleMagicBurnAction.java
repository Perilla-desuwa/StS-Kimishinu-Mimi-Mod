package mimimod.actions;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.powers.MagicScorchPower;

public class DoubleMagicBurnAction extends AbstractGameAction {
    private final int amount;

    public DoubleMagicBurnAction(AbstractCreature target, AbstractCreature source, int amount) {
        this.target = target;
        this.source = source;
        this.actionType = ActionType.DEBUFF;
        this.attackEffect = AttackEffect.FIRE;
        this.amount = amount;
    }

    public void update() {
//        if (AbstractDungeon.player.hasPower(MagicScorchPower.POWER_ID)) {
//            this.addToTop(new ApplyPowerAction(AbstractDungeon.player, this.source,
//                    new MagicScorchPower(AbstractDungeon.player, this.source, AbstractDungeon.player.getPower(MagicScorchPower.POWER_ID).amount * amount),
//                    AbstractDungeon.player.getPower(MagicScorchPower.POWER_ID).amount * amount));
//        }

        if (!AbstractDungeon.getMonsters().areMonstersBasicallyDead()) {
            for (AbstractMonster monster : AbstractDungeon.getMonsters().monsters) {
                if (!monster.isDead && !monster.isDying) {
                    if (monster.hasPower(MagicScorchPower.POWER_ID)) {
                        this.addToTop(new ApplyPowerAction(monster, this.source,
                                new MagicScorchPower(monster, this.source, monster.getPower(MagicScorchPower.POWER_ID).amount * amount),
                                monster.getPower(MagicScorchPower.POWER_ID).amount * amount));
                    }
                }
            }
        }


        this.isDone = true;
    }
}
