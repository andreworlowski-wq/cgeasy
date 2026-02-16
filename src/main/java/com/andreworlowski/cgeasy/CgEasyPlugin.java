package com.andreworlowski.cgeasy;

import com.google.inject.Provides;
import javax.inject.Inject;

import net.runelite.api.Client;
import net.runelite.api.events.AnimationChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.HitsplatApplied;

import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@PluginDescriptor(
    name = "CG Easy Mode",
    description = "Private Corrupted Gauntlet helper with full survival guidance",
    tags = {"gauntlet", "hunllef", "cg"}
)
public class CgEasyPlugin extends Plugin
{
    @Inject
    private Client client;

    @Inject
    private CgEasyConfig config;

    @Inject
    private SurvivalOverlay overlay;

    private final PrayerPredictor prayer = new PrayerPredictor();
    private final HpMonitor hp = new HpMonitor();
    private final WeaponTracker weapon = new WeaponTracker();
    private final TornadoTracker tornado = new TornadoTracker();
    private final StompMonitor stomp = new StompMonitor();
    private final InventoryHighlighter inventory = new InventoryHighlighter();

    @Override
    protected void startUp()
    {
        prayer.reset();
        weapon.reset();
        tornado.reset();
        stomp.reset();
        inventory.reset();
    }

    @Override
    protected void shutDown()
    {
        prayer.reset();
        weapon.reset();
        tornado.reset();
        stomp.reset();
        inventory.reset();
    }

    @Subscribe
    public void onAnimationChanged(AnimationChanged event)
    {
        prayer.onAnimation(event);
    }

    @Subscribe
    public void onHitsplatApplied(HitsplatApplied event)
    {
        weapon.onHitsplat(event);
    }

    @Subscribe
    public void onGameTick(GameTick event)
    {
        hp.onTick(client, config.eatThreshold());
        tornado.onTick(client);
        stomp.onTick(client);
        inventory.onTick(client);
    }

    @Provides
    CgEasyConfig provideConfig(ConfigManager manager)
    {
        return manager.getConfig(CgEasyConfig.class);
    }

    public PrayerPredictor getPrayer()
    {
        return prayer;
    }

    public HpMonitor getHp()
    {
        return hp;
    }

    public WeaponTracker getWeapon()
    {
        return weapon;
    }

    public TornadoTracker getTornado()
    {
        return tornado;
    }

    public StompMonitor getStomp()
    {
        return stomp;
    }

    public InventoryHighlighter getInventory()
    {
        return inventory;
    }

    public Client getClient()
    {
        return client;
    }
}
