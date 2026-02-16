package com.andreworlowski.cgeasy;

import net.runelite.api.Client;
import net.runelite.api.NPC;
import net.runelite.api.Prayer;
import net.runelite.api.events.AnimationChanged;

/**
 * Tracks Hunllef attack animations and predicts prayer swaps.
 * This class does NOT automate anything — it only tracks state.
 */
public class PrayerPredictor
{
    private Prayer currentStyle = null;
    private Prayer nextStyle = null;
    private int attackCount = 0;

    // Hunllef animation IDs
    private static final int MAGIC_ANIM = 8418;
    private static final int RANGE_ANIM = 8419;
    private static final int MELEE_ANIM = 8421;

    /**
     * Call this from your plugin's AnimationChanged subscriber.
     */
    public void onAnimation(AnimationChanged event)
    {
        if (!(event.getActor() instanceof NPC))
        {
            return;
        }

        NPC npc = (NPC) event.getActor();

        if (npc.getName() == null || !npc.getName().contains("Hunllef"))
        {
            return;
        }

        int animationId = npc.getAnimation();

        // Ignore melee for style tracking
        if (animationId == MELEE_ANIM)
        {
            return;
        }

        Prayer detectedStyle = null;

        if (animationId == MAGIC_ANIM)
        {
            detectedStyle = Prayer.PROTECT_FROM_MAGIC;
        }
        else if (animationId == RANGE_ANIM)
        {
            detectedStyle = Prayer.PROTECT_FROM_MISSILES;
        }

        if (detectedStyle == null)
        {
            return;
        }

        // First detected attack
        if (currentStyle == null)
        {
            currentStyle = detectedStyle;
            nextStyle = getOpposite(currentStyle);
            attackCount = 1;
            return;
        }

        // Same style continues
        if (detectedStyle == currentStyle)
        {
            attackCount++;
        }
        else
        {
            // Style switched
            currentStyle = detectedStyle;
            nextStyle = getOpposite(currentStyle);
            attackCount = 1;
        }
    }

    /**
     * Returns true when you should pre-swap (after 3 attacks).
     */
    public boolean shouldPreSwap()
    {
        return attackCount == 3;
    }

    /**
     * Returns true if the currently active prayer is wrong.
     */
    public boolean isWrongPrayer(Client client)
    {
        if (currentStyle == null)
        {
            return false;
        }

        return !client.isPrayerActive(currentStyle);
    }

    /**
     * Returns the predicted next style.
     */
    public Prayer getNextStyle()
    {
        return nextStyle;
    }

    /**
     * Resets the predictor state (call when fight ends).
     */
    public void reset()
    {
        currentStyle = null;
        nextStyle = null;
        attackCount = 0;
    }

    private Prayer getOpposite(Prayer prayer)
    {
        if (prayer == Prayer.PROTECT_FROM_MAGIC)
        {
            return Prayer.PROTECT_FROM_MISSILES;
        }
        else
        {
            return Prayer.PROTECT_FROM_MAGIC;
        }
    }
}
