package mimimod.cards.skill;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.actions.DiscardNonzeroAction;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

public class R_Hope extends BaseCard {
    public static final String ID = makeID(R_Hope.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.NONE,
            0
    );

    public R_Hope() {
        super(ID, info);
        setMagic(3,1);
    }


    public void applyPowers() {
        int count = 0;
        for(AbstractCard c : AbstractDungeon.player.hand.group) {
            if (c != this) {
                if (c.costForTurn == 0) {
                    ++count;
                }
            }
        }
        this.baseBlock = count * this.magicNumber;
        super.applyPowers();
        this.rawDescription = cardStrings.DESCRIPTION + cardStrings.EXTENDED_DESCRIPTION[0];
        this.initializeDescription();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        this.applyPowers();
        this.addToBot(new GainBlockAction(p, p, this.block));
        this.rawDescription = cardStrings.DESCRIPTION;
        this.initializeDescription();
    }

}
