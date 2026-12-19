package net.hecco.subterrous.definition.client.gui.screen.ledger;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.entity.LedgerLecternBlockEntity;
import net.hecco.subterrous.definition.component.QuerySelection;
import net.hecco.subterrous.definition.item.LedgerItem;
import net.hecco.subterrous.definition.networking.c2s.PingInventoryNodesPayload;
import net.hecco.subterrous.definition.networking.c2s.RequestLedgerRefreshPayload;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.GameNarrator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public class LedgerScreen extends Screen {
    protected final ItemStack ledger;
    protected int xOffset;
    protected int yOffset;
    protected ArrayList<ItemCount> itemList;
    protected ArrayList<ItemCount> filteredList = new ArrayList<>();
    protected ArrayList<Block> containers;
    protected Optional<Integer> hoveredSlot;
    protected List<ItemStack> selectedStacks;
    protected int page = 0;
    protected ArrayList<Integer> slotRandomization;
    @Nullable
    protected StyledEditBox searchBox;
    protected String lastSearch = "";
    protected LedgerPageButton forwardButton;
    protected LedgerPageButton backButton;
    protected LedgerQueryButton queryButton;
    protected LedgerRefreshButton refreshButton;
    protected boolean rainbow = false;
    protected int rainbowTick = 0;
    protected long lastUpdateTime = Util.getMillis();
    protected Optional<GlobalPos> lecternPos;

    public LedgerScreen(ItemStack itemStack, List<ItemCount> itemStackList, List<Block> containers, Optional<GlobalPos> lecternPos) {
        super(GameNarrator.NO_TITLE);
        this.ledger = itemStack;
        this.itemList = new ArrayList<>(itemStackList);
        this.containers = new ArrayList<>(containers);
        this.lecternPos = lecternPos;
    }

    public void refresh(List<ItemCount> items, List<Block> containers, Optional<GlobalPos> lecternPos) {
        this.itemList = new ArrayList<>(items);
        this.containers = new ArrayList<>(containers);
        this.lecternPos = lecternPos;
        initData();
    }

    private void initData() {
        hoveredSlot = Optional.empty();
        page = 0;
        //Sorts the shown list based on name, number of components, and stack size
        this.filteredList.addAll(itemList);
        sortFiltered();

        containers.sort(Comparator
                .comparing((Block block) -> block.getName().getString(), String.CASE_INSENSITIVE_ORDER));

        this.updateButtonVisibility();

        this.updateItemList();
    }

    @Override
    protected void init() {
        super.init();
        this.xOffset = (this.width - 146) / 2;
        this.yOffset = (this.height-(180+60))/2;
        this.createMenuControls();
        this.selectedStacks = new ArrayList<>(ledger.getOrDefault(STComponents.QUERY_SELECTION.get(), QuerySelection.EMPTY).stacks());
        String s = this.searchBox != null ? this.searchBox.getValue() : "";
        this.searchBox = new StyledEditBox(this.minecraft.font, xOffset+34, yOffset+18, 74, 14, Component.translatable("itemGroup.search"));
        this.searchBox.setMaxLength(50);
        this.searchBox.setVisible(true);
        this.searchBox.setTextColor(0x89684d);
        this.searchBox.setBordered(false);
        this.searchBox.setValue(s);
        this.searchBox.setHint(Component.translatable("gui.recipebook.search_hint").withStyle(ChatFormatting.ITALIC).withColor(0xd7c59f));

        //Slot texture randomization
        this.slotRandomization = new ArrayList<>();
        for (int i = 0; i < 59; i++) {
            this.slotRandomization.add(this.minecraft.level.random.nextIntBetweenInclusive(1,4));
        }

        initData();
    }

    private void sortFiltered() {
        filteredList.sort(Comparator
                .comparing((ItemCount ic) -> ic.stack().getHoverName().getString(), String.CASE_INSENSITIVE_ORDER)
                .thenComparingInt((ItemCount ic) -> ic.stack.getComponents().size()).reversed()
                .thenComparingInt((ItemCount ic) -> ic.count).reversed());
    }


    public boolean isSelected(ItemStack stack) {
        return selectedStacks.stream().anyMatch(itemStack -> ItemStack.isSameItemSameComponents(stack, itemStack));
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.setFocused(null);
        this.searchBox.render(guiGraphics, mouseX, mouseY, partialTick);

        this.hoveredSlot = Optional.empty();

        if (!this.containers.isEmpty()) {
            //Getting what items from the filtered list it should show this page
            int length = this.filteredList.size();
            int pageStartSlot = this.page * 36;
            int pageEndSlot = Math.min((this.page * 36) + 36, length);

            //Rendering the slot backgrounds and hovering logic
            for (int i = pageStartSlot; i < pageEndSlot; i++) {
                int x = xOffset + 15 + ((i % 6) * 20);
                int y = yOffset + 31 + Math.floorDiv(i % 36, 6) * 20;
                guiGraphics.blitSprite(Subterrous.id("ledger/slot_" + slotRandomization.get(i % slotRandomization.size())), x, y, 20, 20);
                ItemStack stack = this.filteredList.get(i).stack();
                if (isSelected(stack)) {
                    guiGraphics.blitSprite(Subterrous.id("ledger/slot_highlight_" + slotRandomization.get(i % slotRandomization.size())), x, y, 20, 20);
                }
                if (isHovering(x, y, 20, 20, mouseX, mouseY)) {
                    this.hoveredSlot = Optional.of(i);
                }
            }

            //Rendering the items and decorations
            for (int i = pageStartSlot; i < pageEndSlot; i++) {
                ItemCount itemCount = this.filteredList.get(i);
                int x = xOffset + 15 + ((i % 6) * 20);
                int y = yOffset + 31 + Math.floorDiv(i % 36, 6) * 20;
                guiGraphics.renderFakeItem(itemCount.stack, x + 2, y + 2);
                guiGraphics.renderItemDecorations(this.minecraft.font, itemCount.stack, x + 2, y + 2);
                if (itemCount.count != 1 && (this.hoveredSlot.isEmpty() || this.hoveredSlot.get() != i)) {
                    guiGraphics.pose().pushPose();
                    String s = String.valueOf(itemCount.count);
                    if (itemCount.count > 99) {
                        s = "99+";
                    }
                    if (itemCount.count > 999) {
                        s = (itemCount.count / 1000) + "k";
                    }
                    if (itemCount.count > 9999) {
                        s = "9k+";
                    }
                    if (itemCount.count > 9999999) {
                        s = (itemCount.count / 1000000) + "m";
                    }
                    if (itemCount.count > 99999990) {
                        s = "9m+";
                    }
                    guiGraphics.pose().translate(0, 0, 200);
                    int textX = x + 4 + 19 - 2 - font.width(s);
                    int textY = y + 3 + 6 + 3;
                    guiGraphics.drawString(font, s, textX + 1, textY, 0x89684d, false);
                    guiGraphics.drawString(font, s, textX - 1, textY, 0x89684d, false);
                    guiGraphics.drawString(font, s, textX, textY + 1, 0x89684d, false);
                    guiGraphics.drawString(font, s, textX, textY - 1, 0x89684d, false);
                    guiGraphics.drawString(font, s, textX, textY, 0xffffff, false);
                    guiGraphics.pose().popPose();
                }
            }
            if (this.itemList.isEmpty()) {
                //For when no items are found in any relevant nodes
                guiGraphics.drawWordWrap(this.minecraft.font, Component.translatable("tip.subterrous.ledger.no_items_found").withStyle(Style.EMPTY.withItalic(true)), this.xOffset + 18, this.yOffset + 57, 112, 0xb69f7c);
            }
        } else {
            //For when no nodes of the color are found nearby
            guiGraphics.drawWordWrap(this.minecraft.font, Component.translatable("tip.subterrous.ledger.no_nodes_found_nearby").withStyle(Style.EMPTY.withItalic(true)), this.xOffset + 18, this.yOffset + 57, 111, 0xb69f7c);
        }

        //Hovering logic
        if (this.hoveredSlot.isPresent()) {
            List<Component> components = getTooltipFromItem(this.minecraft, this.filteredList.get(this.hoveredSlot.get()).stack);
            components.set(0, components.getFirst().copy().append(Component.literal(" x" + filteredList.get(this.hoveredSlot.get()).count).withStyle(ChatFormatting.GRAY)));
            if (!isSelected(this.filteredList.get(this.hoveredSlot.get()).stack())) {
                components.add(Component.translatable("tooltip.subterrous.ledger.select_item").withStyle(ChatFormatting.GOLD));
            }
            guiGraphics.renderTooltip(this.minecraft.font, components, Optional.empty(), mouseX, mouseY);
        } else if (isHovering(xOffset + 68, yOffset + 153, 14, 14, mouseX, mouseY)) {
            //For displaying containers that are linked
            List<Component> components = new ArrayList<>();
            if (!this.containers.isEmpty()) {
                components.add(Component.translatable("tooltip.subterrous.ledger.querying"));
                Map<Block, Integer> counts = new HashMap<>();
                for (Block block : this.containers) {
                    boolean set = false;
                    for (Map.Entry<Block, Integer> entry : counts.entrySet()) {
                        if (entry.getKey() == block) {
                            entry.setValue(entry.getValue() + 1);
                            set = true;
                        }
                    }
                    if (!set) {
                        counts.put(block, 1);
                    }
                }
                for (Map.Entry<Block, Integer> entry : counts.entrySet()) {
                    components.add(entry.getKey().getName().append(" x" + entry.getValue()).withStyle(ChatFormatting.GRAY));
                }
            } else {
                components.add(Component.translatable("tooltip.subterrous.ledger.no_containers_linked").withStyle(ChatFormatting.RED));
                components.add(Component.translatable("tooltip.subterrous.ledger.link_containers_suggestion").withStyle(ChatFormatting.GRAY));
            }
            guiGraphics.renderTooltip(this.minecraft.font, components, Optional.empty(), mouseX, mouseY);
        } else if (this.refreshButton.isHoveredOrFocused()) {
            List<Component> components = new ArrayList<>();
            components.add(Component.translatable("tooltip.subterrous.ledger.refresh"));
            guiGraphics.renderTooltip(this.minecraft.font, components, Optional.empty(), mouseX, mouseY);
        } else if (this.queryButton.isHoveredOrFocused()) {
            List<Component> components = new ArrayList<>();
            if (LedgerScreen.hasShiftDown()) {
                components.add(Component.translatable("gui.cancel"));
            } else {
                components.add(Component.translatable("tooltip.subterrous.ledger.query"));
                components.add(Component.translatable("tooltip.subterrous.ledger.shift_click_to_cancel").withStyle(ChatFormatting.GRAY));
            }
            guiGraphics.renderTooltip(this.minecraft.font, components, Optional.empty(), mouseX, mouseY);
        }
    }

    protected boolean isHovering(int x, int y, int width, int height, double mouseX, double mouseY) {
        return mouseX >= (double)(x - 1) && mouseX < (double)(x + width + 1) && mouseY >= (double)(y - 1) && mouseY < (double)(y + height + 1);
    }

    @Override
    public void renderBackground(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(guiGraphics);
        if (this.rainbow) {
            //jeb_ easter egg
            if (Util.getMillis() - this.lastUpdateTime > 20) {
                this.rainbowTick++;
                this.lastUpdateTime = Util.getMillis();
            }
            int tint;
            int k = rainbowTick / 25;
            int l = DyeColor.values().length;
            int i1 = k % l;
            int j1 = (k + 1) % l;
            float f = ((float) (rainbowTick % 25) + partialTick) / 25.0F;
            int k1 = Sheep.getColor(DyeColor.byId(i1));
            int l1 = Sheep.getColor(DyeColor.byId(j1));
            tint = FastColor.ARGB32.lerp(f, k1, l1);
            RenderSystem.setShaderColor(FastColor.ARGB32.red(tint)/255f, FastColor.ARGB32.green(tint)/255f, FastColor.ARGB32.blue(tint)/255f, 1);
            guiGraphics.blit(Subterrous.id("textures/gui/ledger/white_ledger.png"), xOffset, yOffset, 0, 0, 146, 180);
            RenderSystem.setShaderColor(1, 1, 1, 1);
        } else {
            ResourceLocation location = ResourceLocation.fromNamespaceAndPath(BuiltInRegistries.ITEM.getKey(this.ledger.getItem()).getNamespace(), "textures/gui/ledger/" + (this.ledger.getItem() instanceof LedgerItem item ? item.getColor() : "red") + "_ledger.png");
            guiGraphics.blit(location, xOffset, yOffset, 0, 0, 146, 180);
        }
        guiGraphics.blit(Subterrous.id("textures/gui/ledger/page.png"), xOffset+5, yOffset-3, 0, 0, 134, 173);
    }

    protected void createMenuControls() {
        if (this.lecternPos.isPresent()) {
            this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, (p_99033_) -> this.onClose()).bounds(this.width / 2 - 100, yOffset + 180 + 10, 98, 20).build());
            this.addRenderableWidget(Button.builder(Component.translatable("lectern.take_book"), (p_99024_) -> {
                NLServices.NETWORK.sendToServer(new PingInventoryNodesPayload(this.ledger, List.of(), this.lecternPos, false));
                this.onClose();
            }).bounds(this.width / 2 + 2, yOffset + 180 + 10, 98, 20).build());
        } else {
            this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, (button) -> this.onClose()).bounds(xOffset, yOffset + 180 + 10, 146, 20).build());
        }
        this.forwardButton = this.addRenderableWidget(new LedgerPageButton(this.xOffset+114, this.yOffset+157, true, (button) -> this.pageForward(), true));
        this.backButton = this.addRenderableWidget(new LedgerPageButton(this.xOffset+23, this.yOffset+157, false, (button) -> this.pageBack(), true));
        this.refreshButton = this.addRenderableWidget(new LedgerRefreshButton(this.xOffset+58, this.yOffset+154, (button) -> {
            NLServices.NETWORK.sendToServer(new RequestLedgerRefreshPayload(this.ledger, this.lecternPos));
        }, true));
        this.queryButton = this.addRenderableWidget(new LedgerQueryButton(this.xOffset+119, this.yOffset+15, (button) -> {
            if (LedgerScreen.hasShiftDown()) {
                NLServices.NETWORK.sendToServer(new PingInventoryNodesPayload(this.ledger, selectedStacks, this.lecternPos, true));
                if (Minecraft.getInstance().player != null && Minecraft.getInstance().player instanceof PlayerLedgerSlotHightlightAccessor data) {
                    data.subterrous$setHighlightedStacks(List.of());
                }
                this.selectedStacks.clear();
            } else {
                NLServices.NETWORK.sendToServer(new PingInventoryNodesPayload(this.ledger, selectedStacks, this.lecternPos, false));
                if (Minecraft.getInstance().level != null && this.lecternPos.isPresent()) {
                    ClientLevel level = Minecraft.getInstance().level;
                    if (level.getBlockEntity(this.lecternPos.get().pos()) instanceof LedgerLecternBlockEntity entity) {
                        entity.setBookPowered(true);
                    }
                }
                if (Minecraft.getInstance().player != null && Minecraft.getInstance().player instanceof PlayerLedgerSlotHightlightAccessor data) {
                    data.subterrous$setHighlightedStacks(selectedStacks);
                }
            }
        }, true));
        this.updateButtonVisibility();
    }

    @Override
    public void onClose() {
        this.minecraft.getSoundManager().playDelayed(SimpleSoundInstance.forUI(STSounds.LEDGER_USE.get(), 1.0F, 0.1f), 2);
        super.onClose();
    }

    private void pageBack() {
        this.page = Math.max(this.page - 1, 0);
        this.updateButtonVisibility();
    }

    private void pageForward() {
        this.page = Math.min(this.page + 1, this.filteredList.size() / 36);
        this.updateButtonVisibility();
    }

    private void updateButtonVisibility() {
        this.forwardButton.visible = this.page < (this.filteredList.size()-1) / 36;
        this.backButton.visible = this.page > 0;
        this.queryButton.visible = this.selectedStacks != null && !this.selectedStacks.isEmpty();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.minecraft.player.isSpectator()) {
            if (this.searchBox.mouseClicked(mouseX, mouseY, button)) {
                this.searchBox.setFocused(true);
                return true;
            } else {
                this.searchBox.setFocused(false);
                if (this.hoveredSlot.isPresent()) {
                    ItemStack stack = this.filteredList.get(this.hoveredSlot.get()).stack();

                    if (!isSelected(stack)) {
                        selectedStacks.add(stack);
                        this.minecraft.getSoundManager().play(SimpleSoundInstance.forUI(STSounds.LEDGER_BUTTON.get(), 1.0F, 0.5f));
                        updateButtonVisibility();
                    }
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!this.minecraft.player.isSpectator()) {
            if (this.searchBox.keyPressed(keyCode, scanCode, modifiers)) {
                checkSearchStringUpdate();
                return true;
            } else if (this.searchBox.isFocused() && keyCode != 256) {
                return true;
            }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char codePoint, int modifiers) {
        if (!this.minecraft.player.isSpectator()) {
            if (this.searchBox.charTyped(codePoint, modifiers)) {
                this.checkSearchStringUpdate();
                return true;
            } else {
                return super.charTyped(codePoint, modifiers);
            }
        } else {
            return false;
        }
    }

    private void checkSearchStringUpdate() {
        String s = this.searchBox.getValue().toLowerCase(Locale.ROOT);
        if (!s.equals(this.lastSearch)) {
            this.updateItemList();
            this.lastSearch = s;
            this.rainbow = !this.rainbow && s.equals("jeb_");
        }
    }

    private void updateItemList() {
        this.page = 0;
        String s = this.searchBox.getValue();
        this.filteredList.clear();
        if (!s.isEmpty()) {
            for (ItemCount count : itemList) {
                if (count.stack.getDisplayName().getString().toLowerCase(Locale.ROOT).contains(s.toLowerCase(Locale.ROOT))) {
                    this.filteredList.add(count);
                }
            }
        } else {
            this.filteredList.addAll(itemList);
        }
        sortFiltered();
        this.updateButtonVisibility();
    }

    public record ItemCount(ItemStack stack, int count) {
        //For recording and showing stacks higher than the stack's max size
        public ItemCount(ItemStack stack, int count) {
            this.stack = stack.copyWithCount(1);
            this.count = count;
        }

        @Override
        public boolean equals(Object obj) {
            return obj instanceof ItemCount(
                    ItemStack stack1, int count1
            ) && ItemStack.isSameItemSameComponents(stack, stack1) && count == count1;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}