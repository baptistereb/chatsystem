package fr.metavieprivee.messanger.view;
import java.awt.Color;

public class ThemeManager {
    public enum ThemeMode {
        LIGHT,
        DARK
    }

    private static ThemeMode currentTheme = ThemeMode.LIGHT;

    // Couleurs pour le light mode
    private static final Color LIGHT_BACKGROUND = Color.WHITE;
    private static final Color LIGHT_BORDER = new Color(200, 200, 200);
    private static final Color LIGHT_TEXT = new Color(0x212121);
    private static final Color LIGHT_ACCENT = new Color(0xFDA333);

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
        return (currentTheme == ThemeMode.LIGHT) ? LIGHT_TEXT : DARK_TEXT;
    }

    public static Color getAccentColor() {
        return (currentTheme == ThemeMode.LIGHT) ? LIGHT_ACCENT : DARK_ACCENT;
    }

    public static Color getBorderColor() {
        return (currentTheme == ThemeMode.LIGHT) ? LIGHT_BORDER : DARK_BORDER;
    }

    public static ThemeMode getCurrentTheme() {
        return currentTheme;
    }
}
