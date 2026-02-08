package boommod;

import boommod.CodakidFiles.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(BoomMod.MODID)
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class BoomMod
{
    public static final String MODID = "buildandboom";
    public static final String MODNAME = "Classic Grenades";
    public static String VERSION = "0.0.1";

    public static BoomMod instance;
    private static final Logger LOGGER = LogManager.getLogger();

    //*********** DECLARE VARIABLES ******************
    public static CustomGrenade myGrenade; // *** static means that the variable belongs to the class *** //

    public BoomMod() {
        // Register the setup method for modloading
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::registerRenderers);
        Codakid.ENTITIES.register(modEventBus);

        //*********** INI+TIALIZE VARIABLES ******************
        myGrenade = new CustomGrenade();


        // ****************** REGISTER ITEMS ******************

        Codakid.registerItem(myGrenade,  "my_grenade");


        // ****************** REGISTER ENTITIES ******************
        Codakid.registerEntity(BoomHelper.ENTITY_GRENADE, "my_grenade");

    }

    public void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {

        // ****************** REGISTER RENDERERS ******************
        event.registerEntityRenderer(BoomHelper.ENTITY_GRENADE, RenderGrenadeCustom::new);

    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event){ Codakid.doItemRegistry(event); }
}
