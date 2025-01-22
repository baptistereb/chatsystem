package fr.metavieprivee.messanger.view;
import fr.metavieprivee.messanger.Main;

import javax.swing.*;
import java.awt.Color;
import java.util.Objects;

public class ThemeManager {
    public enum ThemeMode {
        LIGHT,
        DARK,
        MATRIX,
        COLORBLIND
    }

    private static ThemeMode currentTheme = ThemeMode.LIGHT;

    // Couleurs pour le light mode
    private static final Color LIGHT_BACKGROUND = new Color(0xD8D8D8);
    private static final Color LIGHT_BORDER = new Color(0xc8c8c8);
    private static final Color LIGHT_TEXT = new Color(0x212121);
    private static final Color LIGHT_ACCENT = new Color(0x3C66DD);
    private static final Color LIGHT_ACCENT_TEXT = new Color(0xc8c8c8);
    private static final ImageIcon LIGHT_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/light_mute.png")));
    private static final ImageIcon LIGHT_NO_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/light_no_mute.png")));

    // Couleurs pour le dark mode
    private static final Color DARK_BACKGROUND = new Color(0x535353);
    private static final Color DARK_BORDER = new Color(0x1E1E1E);
    private static final Color DARK_TEXT = new Color(0xE0E0E0);
    private static final Color DARK_ACCENT = new Color(0x00BFAE);
    private static final Color DARK_ACCENT_TEXT = new Color(0x1E1E1E);
    private static final ImageIcon DARK_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/dark_mute.png")));
    private static final ImageIcon DARK_NO_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/dark_no_mute.png")));

    // Couleurs pour le matrix mode
    private static final Color MATRIX_BACKGROUND = new Color(0x000000);
    private static final Color MATRIX_BORDER = new Color(0x171717);
    private static final Color MATRIX_TEXT = new Color(0x4AFF00);
    private static final Color MATRIX_ACCENT = new Color(0x4AFF00);
    private static final Color MATRIX_ACCENT_TEXT = new Color(0x000000);
    private static final ImageIcon MATRIX_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/matrix_mute.png")));
    private static final ImageIcon MATRIX_NO_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/matrix_no_mute.png")));

    // Couleurs pour le mode daltonien
    private static final Color COLORBLIND_BACKGROUND = new Color(0xE6E6CC);
    private static final Color COLORBLIND_BORDER = new Color(0xF5F5DC);
    private static final Color COLORBLIND_TEXT = new Color(0x4A4A4A);
    private static final Color COLORBLIND_ACCENT = new Color(0xFF4500);
    private static final Color COLORBLIND_ACCENT_TEXT = new Color(0xE6E6CC);
    private static final ImageIcon COLORBLIND_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/colorblind_mute.png")));
    private static final ImageIcon COLORBLIND_NO_MUTE_IMG = new ImageIcon(Objects.requireNonNull(Main.class.getClassLoader().getResource("images/mute_icon/colorblind_no_mute.png")));

    public ThemeManager(ThemeMode initialTheme) {
        currentTheme = initialTheme;
    }

    public static Color getBackgroundColor() {
        return switch (currentTheme) {
            case LIGHT -> LIGHT_BACKGROUND;
            case DARK -> DARK_BACKGROUND;
            case MATRIX -> MATRIX_BACKGROUND;
            case COLORBLIND -> COLORBLIND_BACKGROUND;
        };
    }

    public static Color getTextColor() {
        return switch (currentTheme) {
            case LIGHT -> LIGHT_TEXT;
            case DARK -> DARK_TEXT;
            case MATRIX -> MATRIX_TEXT;
            case COLORBLIND -> COLORBLIND_TEXT;
        };
    }

    public static Color getAccentColor() {
        return switch (currentTheme) {
            case LIGHT -> LIGHT_ACCENT;
            case DARK -> DARK_ACCENT;
            case MATRIX -> MATRIX_ACCENT;
            case COLORBLIND -> COLORBLIND_ACCENT;
        };
    }

    public static Color getBorderColor() {
        return switch (currentTheme) {
            case LIGHT -> LIGHT_BORDER;
            case DARK -> DARK_BORDER;
            case MATRIX -> MATRIX_BORDER;
            case COLORBLIND -> COLORBLIND_BORDER;
        };
    }

    public static Color getAccentTextColor() {
        return switch (currentTheme) {
            case LIGHT -> LIGHT_ACCENT_TEXT;
            case DARK -> DARK_ACCENT_TEXT;
            case MATRIX -> MATRIX_ACCENT_TEXT;
            case COLORBLIND -> COLORBLIND_ACCENT_TEXT;
        };
    }

    public static ImageIcon getMuteImage() {
        return switch (currentTheme) {
            case LIGHT -> LIGHT_MUTE_IMG;
            case DARK -> DARK_MUTE_IMG;
            case MATRIX -> MATRIX_MUTE_IMG;
            case COLORBLIND -> COLORBLIND_MUTE_IMG;
        };
    }

    public static ImageIcon getNoMuteImage() {
        return switch (currentTheme) {
            case LIGHT -> LIGHT_NO_MUTE_IMG;
            case DARK -> DARK_NO_MUTE_IMG;
            case MATRIX -> MATRIX_NO_MUTE_IMG;
            case COLORBLIND -> COLORBLIND_NO_MUTE_IMG;
        };
    }

    public static String getCurrentTheme() {
        return switch (currentTheme) {
            case LIGHT -> TranslationManager.getTranslation("theme_clair");
            case DARK -> TranslationManager.getTranslation("dark_theme");
            case MATRIX -> TranslationManager.getTranslation("matrix_theme");
            case COLORBLIND -> TranslationManager.getTranslation("daltonien_theme");
        };
    }

    public static void toggleTheme() {
        switch (currentTheme) {
            case LIGHT:
                currentTheme = ThemeMode.DARK;
                break;
            case DARK:
                currentTheme = ThemeMode.MATRIX;
                break;
            case MATRIX:
                currentTheme = ThemeMode.COLORBLIND;
                break;
            case COLORBLIND:
                currentTheme = ThemeMode.LIGHT;
                break;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);

        }
    }
}
