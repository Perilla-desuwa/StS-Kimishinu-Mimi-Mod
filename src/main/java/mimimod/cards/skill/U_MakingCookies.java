package mimimod.cards.skill;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import mimimod.actions.CollectAction;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.util.CardStats;

import java.util.Collections;

public class U_MakingCookies extends BaseCard {
    public static final String ID = makeID(U_MakingCookies.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            1
    );


    public U_MakingCookies() {
        super(ID, info);
        setMagic(20,-5);
    }

    public void applyPowers() {
        int count = (int) ((float) (AbstractDungeon.player.maxHealth - AbstractDungeon.player.currentHealth)
                /AbstractDungeon.player.maxHealth * 100 / magicNumber);
        super.applyPowers();
        if (!this.upgraded) {
            this.rawDescription = cardStrings.DESCRIPTION;
        } else {
            this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        }
        if (count>0){
            this.rawDescription =  this.rawDescription + cardStrings.EXTENDED_DESCRIPTION[0] +
                    String.join("", Collections.nCopies(count," [E]"))
                    + cardStrings.EXTENDED_DESCRIPTION[1];
        }
        this.initializeDescription();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new CollectAction(magicNumber));
        if (!this.upgraded) {
            this.rawDescription = cardStrings.DESCRIPTION;
        } else {
            this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
        }
        this.initializeDescription();
    }

}
