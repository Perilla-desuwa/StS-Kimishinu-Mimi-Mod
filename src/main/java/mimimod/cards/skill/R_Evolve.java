package mimimod.cards.skill;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.actions.GainMaxHPAction;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class R_Evolve extends BaseCard {
    public static final String ID = makeID(R_Evolve.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );

    public R_Evolve() {
        super(ID, info);
        setExhaust(true);
        setEthereal(true,false);
        setMagic(5);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainMaxHPAction(p,p,(int) (AbstractDungeon.player.maxHealth*0.01F*magicNumber)));
    }

}
