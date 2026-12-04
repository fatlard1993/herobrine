package justfatlard.herobrine;

import justfatlard.herobrine.manifestation.ManifestationGate;
import justfatlard.herobrine.manifestation.SightingScheduler;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main implements ModInitializer {
	public static final String MOD_ID = "herobrine-justfatlard";
	private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize(){
		SightingScheduler.INSTANCE.arm(ManifestationGate.DEFAULT);

		LOGGER.info("Added Herobrine");
	}
}
