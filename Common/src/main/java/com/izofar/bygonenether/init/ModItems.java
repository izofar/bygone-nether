package com.izofar.bygonenether.init;

import com.izofar.bygonenether.item.ModShieldItem;
import com.izofar.bygonenether.item.WarpedEnderpearlItem;
import com.izofar.bygonenether.platform.Platform;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;

public abstract class ModItems {

    public static final Holder<Item> PIGLIN_PRISONER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.PIGLIN_PRISONER);
    public static final Holder<Item> PIGLIN_HUNTER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.PIGLIN_HUNTER);
    public static final Holder<Item> WEX_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.WEX);
    public static final Holder<Item> PIXLIN_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.PIXLIN);
    public static final Holder<Item> WARPED_ENDERMAN_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.WARPED_ENDERMAN);
    public static final Holder<Item> WRAITHER_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.WRAITHER);
    public static final Holder<Item> CORPOR_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.CORPOR);
    public static final Holder<Item> PIGLIN_SKELETON_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.PIGLIN_SKELETON);
    public static final Holder<Item> WITHER_SKELETON_KNIGHT_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.WITHER_SKELETON_KNIGHT);
    public static final Holder<Item> WITHER_SKELETON_HORSE_SPAWN_EGG = ModRegistry.spawnEgg(ModEntityTypes.WITHER_SKELETON_HORSE);

    public static final Holder<Item> COBBLED_BLACKSTONE = ModRegistry.blockItem(ModBlocks.COBBLED_BLACKSTONE);

    public static final Holder<Item> WITHERED_BLACKSTONE = ModRegistry.blockItem(ModBlocks.WITHERED_BLACKSTONE);
    public static final Holder<Item> WITHERED_BLACKSTONE_STAIRS = ModRegistry.blockItem(ModBlocks.WITHERED_BLACKSTONE_STAIRS);
    public static final Holder<Item> WITHERED_BLACKSTONE_SLAB = ModRegistry.blockItem(ModBlocks.WITHERED_BLACKSTONE_SLAB);
    public static final Holder<Item> WITHERED_BLACKSTONE_WALL = ModRegistry.blockItem(ModBlocks.WITHERED_BLACKSTONE_WALL);

    public static final Holder<Item> CRACKED_WITHERED_BLACKSTONE = ModRegistry.blockItem(ModBlocks.CRACKED_WITHERED_BLACKSTONE);
    public static final Holder<Item> CRACKED_WITHERED_BLACKSTONE_STAIRS = ModRegistry.blockItem(ModBlocks.CRACKED_WITHERED_BLACKSTONE_STAIRS);
    public static final Holder<Item> CRACKED_WITHERED_BLACKSTONE_SLAB = ModRegistry.blockItem(ModBlocks.CRACKED_WITHERED_BLACKSTONE_SLAB);
    public static final Holder<Item> CRACKED_WITHERED_BLACKSTONE_WALL = ModRegistry.blockItem(ModBlocks.CRACKED_WITHERED_BLACKSTONE_WALL);

    public static final Holder<Item> WITHERED_BASALT = ModRegistry.blockItem(ModBlocks.WITHERED_BASALT);
    public static final Holder<Item> WITHERED_COAL_BLOCK = ModRegistry.blockItem(ModBlocks.WITHERED_COAL_BLOCK);
    public static final Holder<Item> WITHERED_QUARTZ_BLOCK = ModRegistry.blockItem(ModBlocks.WITHERED_QUARTZ_BLOCK);

    public static final Holder<Item> CHISELED_WITHERED_BLACKSTONE = ModRegistry.blockItem(ModBlocks.CHISELED_WITHERED_BLACKSTONE);
    public static final Holder<Item> WITHERED_DEBRIS = ModRegistry.blockItem(ModBlocks.WITHERED_DEBRIS);
    public static final Holder<Item> SOUL_STONE = ModRegistry.blockItem(ModBlocks.SOUL_STONE);

    public static final Holder<Item> WARPED_NETHER_BRICKS = ModRegistry.blockItem(ModBlocks.WARPED_NETHER_BRICKS);
    public static final Holder<Item> CHISELED_WARPED_NETHER_BRICKS = ModRegistry.blockItem(ModBlocks.CHISELED_WARPED_NETHER_BRICKS);
    public static final Holder<Item> WARPED_NETHER_BRICK_STAIRS = ModRegistry.blockItem(ModBlocks.WARPED_NETHER_BRICK_STAIRS);
    public static final Holder<Item> WARPED_NETHER_BRICK_SLAB = ModRegistry.blockItem(ModBlocks.WARPED_NETHER_BRICK_SLAB);
    public static final Holder<Item> WARPED_NETHER_BRICK_WALL = ModRegistry.blockItem(ModBlocks.WARPED_NETHER_BRICK_WALL);

    public static final ResourceKey<JukeboxSong> WITHER_WALTZ = ModRegistry.key(Registries.JUKEBOX_SONG, "wither_waltz");
    public static final Holder<Item> WITHER_WALTZ_MUSIC_DISC = ModRegistry.item(
            "wither_waltz_music_disc",
            () -> new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(WITHER_WALTZ));
    public static final ResourceKey<JukeboxSong> PIGLIN_PAVANE = ModRegistry.key(Registries.JUKEBOX_SONG, "piglin_pavane");
    public static final Holder<Item> PIGLIN_PAVANE_MUSIC_DISC = ModRegistry.item(
            "piglin_pavane_music_disc",
            () -> new Item.Properties().stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(PIGLIN_PAVANE));
    public static final Holder<Item> WARPED_ENDER_PEARL = ModRegistry.item(
            "warped_ender_pearl",
            WarpedEnderpearlItem::new,
            () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));

    public static final Holder<Item> NETHERITE_BELL = ModRegistry.blockItem(
            ModBlocks.NETHERITE_BELL,
            () -> new Item.Properties().rarity(Rarity.EPIC).fireResistant());
    public static final Holder<Item> GILDED_NETHERITE_SHIELD = ModRegistry.item(
            "gilded_netherite_shield",
            Platform.INSTANCE::createShieldItem,
            () -> ModShieldItem.properties().durability(1512).rarity(Rarity.RARE).fireResistant());

    // Create compatibility: always registered, but only obtainable and listed in the creative tab with Create installed
    public static final Holder<Item> CRUSHED_WITHERED_DEBRIS = ModRegistry.item("crushed_withered_debris", Item.Properties::new);
    public static final Holder<Item> NETHERITE_SCRAP_NUGGET = ModRegistry.item("netherite_scrap_nugget", Item.Properties::new);
    public static final Holder<Item> NETHERITE_SCRAP_INGOT = ModRegistry.item("netherite_scrap_ingot", Item.Properties::new);

    // Quark compatibility, see ModBlocks
    public static final Holder<Item> WITHERED_BLACKSTONE_VERTICAL_SLAB = ModRegistry.blockItem(ModBlocks.WITHERED_BLACKSTONE_VERTICAL_SLAB);
    public static final Holder<Item> CRACKED_WITHERED_BLACKSTONE_VERTICAL_SLAB = ModRegistry.blockItem(ModBlocks.CRACKED_WITHERED_BLACKSTONE_VERTICAL_SLAB);
    public static final Holder<Item> WARPED_NETHER_BRICK_VERTICAL_SLAB = ModRegistry.blockItem(ModBlocks.WARPED_NETHER_BRICK_VERTICAL_SLAB);

    private static final Map<Holder<Item>, String> MOD_COMPATIBILITY_ITEMS = Map.of(
            CRUSHED_WITHERED_DEBRIS, "create",
            NETHERITE_SCRAP_NUGGET, "create",
            NETHERITE_SCRAP_INGOT, "create",
            WITHERED_BLACKSTONE_VERTICAL_SLAB, "quark",
            CRACKED_WITHERED_BLACKSTONE_VERTICAL_SLAB, "quark",
            WARPED_NETHER_BRICK_VERTICAL_SLAB, "quark");

    /** Compatibility items stay out of the creative tab when the mod they belong to isn't installed. */
    public static boolean isHiddenFromCreativeTab(ResourceKey<Item> item) {
        return MOD_COMPATIBILITY_ITEMS.entrySet().stream().anyMatch(entry -> entry.getKey().is(item) && !Platform.INSTANCE.isModLoaded(entry.getValue()));
    }

    public static void register() {}
}
