package owiegamer.owies_airport_pack_neoforge.item.custom;

import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.slf4j.Logger;
import owiegamer.owies_airport_pack_neoforge.block.ModBlocks;
import owiegamer.owies_airport_pack_neoforge.component.ModDataComponents;
import owiegamer.owies_airport_pack_neoforge.util.ModTags;

import java.util.List;

public class NumberBrush extends Item {
    public NumberBrush(Properties properties) {
        super(properties);
    }
    private static final Logger LOGGER = LogUtils.getLogger();
    public int number = 0;
    public boolean locked = false;




    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        level.playSound(null, player.blockPosition(),
                SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS);


        if (player.isShiftKeyDown()) {
            if (!level.isClientSide()) {

                number++;
                LogNumber();

                if (number >= 10) {
                    number = 0;
                    LogNumber();
                }


            }
            player.startUsingItem(hand);

            player.displayClientMessage(Component.literal(""+number),true);

            return InteractionResultHolder.success(itemstack);


        }

        return InteractionResultHolder.pass(itemstack);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();
        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();

        if (!level.isClientSide()) {


            switch (number) {
                case 0:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_0.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;
                case 1:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_1.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;
                case 2:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_2.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    break;

                case 3:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_3.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;
                case 4:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_4.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;

                case 5:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_5.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;
                case 6:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_6.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;
                case 7:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_7.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;

                case 8:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_8.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;

                case 9:

                    if (context.getLevel().getBlockState(context.getClickedPos()).is(ModTags.Blocks.UNPAINTABLE)) {
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }
                    else
                    {
                        BlockPos placePos = context.getClickedPos().above();
                        level.setBlockAndUpdate(placePos, ModBlocks.NUMBER_9.get().defaultBlockState());
                        level.playSound(null, context.getClickedPos(), SoundEvents.SLIME_BLOCK_HIT, SoundSource.BLOCKS);
                    }

                    break;



            }



        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        // Return 1 so the item use finish sequence is triggered immediately on the next tick
        return 1000;
    }



    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponets, TooltipFlag tooltipFlag)
    {

            tooltipComponets.add(Component.translatable("tooltip.owies_airport_pack_neoforge.number_brush.tooltip"));


        super.appendHoverText(stack, context, tooltipComponets, tooltipFlag);
    }


    private void LogNumber() {

        LOGGER.debug("The number is " + number);

    }

    private void ShowNumber() {



    }




}
