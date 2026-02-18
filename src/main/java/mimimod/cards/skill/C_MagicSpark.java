package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.MagicScorchPower;
import mimimod.util.CardStats;

public class C_MagicSpark extends BaseCard {
    public static final String ID = makeID(C_MagicSpark.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            0
    );

    public C_MagicSpark() {
        super(ID, info);
        setMagic(6, 3);
        setCustomVar("hurt", 3, 0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.flash();
        this.addToBot(new ApplyPowerAction(p, p, new MagicScorchPower(p, p, customVar("hurt")), customVar("hurt")));
        if (!AbstractDungeon.getMonsters().areMonstersBasicallyDead()) {
                if (!m.isDead && !m.isDying) {
                    this.addToBot(new ApplyPowerAction(m, p, new MagicScorchPower(m, p, this.magicNumber), this.magicNumber));
            }
        }
    }
}
