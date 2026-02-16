package com.andreworlowski.cgeasy;

import net.runelite.api.Client;
import net.runelite.api.NPC;
import net.runelite.api.coords.WorldPoint;

import java.util.HashSet;
import java.util.Set;

public class TornadoTracker
{
    private final Set<WorldPoint> tornadoTiles = new HashSet<>();

    public void onTick(Client client)
    {
        tornadoTiles.clear();

        for (NPC npc : client.getNpcs())
        {
            if (npc.getName() == null)
            {
                continue;
            }

            if (npc.getName().toLowerCase().contains("tornado"))
            {
                tornadoTiles.add(npc.getWorldLocation());
            }
        }
    }

    public Set<WorldPoint> getTornadoTiles()
    {
        return tornadoTiles;
    }

    public void reset()
    {
        tornadoTiles.clear();
    }
}
