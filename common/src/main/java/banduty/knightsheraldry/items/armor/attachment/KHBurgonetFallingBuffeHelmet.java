package banduty.knightsheraldry.items.armor.attachment;

import banduty.knightsheraldry.client.item.armor.KHBurgonetFallingBuffeAttachmentRenderer;
import banduty.stoneycore.client.render.armor.ArmorAttachmentRenderer;
import net.minecraft.world.item.crafting.Ingredient;

public class KHBurgonetFallingBuffeHelmet extends KHHelmetAttachment {
    public KHBurgonetFallingBuffeHelmet(Properties properties, Ingredient ingredient) {
        super(properties, ingredient);
    }

    public KHBurgonetFallingBuffeHelmet(Properties properties, boolean openVisor, Ingredient ingredient) {
        super(properties, openVisor, ingredient);
    }

    @Override
    public ArmorAttachmentRenderer getRenderer() {
        if (this.cachedRenderer == null) {
            this.cachedRenderer = new KHBurgonetFallingBuffeAttachmentRenderer();
        }
        return this.cachedRenderer;
    }
}
