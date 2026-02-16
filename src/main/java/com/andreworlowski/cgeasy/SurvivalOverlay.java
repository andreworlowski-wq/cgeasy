package com.andreworlowski.cgeasy;

import javax.inject.Inject;
import java.awt.*;

import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;

public class SurvivalOverlay extends Overlay
{
    private final CgEasyPlugin plugin;

    @Inject
    public SurvivalOverlay(CgEasyPlugin plugin)
    {
        this.plugin = plugin;
        setPosition(OverlayPosition.DYNAMIC);
        setPriority(OverlayPriority.HIGH);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        String message = null;

        if (plugin.getStomp().isWarning())
        {
            message = "STEP AWAY";
        }
        else if (plugin.getHp().isLow())
        {
            message = "EAT NOW";
        }
        else if (plugin.getPrayer().isWrongPrayer(plugin.getClient()))
        {
            message = "WRONG PRAYER";
        }
        else if (plugin.getPrayer().shouldPreSwap())
        {
            message = "SWAP NEXT";
        }
        else if (plugin.getWeapon().shouldSwitch())
        {
            message = "SWITCH WEAPON";
        }

        if (message != null)
        {
            graphics.setColor(Color.RED);
            graphics.setFont(new Font("Arial", Font.BOLD, 48));
            graphics.drawString(message, 300, 200);
        }

        return null;
    }
}
