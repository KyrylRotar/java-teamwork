package lab14.task1;

public enum ScreeningFormat {
    TWO_D("2D"),
    THREE_D("3D");

    private final String label;

    ScreeningFormat(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
