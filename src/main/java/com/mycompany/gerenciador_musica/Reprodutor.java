package com.mycompany.gerenciador_musica;

import java.io.File;
import javax.sound.sampled.*;

public class Reprodutor {

    private Clip clip;
    private float volume = 0.5f;   // 0.0 a 1.0 (o slider começa em 50)

    public void tocar(String caminho) {
        parar();
        try (AudioInputStream audio = AudioSystem.getAudioInputStream(new File(caminho))) {
            clip = AudioSystem.getClip();
            clip.open(audio);
            aplicarVolume();
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void pausar() {
        if (clip != null && clip.isRunning()) clip.stop();
    }

    public void retomar() {
        if (clip != null && !clip.isRunning()) clip.start();
    }

    public void parar() {
        if (clip != null) {
            clip.stop();
            clip.close();
            clip = null;
        }
    }

    public void setVolume(float v) {
        volume = v;
        aplicarVolume();
    }

    private void aplicarVolume() {
        if (clip != null && clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            FloatControl ctrl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float db;
            if (volume <= 0f) {
                db = ctrl.getMinimum();                               // mudo
            } else {
                db = (float) (20.0 * Math.log10(volume));             // escala de decibéis
            }
            ctrl.setValue(Math.max(ctrl.getMinimum(), Math.min(ctrl.getMaximum(), db)));
        }
    }
    
    public boolean temMusica() {
        return clip != null;
    }

    public long getPosicao() {
        return clip != null ? clip.getMicrosecondPosition() : 0;
    }

    public long getDuracao() {
        return clip != null ? clip.getMicrosecondLength() : 0;
    }

    public void buscar(long microssegundos) {
        if (clip != null) clip.setMicrosecondPosition(microssegundos);
    }

    public boolean terminou() {
        return clip != null && !clip.isRunning()
                && clip.getFramePosition() >= clip.getFrameLength();
    }
}