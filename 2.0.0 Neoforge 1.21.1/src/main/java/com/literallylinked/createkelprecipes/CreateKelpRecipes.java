package com.literallylinked.createkelprecipes;
import com.mojang.logging.LogUtils;
import net.minecraft.Util;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.*;
import org.slf4j.Logger;
import java.util.*;

@Mod("create_kelp_recipes")
public class CreateKelpRecipes {
    public static final String MODID = "create_kelp_recipes";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, MODID);
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATS = DeferredRegister.create(Registries.ARMOR_MATERIAL, MODID);
    public static final List<DeferredItem<Item>> ALL_ITEMS = new ArrayList<>();
    public static final DeferredItem<Item> TAB_ICON = ITEMS.registerSimpleItem("tab_icon", new Item.Properties().stacksTo(1));

    public static final DeferredHolder<MobEffect, MobEffect> SMELLY = EFFECTS.register("smelly", () -> new MobEffect(MobEffectCategory.NEUTRAL, 0x6B842D) {});

    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> KELP_ARMOR = ARMOR_MATS.register("dried_kelp", () -> new ArmorMaterial(
        Util.make(new EnumMap<>(ArmorItem.Type.class), m -> {
            m.put(ArmorItem.Type.BOOTS, 1); m.put(ArmorItem.Type.LEGGINGS, 2);
            m.put(ArmorItem.Type.CHESTPLATE, 3); m.put(ArmorItem.Type.HELMET, 1); m.put(ArmorItem.Type.BODY, 3);
        }), 15, SoundEvents.ARMOR_EQUIP_LEATHER, () -> Ingredient.of(Items.DRIED_KELP),
        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(MODID, "dried_kelp"))), 0.0F, 0.0F));

    private static FoodProperties food(int nut, float sat, int hungerTicks) {
        return new FoodProperties.Builder().nutrition(nut).saturationModifier(sat).alwaysEdible()
            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, hungerTicks, 0), 1.0F).build();
    }

    static {
        ALL_ITEMS.add(ITEMS.registerSimpleItem("incomplete_belt_1", new Item.Properties().stacksTo(1).food(food(4, 0.25F, 160))));
        ALL_ITEMS.add(ITEMS.registerSimpleItem("incomplete_belt_2", new Item.Properties().stacksTo(1).food(food(5, 0.30F, 160))));
        ALL_ITEMS.add(ITEMS.registerSimpleItem("incomplete_belt_3", new Item.Properties().stacksTo(1).food(food(6, 0.35F, 160))));
        ALL_ITEMS.add(ITEMS.registerSimpleItem("single_incomplete_belt_1", new Item.Properties().stacksTo(1).food(food(1, 0.10F, 100))));
        ALL_ITEMS.add(ITEMS.registerSimpleItem("single_incomplete_belt_2", new Item.Properties().stacksTo(1).food(food(2, 0.15F, 100))));
        ALL_ITEMS.add(ITEMS.registerSimpleItem("single_incomplete_belt_3", new Item.Properties().stacksTo(1).food(food(2, 0.20F, 100))));
        ALL_ITEMS.add(ITEMS.register("dried_kelp_helmet", () -> new ArmorItem(KELP_ARMOR, ArmorItem.Type.HELMET, new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(15)))));
        ALL_ITEMS.add(ITEMS.register("dried_kelp_chestplate", () -> new ArmorItem(KELP_ARMOR, ArmorItem.Type.CHESTPLATE, new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(15)))));
        ALL_ITEMS.add(ITEMS.register("dried_kelp_leggings", () -> new ArmorItem(KELP_ARMOR, ArmorItem.Type.LEGGINGS, new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(15)))));
        ALL_ITEMS.add(ITEMS.register("dried_kelp_boots", () -> new ArmorItem(KELP_ARMOR, ArmorItem.Type.BOOTS, new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(15)))));
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("main", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.create_kelp_recipes"))
        .icon(() -> new ItemStack(TAB_ICON.get()))
        .displayItems((p, out) -> ALL_ITEMS.forEach(i -> out.accept(i.get()))).build());

    public CreateKelpRecipes(IEventBus bus) {
        LOGGER.info("[Create: Kelp & Belts] Initializing mod, Bushcraft Dried Kelp Armor, and Smelly effect...");
        ITEMS.register(bus); TABS.register(bus); EFFECTS.register(bus); ARMOR_MATS.register(bus);
        bus.addListener((FMLCommonSetupEvent e) -> LOGGER.info("[Create: Kelp & Belts] Common setup complete!"));
        NeoForge.EVENT_BUS.addListener(CreateKelpRecipes::onPlayerTick);
    }

    private static void onPlayerTick(PlayerTickEvent.Post event) {
        Player p = event.getEntity();
        if (p.level().isClientSide || p.tickCount % 5 != 0) return;
        int pieces = 0;
        for (ItemStack s : p.getArmorSlots())
            if (s.getItem() instanceof ArmorItem a && a.getMaterial().is(KELP_ARMOR.getKey())) pieces++;
        if (pieces > 0) p.addEffect(new MobEffectInstance(SMELLY, 40, pieces - 1, true, false, true));
        MobEffectInstance inst = p.getEffect(SMELLY);
        if (inst == null) return;
        double r = 8.0 + (inst.getAmplifier() * 4.0);
        ServerLevel sl = (ServerLevel) p.level();
        for (Mob m : sl.getEntitiesOfClass(Mob.class, p.getBoundingBox().inflate(r))) {
            Vec3 away = m.position().subtract(p.position()).normalize();
            if (m instanceof Warden w) {
                w.increaseAngerAt(p, 20, true);
                w.getNavigation().moveTo(p, 1.3);
            } else if (m instanceof Wolf wolf) {
                if (wolf.isTame()) {
                    float yaw = wolf.yHeadRot * Mth.DEG_TO_RAD;
                    double fx = -Mth.sin(yaw) * 0.28, fz = Mth.cos(yaw) * 0.28;
                    double sx = Mth.cos(yaw) * 0.14, sz = Mth.sin(yaw) * 0.14;
                    double ey = wolf.getEyeY() - 0.04;
                    sl.sendParticles(ParticleTypes.DRIPPING_WATER, wolf.getX() + fx + sx, ey, wolf.getZ() + fz + sz, 1, 0, 0, 0, 0);
                    sl.sendParticles(ParticleTypes.DRIPPING_WATER, wolf.getX() + fx - sx, ey, wolf.getZ() + fz - sz, 1, 0, 0, 0, 0);
                } else { wolf.setTarget(p); }
            } else if (m instanceof Bee || m instanceof PolarBear) {
                m.setTarget(p);
            } else if (m instanceof Sniffer || m instanceof Hoglin || m instanceof Panda || m instanceof Enemy) {
                if (m.getTarget() == p) m.setTarget(null);
                m.setSprinting(true);
                m.getNavigation().moveTo(m.getX() + away.x * 12, m.getY(), m.getZ() + away.z * 12, 1.85);
            }
        }
    }
}