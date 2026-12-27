package com.xslrdv.xcraftfeather.event;

import com.xslrdv.xcraftfeather.XCraftFeather;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = XCraftFeather.MODID)
public class ChickenShearEvents {

    private static final String COOLDOWN_KEY = "xcraftfeather:next_shear_time";
    private static final int MIN_COOLDOWN_TICKS = 1200; // 1 minute
    private static final int MAX_COOLDOWN_TICKS = 2400; // 2 minutes
    private static final int MIN_FEATHERS = 1;
    private static final int MAX_FEATHERS = 2;

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof Chicken chicken) || chicken.isBaby()) {
            return;
        }

        ItemStack stack = event.getItemStack();
        if (!stack.is(Tags.Items.TOOLS_SHEAR) || !stack.canPerformAction(ItemAbilities.SHEARS_HARVEST)) {
            return;
        }

        Level level = event.getLevel();
        long currentTime = level.getGameTime();
        long nextShearTime = chicken.getPersistentData().getLongOr(COOLDOWN_KEY, 0L);

        if (currentTime < nextShearTime) {
            return;
        }

        Player player = event.getEntity();

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);

        if (level instanceof ServerLevel serverLevel) {
            long cooldown = serverLevel.getRandom().nextIntBetweenInclusive(MIN_COOLDOWN_TICKS, MAX_COOLDOWN_TICKS);
            chicken.getPersistentData().putLong(COOLDOWN_KEY, currentTime + cooldown);

            int featherCount = serverLevel.getRandom().nextIntBetweenInclusive(MIN_FEATHERS, MAX_FEATHERS);
            chicken.spawnAtLocation(serverLevel, new ItemStack(Items.FEATHER, featherCount));

            serverLevel.playSound(null, chicken, SoundEvents.SHEEP_SHEAR, SoundSource.PLAYERS, 1.0F, 1.0F);

            EquipmentSlot slot = event.getHand() == InteractionHand.MAIN_HAND
                    ? EquipmentSlot.MAINHAND
                    : EquipmentSlot.OFFHAND;
            stack.hurtAndBreak(1, player, slot);
        }
    }
}
