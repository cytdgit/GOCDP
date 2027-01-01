package cn.blockforge.generated.gocdeploygocdeploygocd;

import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class NukeRegistry {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, GeneratedMod.MOD_ID);
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, GeneratedMod.MOD_ID);
    private static final DeferredRegister<BlockEntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, GeneratedMod.MOD_ID);
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(BuiltInRegistries.MENU, GeneratedMod.MOD_ID);
    public static final DeferredHolder<Block, NukeBlock> NUKE = BLOCKS.register("goc_nuke", () -> new NukeBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties.of()));
    public static final DeferredHolder<Item, Item> NUKE_ITEM = ITEMS.register("goc_nuke", () -> new BlockItem(NUKE.get(), new Item.Properties()));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NukeBlockEntity>> NUKE_ENTITY = ENTITIES.register("goc_nuke",
            () -> BlockEntityType.Builder.of(NukeBlockEntity::new, NUKE.get()).build(null));
    public static final DeferredHolder<MenuType<?>, MenuType<NukeMenu>> NUKE_MENU = MENUS.register("goc_nuke", () -> IMenuTypeExtension.create(NukeMenu::new));

    public static final DeferredHolder<Item, Item> HAT = ITEMS.register("christmas_hat", ChristmasHat::new);
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GeneratedMod.MOD_ID);
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("gocdp", () ->
            CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.literal("GOCDP"))
                    .icon(() -> NUKE_ITEM.get().getDefaultInstance())
                    .displayItems((parameters, output) -> ITEMS.getEntries().forEach(item -> output.accept(item.get())))
                    .build());

    public static void register(IEventBus bus) {
        ScarBlocks.register(BLOCKS, ITEMS);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        ENTITIES.register(bus);
        MENUS.register(bus);
        TABS.register(bus);
        NukeNetwork.register();
    }
    private NukeRegistry() { }
}
