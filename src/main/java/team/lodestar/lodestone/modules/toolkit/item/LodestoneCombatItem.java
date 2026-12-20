package team.lodestar.lodestone.modules.toolkit.item;

import net.minecraft.core.*;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import static net.neoforged.neoforge.common.ItemAbilities.SWORD_DIG;
import static team.lodestar.lodestone.modules.toolkit.attribute.BaseItemAttributeRegistry.*;

/**
 * A copy of a sword, without actually being a sword.
 * Minecraft has some hardcoded instanceof SwordItem checks, which we use this to avoid.
 */
public class LodestoneCombatItem extends TieredItem {

    public LodestoneCombatItem(Tier tier, LodestoneItemProperties properties, float attackDamage, float attackSpeed) {
        this(tier, properties.attributes(b -> b.setValue(ATTACK_DAMAGE, attackDamage).setValue(ATTACK_SPEED, attackSpeed)));
    }

    public LodestoneCombatItem(Tier tier, LodestoneItemProperties properties) {
        super(tier, properties);
    }


    @Override
    public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) {
        return !player.isCreative();
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        return true;
    }

    @Override
    public void postHurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
    }

    @Override
    public boolean canPerformAction(ItemStack stack, net.neoforged.neoforge.common.ItemAbility itemAbility) {
        return itemAbility.equals(SWORD_DIG);
    }
}