package fr.metavieprivee.messanger.view;
import java.awt.Color;

public class ThemeManager {
    public enum ThemeMode {
        LIGHT,
        DARK
    }

    private static ThemeMode currentTheme = ThemeMode.DARK;

    // Couleurs pour le light mode
    private static final Color LIGHT_BACKGROUND = new Color(0xD8D8D8);
    private static final Color LIGHT_BORDER = new Color(200, 200, 200);
    private static final Color LIGHT_TEXT = new Color(0x212121);
    private static final Color LIGHT_ACCENT = new Color(0x3C66DD);

    // Couleurs pour le dark mode
    private static final Color DARK_BACKGROUND = new Color(0x535353);
    private static final Color DARK_BORDER = new Color(0x1E1E1E);
    private static final Color DARK_TEXT = new Color(0xE0E0E0);
    private static final Color DARK_ACCENT = new Color(0x00BFAE);

    public ThemeManager(ThemeMode initialTheme) {
        this.currentTheme = initialTheme;
    }

    public void setTheme(ThemeMode theme) {
        this.currentTheme = theme;
    }

    public static Color getBackgroundColor() {
        return (currentTheme == ThemeMode.LIGHT) ? LIGHT_BACKGROUND : DARK_BACKGROUND;
    }

    public static Color getTextColor() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_TEXT;
            case DARK:
                return DARK_TEXT;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static Color getAccentColor() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_ACCENT;
            case DARK:
                return DARK_ACCENT;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static Color getBorderColor() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_BORDER;
            case DARK:
                return DARK_BORDER;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static ThemeMode getCurrentTheme() {
        return currentTheme;
    }

    public static void toggleTheme() {
        switch (currentTheme) {
            case LIGHT:
                currentTheme = ThemeMode.DARK;
                break;
            case DARK:
                currentTheme = ThemeMode.LIGHT;
                break;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);

        }
    }
}
