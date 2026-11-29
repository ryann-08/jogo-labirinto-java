package org.example;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class ImagensTeste {
    public static BufferedImage obterFundoSP() {
        try (InputStream is = ImagensTeste.class.getResourceAsStream("/ImagensTeste/imagem.png")) {
            if (is == null) return null;
            return ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}