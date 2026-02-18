package mimimod.cards.attack;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.defect.RecycleAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.actions.ChantAction;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class U_Chant extends BaseCard {
    public static final String ID = makeID(U_Chant.class.getSimpleName());

    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1);

    public U_Chant() {
        super(ID, info);

        setMagic(5, 2);
        setCustomVar("hurt", 4, 0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(p, new DamageInfo(p, customVar("hurt"), DamageInfo.DamageType.HP_LOSS), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        addToBot(new ChantAction(m, magicNumber));
    }

}
