package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.MagicScorchPower;
import mimimod.util.CardStats;

public class R_Legacy extends BaseCard {
    public static final String ID = makeID(R_Legacy.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.ALL,
            0
    );

    public R_Legacy() {
        super(ID, info);
        setMagic(24, 8);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.flash();
        this.addToBot(new ApplyPowerAction(p, p, new MagicScorchPower(p, p, this.magicNumber), this.magicNumber));
        if (!AbstractDungeon.getMonsters().areMonstersBasicallyDead()) {
            for(AbstractMonster monster : AbstractDungeon.getMonsters().monsters) {
                if (!monster.isDead && !monster.isDying) {
                    this.addToBot(new ApplyPowerAction(monster, p, new MagicScorchPower(monster, p, this.magicNumber), this.magicNumber));
                }
            }
        }
    }
}
