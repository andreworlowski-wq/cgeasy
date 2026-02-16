package com.andreworlowski.cgeasy;

import net.runelite.api.Client;
import net.runelite.api.Player;

public class HpMonitor
{
    private boolean low = false;

    public void onTick(Client client, int threshold)
    {
        low = false;

        Player player = client.getLocalPlayer();
        if (player == null)
        {
            return;
        }

        int current = player.getHealthRatio();
        int max = player.getHealthScale();

        if (max > 0)
        {
            int percent = (current * 100) / max;
            if (percent <= threshold)
            {
                low = true;
            }
        }
    }

    public boolean isLow()
    {
        return low;
    }

    public void reset()
    {
        low = false;
    }
}
