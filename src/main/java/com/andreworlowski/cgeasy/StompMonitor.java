package com.andreworlowski.cgeasy;

import net.runelite.api.Client;
import net.runelite.api.NPC;
import net.runelite.api.Player;

public class StompMonitor
{
    private boolean stompWarning = false;

    public void onTick(Client client)
    {
        stompWarning = false;

        Player player = client.getLocalPlayer();
        if (player == null)
        {
            return;
        }

        for (NPC npc : client.getNpcs())
        {
            if (npc.getName() == null)
            {
                continue;
            }

            if (npc.getName().contains("Hunllef")
                && npc.getWorldLocation().distanceTo(player.getWorldLocation()) == 1)
            {
                stompWarning = true;
            }
        }
    }

    public boolean isWarning()
    {
        return stompWarning;
    }

    public void reset()
    {
        stompWarning = false;
    }
}
