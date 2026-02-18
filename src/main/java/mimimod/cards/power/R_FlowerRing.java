package mimimod.cards.power;


import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.BarricadePower;
import mimimod.cards.BaseCard;
import mimimod.character.Mimi;
import mimimod.powers.BlockOverflowPower;
import mimimod.util.CardStats;

public class R_FlowerRing extends BaseCard {
    public static final String ID = makeID(R_FlowerRing.class.getSimpleName());
    private static final CardStats info = new CardStats(
            Mimi.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );


    public R_FlowerRing() {
        super(ID, info);
        setCostUpgrade(1);
    }


    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean powerExists = false;

        for(AbstractPower pow : p.powers) {
            if (pow.ID.equals("Barricade")) {
                powerExists = true;
                break;
            }
        }

        if (!powerExists) {
            this.addToBot(new ApplyPowerAction(p, p, new BarricadePower(p)));
        }

        for(AbstractPower pow : p.powers) {
            if (pow.ID.equals(makeID(BlockOverflowPower.class.getSimpleName()))) {
                powerExists = true;
                break;
            }
        }

        if (!powerExists) {
            this.addToBot(new ApplyPowerAction(p, p, new BlockOverflowPower(p,1)));
        }

    }

}
