package mimimod.cards.attack;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.MagicScorchPower;
import mimimod.util.CardStats;

public class U_Ari extends BaseCard {
    public static final String ID = makeID(U_Ari.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1);

    public U_Ari() {
        super(ID, info);
        setMagic(7, 3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL),
                AbstractGameAction.AttackEffect.SLASH_VERTICAL));
        this.rawDescription = cardStrings.DESCRIPTION;
        this.initializeDescription();
    }


    public void applyPowers() {
        if (AbstractDungeon.player.hasPower(MagicScorchPower.POWER_ID)) {
            AbstractPower p = AbstractDungeon.player.getPower(MagicScorchPower.POWER_ID);
            this.baseDamage = p.amount + magicNumber;
        } else {
            this.baseDamage = magicNumber;
        }
        super.applyPowers();
        this.rawDescription = cardStrings.DESCRIPTION + cardStrings.EXTENDED_DESCRIPTION[0];
        this.initializeDescription();
    }

    public void calculateCardDamage(AbstractMonster mo) {
        super.calculateCardDamage(mo);
        this.rawDescription = cardStrings.DESCRIPTION + cardStrings.EXTENDED_DESCRIPTION[0];
        this.initializeDescription();
    }
}
