package mimimod.cards.attack;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.MagicScorchPower;
import mimimod.util.CardStats;

public class C_MagicBolt extends BaseCard {
    public static final String ID = makeID(C_MagicBolt.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1);

    public C_MagicBolt() {
        super(ID, info);
        setDamage(6,2);
        setMagic(3,1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.SLASH_VERTICAL));
        if (!AbstractDungeon.getMonsters().areMonstersBasicallyDead()) {
            if (!m.isDead && !m.isDying) {
                this.addToBot(new ApplyPowerAction(m, p, new MagicScorchPower(m, p, this.magicNumber), this.magicNumber));
            }
        }
    }
}
