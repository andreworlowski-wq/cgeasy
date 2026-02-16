package com.andreworlowski.cgeasy;

import net.runelite.api.Actor;
import net.runelite.api.NPC;
import net.runelite.api.events.HitsplatApplied;

public class WeaponTracker
{
    private int hitCount = 0;

    public void onHitsplat(HitsplatApplied event)
    {
        Actor actor = event.getActor();

        if (!(actor instanceof NPC))
        {
            return;
        }

        NPC npc = (NPC) actor;

        if (npc.getName() == null)
        {
            return;
        }

        if (npc.getName().contains("Hunllef"))
        {
            hitCount++;
        }
    }

    public boolean shouldSwitch()
    {
        return hitCount >= 5;
    }

    public void reset()
    {
        hitCount = 0;
    }
}
