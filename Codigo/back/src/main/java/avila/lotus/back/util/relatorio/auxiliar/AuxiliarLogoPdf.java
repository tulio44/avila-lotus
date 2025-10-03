package avila.lotus.back.util.relatorio.auxiliar;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;

import avila.lotus.back.util.relatorio.GeradorPdfRelatorio;

import java.io.InputStream;

public class AuxiliarLogoPdf {
  public static void adicionarLogo(Document document) {
    try (InputStream logoStream = GeradorPdfRelatorio.class.getResourceAsStream("/static/logo_relatorio.png")) {
      if (logoStream != null) {
        ImageData imageData = ImageDataFactory.create(logoStream.readAllBytes());
        Image logo = new Image(imageData).scaleToFit(80, 80).setFixedPosition(36, 750);
        document.add(logo);
      } else {
        System.out.println("Logo não encontrado no caminho especificado.");
      }
    } catch (Exception e) {
      System.out.println("Logo não carregado: " + e.getMessage());
    }
  }
}
