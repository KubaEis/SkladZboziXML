import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            File soubor = new File("sklad.xml");
            if (!soubor.exists() || soubor.length() == 0) {
                throw new SkladException("Soubor 'sklad.xml' neexistuje nebo je prázdný.");
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(soubor);
            doc.getDocumentElement().normalize();

            NodeList uzly = doc.getElementsByTagName("produkt");
            List<Produkt> produkty = new ArrayList<>();

            for (int i = 0; i < uzly.getLength(); i++) {
                Element el = (Element) uzly.item(i);
                int id = Integer.parseInt(el.getAttribute("id"));
                String nazev = el.getElementsByTagName("nazev").item(0).getTextContent();
                double cena = Double.parseDouble(el.getElementsByTagName("cena").item(0).getTextContent());
                int pocet = Integer.parseInt(el.getElementsByTagName("pocet").item(0).getTextContent());
                produkty.add(new Produkt(id, nazev, cena, pocet));
            }

            System.out.println("=== Všechny produkty ===");
            for (Produkt p : produkty) {
                System.out.println(p);
            }

            System.out.println("\n=== Produkty s počtem kusů < 5 ===");
            for (Produkt p : produkty) {
                if (p.getPocet() < 5) {
                    String stav = p.getPocet() == 0 ? " [VYPRODANO]" : "";
                    System.out.println(p + stav);
                }
            }

            System.out.println("\n=== Celková hodnota skladu ===");
            double celkem = 0;
            for (Produkt p : produkty) {
                celkem += p.getCena() * p.getPocet();
            }
            System.out.println("Celková hodnota: " + String.format("%.2f", celkem) + " Kč");

        } catch (SkladException e) {
            System.out.println("Chyba skladu: " + e.getMessage());
        } catch (SAXException | ParserConfigurationException | IOException e) {
            System.out.println("Chyba: " + e.getMessage());
        }
    }
}