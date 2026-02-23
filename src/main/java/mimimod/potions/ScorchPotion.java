package mimimod.potions;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardHelper;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import mimimod.powers.MagicScorchPower;

import static mimimod.MimiMod.makeID;

public class ScorchPotion extends BasePotion {
    public static final String ID = makeID(ScorchPotion.class.getSimpleName());

    private static final Color LIQUID_COLOR = CardHelper.getColor(255, 0, 255);
    private static final Color HYBRID_COLOR = CardHelper.getColor(255, 0, 255);
    private static final Color SPOTS_COLOR = CardHelper.getColor(255, 0, 255);

    public ScorchPotion() {
        super(ID, 5, PotionRarity.COMMON, PotionSize.BOTTLE, PotionColor.WEAK);
        this.labOutlineColor = new Color(9f/255f, 0f/255f, 115f/255f, 1f);;
        this.isThrown = true;
        this.targetRequired = true;
    }

    @Override
    public String getDescription() {
        return DESCRIPTIONS[0] + potency + DESCRIPTIONS[1];
    }

    @Override
    public void use(AbstractCreature target) {
        if (AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT) {
            addToBot(new ApplyPowerAction(target, AbstractDungeon.player, new MagicScorchPower(target, AbstractDungeon.player, potency), potency));
        }
    }
}
