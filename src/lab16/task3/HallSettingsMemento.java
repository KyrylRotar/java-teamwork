package lab16.task3;

public final class HallSettingsMemento {
    private final String name;
    private final int volume;
    private final int equalizer;
    private final int brightness;
    private final int contrast;

    HallSettingsMemento(String name, int volume, int equalizer, int brightness, int contrast) {
        this.name = name;
        this.volume = volume;
        this.equalizer = equalizer;
        this.brightness = brightness;
        this.contrast = contrast;
    }

    public String getName() {
        return name;
    }

    int getVolume() {
        return volume;
    }

    int getEqualizer() {
        return equalizer;
    }

    int getBrightness() {
        return brightness;
    }

    int getContrast() {
        return contrast;
    }
}
