package mimimod.potions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardHelper;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import mimimod.actions.GainMaxHPAction;

import static mimimod.MimiMod.makeID;

public class HealPotion extends BasePotion {
    public static final String ID = makeID(HealPotion.class.getSimpleName());

    private static final Color LIQUID_COLOR = CardHelper.getColor(255, 0, 255);
    private static final Color HYBRID_COLOR = CardHelper.getColor(255, 0, 255);
    private static final Color SPOTS_COLOR = CardHelper.getColor(255, 0, 255);

    public HealPotion() {
        super(ID, 20, PotionRarity.UNCOMMON, PotionSize.BOTTLE, PotionColor.WHITE);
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
            addToBot(new GainMaxHPAction(AbstractDungeon.player,AbstractDungeon.player,potency));
        }
    }
}
