package com.serilum.playertrackingcompass;

import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.playertrackingcompass.util.Reference;
import net.fabricmc.api.ClientModInitializer;

public class ModFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		ModCommon.registerClientAssets();
	}
}
