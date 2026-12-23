package dz.algerianwedding;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import java.util.EnumMap;

@Mod(AlgerianWeddingClothes.MODID)
public class AlgerianWeddingClothes {
    public static final String MODID = "algerianweddingclothes";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);

    private static ArmorMaterial material(String textureName) {
        return new ArmorMaterial() {
            private final EnumMap<EquipmentSlot, Integer> defense = new EnumMap<>(EquipmentSlot.class);
            {
                defense.put(EquipmentSlot.FEET, 1);
                defense.put(EquipmentSlot.LEGS, 2);
                defense.put(EquipmentSlot.CHEST, 3);
                defense.put(EquipmentSlot.HEAD, 1);
            }
            public int getDurabilityForType(ArmorItem.Type type) { return 180; }
            public int getDefenseForType(ArmorItem.Type type) { return defense.getOrDefault(type.getSlot(), 0); }
            public int getEnchantmentValue() { return 12; }
            public SoundEvent getEquipSound() { return net.minecraft.sounds.SoundEvents.ARMOR_EQUIP_LEATHER; }
            public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
            public String getName() { return MODID + ":" + textureName; }
            public float getToughness() { return 0.0F; }
            public float getKnockbackResistance() { return 0.0F; }
        };
    }

    private static RegistryObject<Item> piece(String id, ArmorItem.Type type, ArmorMaterial material) {
        return ITEMS.register(id, () -> new ArmorItem(material, type, new Item.Properties().stacksTo(1)));
    }

    private static void set(String id) {
        ArmorMaterial outfitMaterial = material(id);
        piece(id + "_helmet", ArmorItem.Type.HELMET, outfitMaterial);
        piece(id + "_chestplate", ArmorItem.Type.CHESTPLATE, outfitMaterial);
        piece(id + "_leggings", ArmorItem.Type.LEGGINGS, outfitMaterial);
        piece(id + "_boots", ArmorItem.Type.BOOTS, outfitMaterial);
    }

    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            ITEMS.getEntries().forEach(item -> event.accept(item.get()));
        }
    }

    public AlgerianWeddingClothes() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        set("karakou");
        set("caftan");
        set("chedda");
        set("kabyle");
        set("burnous");
        set("wedding");
        bus.addListener(AlgerianWeddingClothes::addToCreativeTab);
    }
}
