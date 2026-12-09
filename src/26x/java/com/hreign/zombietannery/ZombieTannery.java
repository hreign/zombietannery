package com.hreign.zombietannery;

import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

@Mod(ZombieTannery.MOD_ID)
public final class ZombieTannery {
    public static final String MOD_ID = "zombietannery";

    private static final int MAX_ROTTEN_HIDE_DROP = 2;

    public ZombieTannery(IEventBus modEventBus) {
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
        ModRecipes.SERIALIZERS.register(modEventBus);
        modEventBus.addListener(ZombieTanneryTests::onRegisterGameTests);

        NeoForge.EVENT_BUS.addListener(this::onLivingDrops);
    }

    private void onLivingDrops(LivingDropsEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity instanceof Zombie) || entity.level().isClientSide()) {
            return;
        }
        int count = entity.getRandom().nextInt(MAX_ROTTEN_HIDE_DROP + 1);
        Entity attacker = event.getSource().getEntity();
        if (attacker instanceof LivingEntity living && entity.level() instanceof ServerLevel serverLevel) {
            int looting = EnchantmentHelper.getEnchantmentLevel(
                    serverLevel.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                            .get(Enchantments.LOOTING)
                            .orElseThrow(),
                    living);
            if (looting > 0) {
                count += Math.round(looting * serverLevel.getRandom().nextFloat());
            }
        }
        if (count <= 0) {
            return;
        }

        Level level = entity.level();
        ItemStack hide = new ItemStack(ModItems.ROTTEN_HIDE.get(), count);
        ItemEntity drop = new ItemEntity(level, entity.getX(), entity.getY() + 0.5D, entity.getZ(), hide);
        drop.setDefaultPickUpDelay();
        event.getDrops().add(drop);
    }
}
