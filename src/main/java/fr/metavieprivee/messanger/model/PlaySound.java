package fr.metavieprivee.messanger.model;

import fr.metavieprivee.messanger.view.ChatView;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.util.Objects;

public class PlaySound {
    private static final Logger LOGGER = LogManager.getLogger(PlaySound.class);

    public PlaySound() {
        // constructeur vide pour l'instant
    }

    private static void playSound(String fileName) {
        try {
            File soundFile = new File(Objects.requireNonNull(PlaySound.class.getClassLoader().getResource(fileName)).toURI());
            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(soundFile));
            clip.start();
        } catch (Exception e) {
            LOGGER.error("Failed to play notification sound: {}", e.getMessage());
        }
    }

    public static void playNotificationSound() {
        playSound("sounds/notification.wav");
    }

    public static void playSylvainSound() {
        playSound("sounds/sylvain.wav");
    }
}
