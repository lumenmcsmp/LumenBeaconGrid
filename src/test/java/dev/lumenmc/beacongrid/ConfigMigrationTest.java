package dev.lumenmc.beacongrid;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ConfigMigrationTest {
	@Test
	void copiesOldConfigOnceAndKeepsIt(@TempDir Path dir) throws Exception {
		Path old = dir.resolve("beacongrid.json");
		Path now = dir.resolve("lumenbeacongrid.json");
		Files.writeString(old, "{\"radius\":30}");

		assertTrue(ConfigMigration.migrateLegacy(old, now));
		assertEquals("{\"radius\":30}", Files.readString(now));
		assertTrue(Files.exists(old));
	}

	@Test
	void doesNotOverwriteNewConfig(@TempDir Path dir) throws Exception {
		Path old = dir.resolve("beacongrid.json");
		Path now = dir.resolve("lumenbeacongrid.json");
		Files.writeString(old, "old");
		Files.writeString(now, "new");

		assertFalse(ConfigMigration.migrateLegacy(old, now));
		assertEquals("new", Files.readString(now));
	}

	@Test
	void nothingToDoWithoutOldConfig(@TempDir Path dir) {
		assertFalse(ConfigMigration.migrateLegacy(dir.resolve("beacongrid.json"), dir.resolve("lumenbeacongrid.json")));
	}
}
