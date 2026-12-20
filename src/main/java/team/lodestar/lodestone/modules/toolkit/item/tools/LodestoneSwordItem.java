package team.lodestar.lodestone.modules.toolkit.item.tools;

import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import team.lodestar.lodestone.modules.toolkit.item.*;

import static team.lodestar.lodestone.modules.toolkit.attribute.BaseItemAttributeRegistry.ATTACK_DAMAGE;
import static team.lodestar.lodestone.modules.toolkit.attribute.BaseItemAttributeRegistry.ATTACK_SPEED;

public class LodestoneSwordItem extends SwordItem {

    public LodestoneSwordItem(Tier tier, LodestoneItemProperties properties, float attackDamage, float attackSpeed) {
        this(tier, properties.attributes(b -> b.setValue(ATTACK_DAMAGE, attackDamage).setValue(ATTACK_SPEED, attackSpeed)));
    }
    public LodestoneSwordItem(Tier tier, LodestoneItemProperties properties) {
        super(tier, properties);
    }
}