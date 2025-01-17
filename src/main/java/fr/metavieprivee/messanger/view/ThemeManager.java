package fr.metavieprivee.messanger.view;
import fr.metavieprivee.messanger.Main;

import javax.swing.*;
import java.awt.Color;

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
    private static final ImageIcon LIGHT_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/light_mute.png"));
    private static final ImageIcon LIGHT_NO_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/light_no_mute.png"));

    // Couleurs pour le dark mode
    private static final Color DARK_BACKGROUND = new Color(0x535353);
    private static final Color DARK_BORDER = new Color(0x1E1E1E);
    private static final Color DARK_TEXT = new Color(0xE0E0E0);
    private static final Color DARK_ACCENT = new Color(0x00BFAE);
    private static final Color DARK_ACCENT_TEXT = new Color(0x1E1E1E);
    private static final ImageIcon DARK_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/dark_mute.png"));
    private static final ImageIcon DARK_NO_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/dark_no_mute.png"));

    // Couleurs pour le matrix mode
    private static final Color MATRIX_BACKGROUND = new Color(0x000000);
    private static final Color MATRIX_BORDER = new Color(0x171717);
    private static final Color MATRIX_TEXT = new Color(0x4AFF00);
    private static final Color MATRIX_ACCENT = new Color(0x4AFF00);
    private static final Color MATRIX_ACCENT_TEXT = new Color(0x000000);
    private static final ImageIcon MATRIX_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/matrix_mute.png"));
    private static final ImageIcon MATRIX_NO_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/matrix_no_mute.png"));

    // Couleurs pour le mode daltonien
    private static final Color COLORBLIND_BACKGROUND = new Color(0xE6E6CC);
    private static final Color COLORBLIND_BORDER = new Color(0xF5F5DC);
    private static final Color COLORBLIND_TEXT = new Color(0x4A4A4A);
    private static final Color COLORBLIND_ACCENT = new Color(0xFF4500);
    private static final Color COLORBLIND_ACCENT_TEXT = new Color(0xE6E6CC);
    private static final ImageIcon COLORBLIND_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/colorblind_mute.png"));
    private static final ImageIcon COLORBLIND_NO_MUTE_IMG = new ImageIcon(Main.class.getClassLoader().getResource("images/mute_icon/colorblind_no_mute.png"));

    public ThemeManager(ThemeMode initialTheme) {
        this.currentTheme = initialTheme;
    }

    public static Color getBackgroundColor() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_BACKGROUND;
            case DARK:
                return DARK_BACKGROUND;
            case MATRIX:
                return MATRIX_BACKGROUND;
            case COLORBLIND:
                return COLORBLIND_BACKGROUND;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static Color getTextColor() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_TEXT;
            case DARK:
                return DARK_TEXT;
            case MATRIX:
                return MATRIX_TEXT;
            case COLORBLIND:
                return COLORBLIND_TEXT;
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
            case MATRIX:
                return MATRIX_ACCENT;
            case COLORBLIND:
                return COLORBLIND_ACCENT;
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
            case MATRIX:
                return MATRIX_BORDER;
            case COLORBLIND:
                return COLORBLIND_BORDER;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static Color getAccentTextColor() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_ACCENT_TEXT;
            case DARK:
                return DARK_ACCENT_TEXT;
            case MATRIX:
                return MATRIX_ACCENT_TEXT;
            case COLORBLIND:
                return COLORBLIND_ACCENT_TEXT;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static ImageIcon getMuteImage() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_MUTE_IMG;
            case DARK:
                return DARK_MUTE_IMG;
            case MATRIX:
                return MATRIX_MUTE_IMG;
            case COLORBLIND:
                return COLORBLIND_MUTE_IMG;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static ImageIcon getNoMuteImage() {
        switch (currentTheme) {
            case LIGHT:
                return LIGHT_NO_MUTE_IMG;
            case DARK:
                return DARK_NO_MUTE_IMG;
            case MATRIX:
                return MATRIX_NO_MUTE_IMG;
            case COLORBLIND:
                return COLORBLIND_NO_MUTE_IMG;
            default:
                throw new IllegalArgumentException("Unknown theme: " + currentTheme);
        }
    }

    public static String getCurrentTheme() {
        switch (currentTheme) {
            case LIGHT:
                return TranslationManager.getTranslation("theme_clair");
            case DARK:
                return TranslationManager.getTranslation("dark_theme");
            case MATRIX:
                return TranslationManager.getTranslation("matrix_theme");
            case COLORBLIND:
                return TranslationManager.getTranslation("daltonien_theme");
            default:
                return "undefined";

        }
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
