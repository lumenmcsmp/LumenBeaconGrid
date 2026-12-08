package dev.lumenmc.beacongrid;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Renamed from BeaconGrid: the old config is copied once, never deleted, never overwrites the new one. */
final class ConfigMigration {
	private static final Logger LOGGER = LoggerFactory.getLogger("lumenbeacongrid");

	private ConfigMigration() {
	}

	static boolean migrateLegacy(Path legacy, Path current) {
		if (Files.isRegularFile(current) || !Files.isRegularFile(legacy)) {
			return false;
		}

		try {
			Files.copy(legacy, current);
			return true;
		} catch (IOException e) {
			LOGGER.warn("Could not migrate {}", legacy, e);
			return false;
		}
	}
}
