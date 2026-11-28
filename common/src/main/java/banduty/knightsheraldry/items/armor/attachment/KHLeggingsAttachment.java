package banduty.knightsheraldry.items.armor.attachment;

import banduty.knightsheraldry.client.item.armor.KHLeggingsAttachmentRenderer;
import banduty.stoneycore.client.render.armor.ArmorAttachmentRenderProvider;
import banduty.stoneycore.client.render.armor.ArmorAttachmentRenderer;
import banduty.stoneycore.items.custom.armor.ArmorAttachment;
import banduty.stoneycore.items.custom.hotiron.QuenchItem;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

public class KHLeggingsAttachment extends Item implements ArmorAttachment, ArmorAttachmentRenderProvider, QuenchItem {
    private final Ingredient ingredient;
    boolean overlay;
    int defaultColor;

    public ArmorAttachmentRenderer cachedRenderer;

    public KHLeggingsAttachment(Properties properties, Ingredient ingredient) {
        super(properties);
        this.ingredient = ingredient;
        this.overlay = false;
        this.defaultColor = -1;
    }

    public KHLeggingsAttachment(Properties properties, boolean overlay, int defaultColor, Ingredient ingredient) {
        super(properties);
        this.ingredient = ingredient;
        this.overlay = overlay;
        this.defaultColor = defaultColor;
    }

    @Override
    public boolean isValidRepairItem(ItemStack stack, ItemStack ingredient) {
        return this.ingredient.test(ingredient) || super.isValidRepairItem(stack, ingredient);
    }

    @Override
    public ArmorAttachmentRenderer getRenderer() {
        if (this.cachedRenderer == null) {
            this.cachedRenderer = new KHLeggingsAttachmentRenderer();
        }
        return this.cachedRenderer;
    }

    public int getDefaultColor() {
        return this.defaultColor;
    }

    public boolean hasOverlay() {
        return overlay;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!isFinished(player.getItemInHand(hand))) return InteractionResultHolder.fail(player.getItemInHand(hand));
        return ArmorAttachment.super.use(level, player, hand, ArmorItem.Type.LEGGINGS);
    }

    @Override
    public int getIgniteDuration() {
        return 20 * 30;
    }

    @Override
    public boolean destroysOnQuench() {
        return false;
    }

    @Override
    public boolean canEquip(ItemStack underArmorStack, LivingEntity livingEntity, ItemStack attachmentStack) {
        if (!isFinished(attachmentStack)) return false;
        return ArmorAttachment.super.canEquip(underArmorStack, livingEntity, attachmentStack);
    }
}
