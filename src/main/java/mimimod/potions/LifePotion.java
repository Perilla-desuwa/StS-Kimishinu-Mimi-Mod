package mimimod.potions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardHelper;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import mimimod.actions.GainMaxHPAction;
import mimimod.powers.MagicScorchPower;

import static mimimod.MimiMod.makeID;

public class LifePotion extends BasePotion {
    public static final String ID = makeID(LifePotion.class.getSimpleName());

    private static final Color LIQUID_COLOR = CardHelper.getColor(255, 0, 255);
    private static final Color HYBRID_COLOR = CardHelper.getColor(255, 0, 255);
    private static final Color SPOTS_COLOR = CardHelper.getColor(255, 0, 255);

    public LifePotion() {
        super(ID, 5, PotionRarity.RARE, PotionSize.BOTTLE, PotionColor.ENERGY);
        this.labOutlineColor = new Color(9f/255f, 0f/255f, 115f/255f, 1f);;
        this.isThrown = false;
    }

    @Override
    public String getDescription() {
        return DESCRIPTIONS[0] + potency + DESCRIPTIONS[1];
    }

    @Override
    public void use(AbstractCreature target) {
        if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT) {
            addToBot(new HealAction(AbstractDungeon.player,AbstractDungeon.player,potency));
        }
    }
}
