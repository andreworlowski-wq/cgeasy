package com.andreworlowski.cgeasy;

import net.runelite.client.config.*;

@ConfigGroup("cgeasy")
public interface CgEasyConfig extends Config
{
    @ConfigItem(
            keyName = "eatThreshold",
            name = "Eat HP Threshold",
            description = "HP % to trigger EAT NOW warning"
    )
    default int eatThreshold()
    {
        return 40;
    }

    @ConfigItem(
            keyName = "audioCues",
            name = "Enable Audio Cues",
            description = "Play sounds for swap/wrong prayer/low HP"
    )
    default boolean audioCues()
    {
        return true;
    }

    @ConfigItem(
            keyName = "safePathLength",
            name = "Safe Path Length",
            description = "How many tiles ahead to calculate tornado safe path"
    )
    default int safePathLength()
    {
        return 2;
    }
}
