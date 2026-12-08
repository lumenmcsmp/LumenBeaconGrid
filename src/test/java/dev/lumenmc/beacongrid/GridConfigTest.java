package dev.lumenmc.beacongrid;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GridConfigTest {
	@Test
	void brokenFileIsNotOverwritten(@TempDir Path dir) throws Exception {
		Path file = Files.writeString(dir.resolve("lumenbeacongrid.json"), "{\"radius\": 30,,");
		GridConfig config = GridConfig.load(file, dir.resolve("beacongrid.json"));

		assertEquals(50, config.radius);
		assertEquals("{\"radius\": 30,,", Files.readString(file));
		assertEquals("{\"radius\": 30,,", Files.readString(dir.resolve("lumenbeacongrid.json.broken")));
	}

	@Test
	void notANumberDoesNotCrash(@TempDir Path dir) throws Exception {
		Path file = Files.writeString(dir.resolve("lumenbeacongrid.json"), "{\"lineWidth\": NaN}");
		assertEquals(2.0f, GridConfig.load(file, dir.resolve("beacongrid.json")).lineWidth);
	}
}
