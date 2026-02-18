package mimimod.cards.attack;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class U_Haru extends BaseCard {
    public static final String ID = makeID(U_Haru.class.getSimpleName());

    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1);

    public U_Haru() {
        super(ID, info);
        setMagic(2,1);
        setDamage(8, 3);
        setCustomVar("hurt", 4, 0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(p, new DamageInfo(p, customVar("hurt"), DamageInfo.DamageType.HP_LOSS),
                AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.SMASH));
        this.addToBot(new ApplyPowerAction(m, p, new VulnerablePower(m, magicNumber, false),
                    magicNumber, true, AbstractGameAction.AttackEffect.NONE));
    }
}
