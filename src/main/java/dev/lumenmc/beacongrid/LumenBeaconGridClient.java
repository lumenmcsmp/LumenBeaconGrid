package dev.lumenmc.beacongrid;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import dev.lumenmc.beacongrid.client.GridHud;
import dev.lumenmc.beacongrid.client.Keys;
import dev.lumenmc.beacongrid.render.GridRenderer;

public final class LumenBeaconGridClient implements ClientModInitializer {
	public static final String MOD_ID = "lumenbeacongrid";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		GridConfig.get();
		Keys.init();
		LevelRenderEvents.END_MAIN.register(GridRenderer::render);
		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(MOD_ID, "hud"), GridHud::render);
	}
}
