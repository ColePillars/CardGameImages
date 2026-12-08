import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import java.awt.Color;
import java.awt.Rectangle;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static java.lang.Boolean.parseBoolean;
import static java.lang.Integer.parseInt;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println(new Date() + " Start of loading variables and cards.");

        Map<String, String[]> map = importImageProperties(args[0]);

        DrawCards drawCards = new DrawCards(
                parseBoolean(map.get("createImageFiles")[0]),
                parseBoolean(map.get("createSheetFiles")[0]),
                parseInt(map.get("cardSize")[0]),
                parseInt(map.get("cardSize")[1]),
                parseInt(map.get("sheetSize")[0]),
                parseInt(map.get("sheetSize")[1]),
                parseInt(map.get("numberOfCards")[0]),
                parseInt(map.get("numberOfCards")[1]),
                parseInt(map.get("numberOfCards")[0]) * parseInt(map.get("numberOfCards")[1]),
                map.get("fontFileName")[0],
                map.get("charmTemplateFileName")[0],
                map.get("bagTemplateFileName")[0],
                map.get("multiSymbolFileName")[0],
                parseInt(map.get("multiSymbolLeftLocation")[0]),
                parseInt(map.get("multiSymbolLeftLocation")[1]),
                parseInt(map.get("multiSymbolRightLocation")[0]),
                parseInt(map.get("multiSymbolRightLocation")[1]),
                map.get("whitePatch1FileName")[0],
                map.get("whitePatch2FileName")[0],
                map.get("whiteLongPatchFileName")[0],
                map.get("blackPatch1FileName")[0],
                map.get("blackPatch2FileName")[0],
                map.get("blackLongPatchFileName")[0],
                parseInt(map.get("patch1Location")[0]),
                parseInt(map.get("patch1Location")[1]),
                parseInt(map.get("patch2Location")[0]),
                parseInt(map.get("patch2Location")[1]),
                parseInt(map.get("longPatchLocation")[0]),
                parseInt(map.get("longPatchLocation")[1]),
                new Rectangle(
                        parseInt(map.get("typeRectangle")[0]),
                        parseInt(map.get("typeRectangle")[1]),
                        parseInt(map.get("typeRectangle")[2]),
                        parseInt(map.get("typeRectangle")[3])),
                parseInt(map.get("typeFontSize")[0]),
                new Rectangle(
                        parseInt(map.get("symbolsRectangle")[0]),
                        parseInt(map.get("symbolsRectangle")[1]),
                        parseInt(map.get("symbolsRectangle")[2]),
                        parseInt(map.get("symbolsRectangle")[3])),
                parseInt(map.get("symbolSize")[0]),
                parseInt(map.get("symbolSize")[1]),
                parseInt(map.get("symbolHorizontalPadding")[0]),
                new Rectangle(
                        parseInt(map.get("pointsRectangle")[0]),
                        parseInt(map.get("pointsRectangle")[1]),
                        parseInt(map.get("pointsRectangle")[2]),
                        parseInt(map.get("pointsRectangle")[3])),
                parseInt(map.get("pointsFontSize")[0]),
                new Rectangle(
                        parseInt(map.get("artRectangle")[0]),
                        parseInt(map.get("artRectangle")[1]),
                        parseInt(map.get("artRectangle")[2]),
                        parseInt(map.get("artRectangle")[3])),
                new Rectangle(
                        parseInt(map.get("nameRectangle")[0]),
                        parseInt(map.get("nameRectangle")[1]),
                        parseInt(map.get("nameRectangle")[2]),
                        parseInt(map.get("nameRectangle")[3])),
                parseInt(map.get("nameFontSize")[0]),
                new Rectangle(
                        parseInt(map.get("textRectangle")[0]),
                        parseInt(map.get("textRectangle")[1]),
                        parseInt(map.get("textRectangle")[2]),
                        parseInt(map.get("textRectangle")[3])),
                new Color(
                        parseInt(map.get("textDark")[0]),
                        parseInt(map.get("textDark")[1]),
                        parseInt(map.get("textDark")[2])),
                new Color(
                        parseInt(map.get("textLight")[0]),
                        parseInt(map.get("textLight")[1]),
                        parseInt(map.get("textLight")[2]))
        );

        List<Card> cards = importCards(args[1]);

        System.out.println(new Date() + " End of loading variables and cards.");

        drawCards.drawCardsAndSheets(cards);
    }

    static Map<String, String[]> importImageProperties(String fileName) {
        Map<String, String[]> map = new HashMap<>();

        try (CSVReader reader = new CSVReader(new FileReader("./input/" + fileName))) {
            String[] line;
            while ((line = reader.readNext()) != null) {
                if (line.length > 1) {
                    map.put(line[0], Arrays.copyOfRange(line, 1, line.length));
                }
            }
        } catch (IOException | CsvValidationException e) {
            System.err.println(e.getMessage());
        }

        return map;
    }

    static List<Card> importCards(String fileName) {
        List<Card> cards = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader("./input/" + fileName))) {
            String[] line;
            while ((line = reader.readNext()) != null) {
                Card.CardType cardType = Card.getCardTypeFromString(line[0]);
                if (cardType.equals(Card.CardType.OTHER)
                        || (!line[0].isEmpty() && !line[1].isEmpty() && !line[2].isEmpty())) {
                    cards.add(new Card(cardType, line[1], line[2], line[3], line[4], line[5], line[6], line[7], line[8], Card.getGameSizeFromString(line[9]), Card.getEffectTypeFromString(line[10])));
                }
            }
        } catch (IOException | CsvValidationException e) {
            System.err.println(e.getMessage());
        }

        return cards;
    }
}
