package org.example;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.io.IOException;

public class StickerConversor {
    private static final int STICKER_SIZE = 512;

    public static void main(String[] args) throws IOException {




    }

    private static File chooseImage(){
        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Escolha uma imagem");
        chooser.setFileFilter(
                new FileNameExtensionFilter("Imagens", "png", "jpg", "jpeg")
        );

        int result = chooser.showOpenDialog(null);
        return result == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile() : null;

    }

    private static File chooseDestiny() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Salvar sticker");
        chooser.setSelectedFile(new File("sticker.webp"));

        int result = chooser.showSaveDialog(null);
        return  result == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile() : null;

    }
}