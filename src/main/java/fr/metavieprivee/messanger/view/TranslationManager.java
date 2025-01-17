package fr.metavieprivee.messanger.view;

import java.util.HashMap;
import java.util.Map;

public class TranslationManager {
    public enum languages {
        ENGLISH,
        FRENCH,
        NORWEGIAN,
        SPANISH
    }

    private static languages currentLanguage = languages.ENGLISH;

    private static final Map<String, Map<languages, String>> translations = new HashMap<>();

    static {
        addTranslation("welcome", "Welcome!", "Bienvenue !", "Velkommen!", "¡Bienvenido!");
        addTranslation("connection", "LOGIN", "CONNECTION", "INNLOGGING", "INICIO DE SESIÓN");
        addTranslation("connection_minuscule", "login", "connection", "innlogging", " inicio de sesión");
        addTranslation("username", "Username", "Nom d'utilisateur", "Brukernavn", "Nombre de usuario");
        addTranslation("send", "Send", "Envoyer", "Send", "Enviar");

        addTranslation("theme_clair", "Light theme", "Thème clair", "Lyst tema", "Tema claro");
        addTranslation("dark_theme", "Dark theme", "Thème sombre", "Mørkt tema", "Tema oscuro");
        addTranslation("daltonien_theme", "Colorblind theme", "Thème daltonien", "Fargeblind tema", "Tema para daltónicos");
        addTranslation("matrix_theme", "\"Matrix\" theme", "Thème \"matrix\"", "\"Matrix\" tema", "Tema \"matrix\"");

        addTranslation("select_contact", "Select a contact to start chatting", "Sélectionnez un contact pour commencer à clavarder", "Velg en kontakt for å starte en samtale", "Selecciona un contacto para comenzar a chatear");
        addTranslation("change_pseudo", "Change your username", "Changer son pseudo", "Endre brukernavn", "Cambiar tu nombre de usuario");
        addTranslation("pseudo_already_taken", "Username already taken by another user", "Pseudo déjà pris par un autre utilisateur", "Brukernavn er allerede tatt av en annen bruker", "Nombre de usuario ya está en uso por otro usuario");
        addTranslation("pseudo_error", "Invalid pseudo. Choose a nickname ≤ 64 characters, containing only numbers and letters", "Pseudo invalide. Choisissez un pseudonyme de 64 caractères maximum, contenant uniquement des chiffres et des lettres", "Ugyldig brukernavn. Velg et kallenavn på ≤ 64 tegn, som bare inneholder tall og bokstaver", "Nombre de usuario no válido. Elige un apodo de ≤ 64 caracteres que contenga solo números y letras");
        addTranslation("conv_with", "Conversation with", "Conversation avec", "Samtale med", "Conversación con");
        addTranslation("tcp_error_sending_message", "Error sending message", "Erreur lors de l'envoi du message", "Feil ved sending av melding", "Error al enviar el mensaje");
        addTranslation("change_language", "English", "Français", "Norsk", "Español");
    }

    private static void addTranslation(String key, String english, String french, String norwegian, String spanish) {
        Map<languages, String> localizedTranslations = new HashMap<>();
        localizedTranslations.put(languages.ENGLISH, english);
        localizedTranslations.put(languages.FRENCH, french);
        localizedTranslations.put(languages.NORWEGIAN, norwegian);
        localizedTranslations.put(languages.SPANISH, spanish);
        translations.put(key, localizedTranslations);
    }

    public static String getTranslation(String key) {
        Map<languages, String> localizedTranslations = translations.get(key);
        if (localizedTranslations == null) {
            return "Translation not found";
        }
        return localizedTranslations.getOrDefault(currentLanguage, "Translation not available for current language");
    }

    public static void toggleLanguage() {
        currentLanguage = languages.values()[(currentLanguage.ordinal() + 1) % languages.values().length];
    }

    public static languages getCurrentLanguage() {
        return currentLanguage;
    }
}
