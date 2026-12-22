package team.lodestar.lodestone.modules.toolkit.creative_tab;

import com.google.common.collect.ImmutableList;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screens.inventory.*;
import net.minecraft.network.chat.*;
import net.minecraft.util.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.*;
import team.lodestar.lodestone.modules.toolkit.creative_tab.entries.CreativeTabCategoryEntry;
import team.lodestar.lodestone.modules.toolkit.creative_tab.slot.SlotStorage;

import java.util.*;

public class CategorizedCreativeTabHandler {
    
    public static Optional<CategorizedCreativeTab> getOpenCategorizedTab() {
        var selectedTab = CreativeModeInventoryScreen.selectedTab;
        if (selectedTab instanceof CategorizedCreativeTab categorizedTab) {
            return Optional.of(categorizedTab);
        }
        return Optional.empty();
    }

    public static void modifyTab(CreativeModeInventoryScreen.ItemPickerMenu menu) {
        getOpenCategorizedTab().ifPresent(t -> fillMenu(menu, t));
    }

    public static boolean renderSlot(GuiGraphics guiGraphics, Slot slot) {
        var minecraft = Minecraft.getInstance();
        if (!(minecraft.screen instanceof CreativeModeInventoryScreen screen)) {
            return false;
        }
        if (!(slot instanceof CreativeModeInventoryScreen.CustomCreativeSlot)) {
            return false;
        }
        var optional = getOpenCategorizedTab();
        if (optional.isEmpty()) {
            return false;
        }
        var categorizedTab = optional.get();
        var visualInfo = categorizedTab.visualInfo;
        if (visualInfo == null) {
            return false;
        }
        var item = slot.getItem();
        var menu = screen.getMenu();
        int row = menu.getRowIndexForScroll(screen.scrollOffs) + slot.getSlotIndex() / 9;
        int column = slot.getContainerSlot() % 9;
        int itemIndex = row * 9 + column;
        var data = categorizedTab.getSlotStorage(itemIndex);

        var pose = guiGraphics.pose();
        pose.pushPose();
        pose.translate(0.0F, 0.0F, 100.0F);

        int x = slot.x;
        int y = slot.y;
        if (visualInfo.handleSlotRendering(guiGraphics, data, x, y)) {
            pose.popPose();
            return true;
        }

        var header = categorizedTab.getHeader(row);
        if (header != null) {
            drawHeader(guiGraphics, visualInfo, header, row, column, x, y);
            pose.popPose();
            return true;
        }
        else {
            var texture = visualInfo.getEmptySlotTexture(data);
            if (texture.isPresent()) {
                var sprite = minecraft.getGuiSprites().getSprite(texture.get());
                visualInfo.drawEmptySlot(guiGraphics, x, y, sprite);
            }
        }
        pose.popPose();
        return false;
    }

    public static void drawHeader(GuiGraphics guiGraphics, CreativeTabVisualInfo visualInfo, CreativeTabHeader header, int row, int column, int x, int y) {
        var minecraft = Minecraft.getInstance();
        var pose = guiGraphics.pose();
        var texture = visualInfo.getHeaderTexture(header, row, column);
        if (texture.isPresent()) {
            var sprite = minecraft.getGuiSprites().getSprite(texture.get());
            visualInfo.drawHeaderSlot(guiGraphics, x, y, sprite);
        }
        if (column != 0) {
            return;
        }
        var font = minecraft.font;
        var title = header.getHeaderText();
        int headerX = x + 80 - font.width(title) / 2;
        int headerY = y + 1;
        pose.pushPose();
        pose.translate(0.0F, 0.0F, 100.0F);
        visualInfo.drawHeaderText(guiGraphics, font, title, headerX, headerY);
        pose.popPose();
    }

    public static boolean disableSlotHighlight(Slot slot) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen instanceof CreativeModeInventoryScreen) {
            if (!(slot instanceof CreativeModeInventoryScreen.CustomCreativeSlot)) {
                return false;
            }
            if (getOpenCategorizedTab().isEmpty()) {
                return false;
            }
            return slot.getItem().isEmpty();
        }
        return false;
    }

    public static void fillMenu(CreativeModeInventoryScreen.ItemPickerMenu menu, CategorizedCreativeTab tab) {
        var items = menu.items;
        tab.bakeCategoryData(tab);
        items.clear();

        var slots = tab.slots;
        int mostRecentIndex = 0;
        for (int index : slots.keySet()) {
            var slotStorage = slots.get(index);
            while (mostRecentIndex < slotStorage.getItemIndex()) {
                items.add(ItemStack.EMPTY);
                mostRecentIndex++;
            }
            items.add(slotStorage.getSelectedItem());
            mostRecentIndex++;
        }
    }
}