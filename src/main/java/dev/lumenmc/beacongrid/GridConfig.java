package dev.lumenmc.beacongrid;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import dev.lumenmc.beacongrid.model.Grid;

/** All settings, in {@code config/lumenbeacongrid.json}. Every one of them also has a command. */
public final class GridConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static GridConfig instance;

	public boolean enabled = true;

	/** "en" or "es". */
	public String language = "en";

	/** Beacon reach in blocks. Vanilla is 20, 30, 40 or 50 for levels 1 to 4. */
	public int radius = 50;
	/** Position of any one beacon of the grid. Every other beacon is a multiple of the spacing away. */
	public int anchorX = 0;
	public int anchorZ = 0;

	/** Draw the grid plane at your feet, following you up and down. Off pins it at {@link #y}. */
	public boolean followPlayerY = false;
	public int y = 64;

	/** How many cells around you are drawn, in each direction. */
	public int rangeCells = 2;
	/** Lines and markers further than this many blocks away are skipped. */
	public int maxDistance = 256;

	public boolean showGridLines = true;
	public boolean showBeaconMarkers = true;
	/** Tints the cell you are standing in. */
	public boolean showCurrentCell = true;
	public boolean showHud = true;
	/** Draw through terrain. */
	public boolean seeThrough = true;

	/** Height of the marker column over each beacon position. */
	public int markerHeight = 16;
	public float lineWidth = 2.0f;
	public float lineOpacity = 0.9f;
	public float fillOpacity = 0.12f;

	public String lineColor = "#37E0A0";
	public String markerColor = "#FFD24A";
	public String currentCellColor = "#4AA3FF";

	public static GridConfig get() {
		if (instance == null) {
			Path dir = FabricLoader.getInstance().getConfigDir();
			instance = load(dir.resolve("lumenbeacongrid.json"), dir.resolve("beacongrid.json"));
		}

		return instance;
	}

	public Grid grid() {
		return new Grid(radius, anchorX, anchorZ);
	}

	public void save() {
		save(FabricLoader.getInstance().getConfigDir().resolve("lumenbeacongrid.json"));
	}

	private void save(Path file) {
		try {
			Files.createDirectories(file.getParent());
			Files.writeString(file, GSON.toJson(this), StandardCharsets.UTF_8);
		} catch (IOException e) {
			LumenBeaconGridClient.LOGGER.warn("Could not save {}", file, e);
		}
	}

	static GridConfig load(Path file, Path legacyFile) {
		GridConfig config = new GridConfig();
		boolean readable = true;
		ConfigMigration.migrateLegacy(legacyFile, file);

		if (Files.isRegularFile(file)) {
			try {
				GridConfig read = GSON.fromJson(Files.readString(file, StandardCharsets.UTF_8), GridConfig.class);

				if (read != null) {
					config = read;
				}
			} catch (IOException | RuntimeException e) {
				LumenBeaconGridClient.LOGGER.warn("Could not read {}, using defaults (copy kept as .broken)", file, e);
				ConfigMigration.keepBroken(file);
				readable = false;
			}
		}

		config.sanitise();

		// Never write defaults over a file the player still has to fix.
		if (readable) {
			config.save(file);
		}

		return config;
	}

	/** Keeps a hand edited file from crashing the renderer. */
	private void sanitise() {
		if (!"es".equals(language)) {
			language = "en";
		}

		radius = Math.clamp(radius, 1, Grid.MAX_RADIUS);
		rangeCells = Math.clamp(rangeCells, 0, 16);
		maxDistance = Math.clamp(maxDistance, 16, 4096);
		markerHeight = Math.clamp(markerHeight, 1, 1024);
		// NaN survives clamp, and Gson refuses to write it.
		lineWidth = Float.isNaN(lineWidth) ? 2.0f : lineWidth;
		lineOpacity = Float.isNaN(lineOpacity) ? 0.9f : lineOpacity;
		fillOpacity = Float.isNaN(fillOpacity) ? 0.12f : fillOpacity;
		lineWidth = Math.clamp(lineWidth, 0.5f, 8.0f);
		lineOpacity = Math.clamp(lineOpacity, 0.0f, 1.0f);
		fillOpacity = Math.clamp(fillOpacity, 0.0f, 1.0f);
	}

	/** {@code "#RRGGBB"} to a packed int, white when it does not parse. */
	public static int parseColor(String text) {
		try {
			return Integer.parseInt(text.startsWith("#") ? text.substring(1) : text, 16) & 0xFFFFFF;
		} catch (RuntimeException e) {
			return 0xFFFFFF;
		}
	}
}
