package nexis.nexis;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Launch implements ModInitializer {
    public static final String MOD_ID = "nexis";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("---------- NEXIS IS LOADED ------------");
    }
}

