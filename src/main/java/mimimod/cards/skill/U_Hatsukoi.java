package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.unique.MadnessAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class U_Hatsukoi extends BaseCard {
    public static final String ID = makeID(U_Hatsukoi.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            1
    );


    public U_Hatsukoi() {
        super(ID, info);
        setMagic(1, 0);
        setCostUpgrade(0);
        setCustomVar("hurt", 10, 0);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(p, new DamageInfo(p, customVar("hurt"), DamageInfo.DamageType.HP_LOSS),
                AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        addToBot(new MadnessAction());
        addToBot(new DrawCardAction(p, 1));
    }

}
