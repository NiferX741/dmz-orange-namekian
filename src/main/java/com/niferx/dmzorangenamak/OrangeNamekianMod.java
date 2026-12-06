package com.niferx.dmzorangenamak;

import com.dragonminez.common.config.ConfigManager;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLPaths;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(OrangeNamekianMod.MOD_ID)
public class OrangeNamekianMod {
    public static final String MOD_ID = "dmzorangenamak";
    public static final Logger LOGGER = LogManager.getLogger();
    private static final String FORM_MARKER = "\"orangenamakian\"";

    public OrangeNamekianMod() {
        installForm();
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::onCommonSetup);
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            if (ConfigManager.getFormGroup("namekian", "orangenamak") == null) {
                LOGGER.info("Orange Namekian was not in the loaded Namekian forms, reloading DragonMineZ configs");
                ConfigManager.reload();
            }
        });
    }

    private static void installForm() {
        Path dir = FMLPaths.GAMEDIR.get()
                .resolve("config")
                .resolve("dragonminez")
                .resolve("races")
                .resolve("namekian")
                .resolve("forms");
        Path target = dir.resolve("orangenamak.json");
        try {
            Files.createDirectories(dir);
            if (Files.exists(target) && Files.readString(target).contains(FORM_MARKER)) {
                return;
            }
            try (InputStream in = OrangeNamekianMod.class.getResourceAsStream("/dmzorangenamak/orangenamak.json")) {
                if (in == null) {
                    LOGGER.error("Bundled Orange Namekian form is missing from the mod jar");
                    return;
                }
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }
            LOGGER.info("Installed Orange Namekian form at {}", target);
        } catch (IOException e) {
            LOGGER.error("Could not install the Orange Namekian form", e);
        }
    }
}
