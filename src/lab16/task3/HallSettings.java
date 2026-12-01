package lab16.task3;

import lab16.EventLogger;

public class HallSettings {
    private int volume;
    private int equalizer;
    private int brightness;
    private int contrast;

    public HallSettings(int volume, int equalizer, int brightness, int contrast) {
        setVolume(volume);
        setEqualizer(equalizer);
        setBrightness(brightness);
        setContrast(contrast);
    }

    public void setVolume(int volume) {
        this.volume = clamp(volume);
    }

    public void setEqualizer(int equalizer) {
        this.equalizer = clamp(equalizer);
    }

    public void setBrightness(int brightness) {
        this.brightness = clamp(brightness);
    }

    public void setContrast(int contrast) {
        this.contrast = clamp(contrast);
    }

    public HallSettingsMemento save(String name) {
        HallSettingsMemento memento = new HallSettingsMemento(name, volume, equalizer, brightness, contrast);
        EventLogger.log("HallSettings", "збережено налаштування «" + name + "»: " + describe());
        return memento;
    }

    public void restore(HallSettingsMemento memento) {
        if (memento == null) {
            throw new IllegalArgumentException("Memento не може бути null");
        }
        this.volume = memento.getVolume();
        this.equalizer = memento.getEqualizer();
        this.brightness = memento.getBrightness();
        this.contrast = memento.getContrast();
        EventLogger.log("HallSettings", "відновлено налаштування «" + memento.getName() + "»: " + describe());
    }

    public String describe() {
        return String.format(
                "[гучність=%d, еквалайзер=%d, яскравість=%d, контраст=%d]",
                volume, equalizer, brightness, contrast);
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }
}
