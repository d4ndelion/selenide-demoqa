package base.properties;

public enum Browser {
    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge");

    public final String browserName;

    Browser(String browserName) {
        this.browserName = browserName;
    }

    public static Browser determineBrowser(String browserName) {
        return switch (browserName) {
            case "chrome" -> CHROME;
            case "firefox" -> FIREFOX;
            case "edge" -> EDGE;
            default -> null;
        };
    }
}
