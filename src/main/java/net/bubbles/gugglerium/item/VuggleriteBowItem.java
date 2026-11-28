package net.bubbles.gugglerium.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.BowItem;

import javax.annotation.Nullable;

public class VuggleriteBowItem extends BowItem {

    public VuggleriteBowItem(Properties properties) {
        super(properties);
    }

    private static final double VUGGLERITE_ARROW_DAMAGE = 3.0F;

    @Override
    protected void shootProjectile(
            LivingEntity shooter,
            Projectile projectileEntity,
            int index,
            float power,
            float uncertainty,
            float angle,
            @Nullable LivingEntity targetOverride
    ) {
        if (projectileEntity instanceof AbstractArrow arrow) {
            arrow.setBaseDamage(VUGGLERITE_ARROW_DAMAGE);
            arrow.igniteForSeconds(5.0f);
        }

        super.shootProjectile(
                shooter,
                projectileEntity,
                index,
                power * 2.0F,
                uncertainty * 0.75F,
                angle,
                targetOverride
        );
    }
}
