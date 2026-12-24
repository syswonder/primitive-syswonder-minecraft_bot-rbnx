// SPDX-License-Identifier: MulanPSL-2.0
package com.robonix.minecraftmod;

import com.mojang.logging.LogUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

/** Registers the Minecraft mod entry point and starts controls only on the client. */
@Mod(RobonixMinecraftMod.MOD_ID)
public final class RobonixMinecraftMod {
    public static final String MOD_ID = "robonix_minecraft";
    public static final Logger LOGGER = LogUtils.getLogger();

    public RobonixMinecraftMod() {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> ClientBootstrap::start);
    }
}
