import org.apache.commons.text.WordUtils;
import org.imgscalr.Scalr;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class DrawCards {
    public DrawCards(boolean createImageFiles, boolean createSheetFiles, int cardWidth, int cardHeight, int sheetWidth, int sheetHeight, int numberOfCardsWide, int numberOfCardsHigh, int numberOfCardsSheet, String fontFileName, String charmTemplateFileName, String bagTemplateFileName, String multiSymbolFileName, int multiSymbolLeftX, int multiSymbolLeftY, int multiSymbolRightX, int multiSymbolRightY, String whitePatchLeftFileName, String whitePatchRightFileName, String whiteLongPatchFileName, String blackPatchLeftFileName, String blackPatchRightFileName, String blackLongPatchFileName, int leftPatchX, int leftPatchY, int rightPatchX, int rightPatchY, int longPatchX, int longPatchY, Rectangle typeRectangle, int typeFontSize, Rectangle symbolsRectangle, int symbolWidth, int symbolHeight, int symbolHorizontalPadding, Rectangle pointsRectangle, int pointsFontSize, Rectangle artRectangle, Rectangle nameRectangle, int nameFontSize, Rectangle textRectangle, Color textDark, Color textLight) {
        this.createImageFiles = createImageFiles;
        this.createSheetFiles = createSheetFiles;
        this.cardWidth = cardWidth;
        this.cardHeight = cardHeight;
        this.sheetWidth = sheetWidth;
        this.sheetHeight = sheetHeight;
        this.numberOfCardsWide = numberOfCardsWide;
        this.numberOfCardsHigh = numberOfCardsHigh;
        this.numberOfCardsSheet = numberOfCardsSheet;
        this.fontFileName = fontFileName;
        this.charmTemplateFileName = charmTemplateFileName;
        this.bagTemplateFileName = bagTemplateFileName;
        this.multiSymbolFileName = multiSymbolFileName;
        this.multiSymbolLeftX = multiSymbolLeftX;
        this.multiSymbolLeftY = multiSymbolLeftY;
        this.multiSymbolRightX = multiSymbolRightX;
        this.multiSymbolRightY = multiSymbolRightY;
        this.whitePatchLeftFileName = whitePatchLeftFileName;
        this.whitePatchRightFileName = whitePatchRightFileName;
        this.whiteLongPatchFileName = whiteLongPatchFileName;
        this.blackPatchLeftFileName = blackPatchLeftFileName;
        this.blackPatchRightFileName = blackPatchRightFileName;
        this.blackLongPatchFileName = blackLongPatchFileName;
        this.leftPatchX = leftPatchX;
        this.leftPatchY = leftPatchY;
        this.rightPatchX = rightPatchX;
        this.rightPatchY = rightPatchY;
        this.longPatchX = longPatchX;
        this.longPatchY = longPatchY;
        this.typeRectangle = typeRectangle;
        this.typeFontSize = typeFontSize;
        this.symbolsRectangle = symbolsRectangle;
        this.symbolWidth = symbolWidth;
        this.symbolHeight = symbolHeight;
        this.symbolHorizontalPadding = symbolHorizontalPadding;
        this.pointsRectangle = pointsRectangle;
        this.pointsFontSize = pointsFontSize;
        this.artRectangle = artRectangle;
        this.nameRectangle = nameRectangle;
        this.nameFontSize = nameFontSize;
        this.textRectangle = textRectangle;
        this.textDark = textDark;
        this.textLight = textLight;
    }

    private final boolean createImageFiles;
    private final boolean createSheetFiles;
    private final int cardWidth;
    private final int cardHeight;
    private final int sheetWidth;
    private final int sheetHeight;
    private final int numberOfCardsWide;
    private final int numberOfCardsHigh;
    private final int numberOfCardsSheet;
    private final String fontFileName;
    private final String charmTemplateFileName;
    private final String bagTemplateFileName;
    private final String multiSymbolFileName;
    private final int multiSymbolLeftX;
    private final int multiSymbolLeftY;
    private final int multiSymbolRightX;
    private final int multiSymbolRightY;
    private final String whitePatchLeftFileName;
    private final String whitePatchRightFileName;
    private final String whiteLongPatchFileName;
    private final String blackPatchLeftFileName;
    private final String blackPatchRightFileName;
    private final String blackLongPatchFileName;
    private final int leftPatchX;
    private final int leftPatchY;
    private final int rightPatchX;
    private final int rightPatchY;
    private final int longPatchX;
    private final int longPatchY;
    private final Rectangle typeRectangle;
    private final int typeFontSize;
    private final Rectangle symbolsRectangle;
    private final int symbolWidth;
    private final int symbolHeight;
    private final int symbolHorizontalPadding;
    private final Rectangle pointsRectangle;
    private final int pointsFontSize;
    private final Rectangle artRectangle;
    private final Rectangle nameRectangle;
    private final int nameFontSize;
    private final Rectangle textRectangle;
    private final Color textDark;
    private final Color textLight;

    public void drawCardsAndSheets(List<Card> cards) throws IOException {
        System.out.println(new Date() + " Start of drawing cards.");

        String outputDir = outputDir();

        BufferedImage sheetImage = new BufferedImage(sheetWidth, sheetHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics sheetGraphics = sheetImage.createGraphics();
        sheetGraphics.setColor(Color.WHITE);
        sheetGraphics.fillRect(0, 0, sheetWidth, sheetHeight);

        BufferedImage cardImage = new BufferedImage(cardWidth, cardHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics cardGraphics = cardImage.createGraphics();

        for (int i = 1, j = 1; i <= cards.size(); i++) {
            try {
                drawCard(cards.get(i - 1), cardGraphics);
                if (createImageFiles) {
                    ImageIO.write(cardImage, "PNG", new File(outputDir, i + ".png"));
                }
                if (createSheetFiles) {
                    int sheetX = ((j - 1) % numberOfCardsWide) * (cardWidth + 1);
                    int sheetY = (((j - 1) / numberOfCardsWide) % numberOfCardsHigh) * (cardHeight + 1);
                    sheetGraphics.drawImage(cardImage, sheetX, sheetY, null);

                    if (i == cards.size()) {
                        ImageIO.write(sheetImage, "PNG", new File(outputDir, "cardSheet" + ((j / numberOfCardsSheet) + 1) + ".png"));
                    } else if (j % numberOfCardsSheet == 0) {
                        ImageIO.write(sheetImage, "PNG", new File(outputDir, "cardSheet" + j / numberOfCardsSheet + ".png"));
                        sheetGraphics.fillRect(0, 0, sheetWidth, sheetHeight);
                    }
                    j++;
                }
            } catch (Exception e) {
                System.out.println("*** Error on card number " + i);
                System.out.println(cards.get(i - 1).toString());

                //if there is an error on the final card the last sheet must be printed here
                if (createSheetFiles && i == cards.size() && (j - 1) % numberOfCardsSheet != 0) {
                    ImageIO.write(sheetImage, "PNG", new File(outputDir, "cardSheet" + ((j / numberOfCardsSheet) + 1) + ".png"));
                }
            }
        }

        sheetGraphics.dispose();
        cardGraphics.dispose();

        System.out.println(new Date() + " End of drawing cards.");
    }

    void drawCard(Card card, Graphics cardGraphics) throws IOException {
        if (Objects.equals(card.getCardType(), Card.CardType.OTHER)) {
            cardGraphics.drawImage(ImageIO.read(new File("./input/art/" + card.getArtName() + ".png")), 0, 0, null);
        } else {
            if (Objects.equals(card.getCardType(), Card.CardType.CHARM)) {
                cardGraphics.drawImage(ImageIO.read(new File("./input/" + charmTemplateFileName)), 0, 0, null);
                if (Objects.equals(card.getGameSize(), Card.GameSize.MULTIPLAYER_LEFT)) {
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + multiSymbolFileName)), multiSymbolLeftX, multiSymbolLeftY, null);
                } else if (Objects.equals(card.getGameSize(), Card.GameSize.MULTIPLAYER_RIGHT)) {
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + multiSymbolFileName)), multiSymbolRightX, multiSymbolRightY, null);
                }
            } else {
                cardGraphics.drawImage(ImageIO.read(new File("./input/" + bagTemplateFileName)), 0, 0, null);
            }

            if (Objects.equals(card.getCardType(), Card.CardType.CHARM)) {
                if (Objects.equals(card.getEffectType(), Card.EffectType.STATIC) || Objects.equals(card.getEffectType(), Card.EffectType.BOTH)) {
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + blackPatchLeftFileName)), leftPatchX, leftPatchY, null);
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + blackPatchRightFileName)), rightPatchX, rightPatchY, null);
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + blackLongPatchFileName)), longPatchX, longPatchY, null);
                    cardGraphics.setColor(textLight);
                } else {
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + whitePatchLeftFileName)), leftPatchX, leftPatchY, null);
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + whitePatchRightFileName)), rightPatchX, rightPatchY, null);
                    cardGraphics.drawImage(ImageIO.read(new File("./input/symbol/" + whiteLongPatchFileName)), longPatchX, longPatchY, null);
                    cardGraphics.setColor(textDark);
                }
            } else {
                cardGraphics.setColor(textDark);
            }

            drawText(cardGraphics, card.getCardTypeString(), typeRectangle, typeFontSize);
            drawSymbols(cardGraphics, card);
            drawText(cardGraphics, card.getPoints(), pointsRectangle, pointsFontSize);
            drawText(cardGraphics, card.getCardName(), nameRectangle, card.getNameFontSize().isEmpty() ? nameFontSize : Integer.parseInt(card.getNameFontSize()));
            drawArt(cardGraphics, card);
            wrapDrawText(cardGraphics, card, textRectangle);
        }
    }

    void wrapDrawText(Graphics g, Card card, Rectangle rectangle) {
        if (card.getText().isEmpty()) {
            return;
        }
        if (!card.getWrapLength().isEmpty() && !card.getFontSize().isEmpty()) {
            String[] lines =
                    Arrays.stream(card.getText().split("\n"))
                            .flatMap(str -> Arrays.stream(WordUtils.wrap(str, Integer.parseInt(card.getWrapLength()), "\n", true).split("\n")))
                            .toArray(String[]::new);
            drawText(g, lines, rectangle, Integer.parseInt(card.getFontSize()), true);
        } else if (card.getWrapLength().isEmpty() && !card.getFontSize().isEmpty()) {
            drawText(g, card.getText().split("\n"), rectangle, Integer.parseInt(card.getFontSize()), true);
        } else {
            String[] lines = WordUtils.wrap(card.getText(), 25, "\n", true).split("\n");
            if (lines.length <= 3) {
                drawText(g, lines, rectangle, 55, true);
            } else if (lines.length == 4) {
                drawText(g, WordUtils.wrap(card.getText(), 28, "\n", true).split("\n"), rectangle, 50, true);
            } else if (lines.length == 5) {
                drawText(g, WordUtils.wrap(card.getText(), 35, "\n", true).split("\n"), rectangle, 45, true);
            } else {
                drawText(g, WordUtils.wrap(card.getText(), 38, "\n", true).split("\n"), rectangle, 40, true);
            }
        }
    }

    void drawText(Graphics g, String text, Rectangle rectangle, int fontsize) {
        drawText(g, new String[]{text}, rectangle, fontsize, false);
    }

    void drawText(Graphics g, String[] lines, Rectangle rectangle, int fontsize, boolean borderedText) {
        Font font;
        if (!fontFileName.isEmpty()) {
            font = getFont(fontFileName, fontsize);
        } else {
            font = new Font(null, Font.PLAIN, fontsize);
        }
        FontMetrics metrics = g.getFontMetrics(font);
        g.setFont(font);

        int multiLineOffset = (lines.length - 1) * metrics.getHeight() * -1 / 2;

        for (String line : lines) {
            if (!line.isEmpty()) {
                int x = rectangle.x + (rectangle.width - metrics.stringWidth(line)) / 2;
                int y = rectangle.y + ((rectangle.height - metrics.getHeight()) / 2) + metrics.getAscent() + multiLineOffset;
                if (borderedText) {
                    borderedTextDraw(g, line, x, y);
                } else {
                    g.drawString(line, x, y);
                }
            }
            multiLineOffset += metrics.getHeight();
        }
    }

    Font getFont(String fileName, int fontsize) {
        Font font = null;
        try {
            File file = new File("./input/fonts/" + fileName);
            font = Font.createFont(Font.TRUETYPE_FONT, file).deriveFont((float) fontsize);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return font;
    }

    void borderedTextDraw(Graphics g, String line, int x, int y) {
        g.setColor(textDark);
        for (int i = 1; i >= -1; i--) {
            for (int j = 1; j >= -1; j--) {
                g.drawString(line, x + i, y + j);
            }
        }
        g.setColor(textLight);
        g.drawString(line, x, y);
    }

    void drawSymbols(Graphics g, Card card) throws IOException {
        if (card.getSymbols() == null || card.getSymbols().length() > 6 || card.getSymbols().isEmpty()) {
            throw new RuntimeException("incompatible symbols in: " + card.getSymbols());
        }

        char[] symbolArray = card.getSymbols().toCharArray();
        int symbolCount = Objects.equals(card.getCardType(), Card.CardType.BAG) ? symbolArray.length : 1;
        int horizontalOffset =
                (int) (symbolsRectangle.getX()
                        + ((symbolsRectangle.getWidth() - symbolWidth) / 2)
                        - ((symbolCount - 1) * ((double) (symbolWidth + symbolHorizontalPadding) / 2)));
        int verticalOffset =
                (int) (symbolsRectangle.getY()
                        + (symbolsRectangle.getHeight() - symbolHeight) / 2);

        if (Objects.equals(card.getCardType(), Card.CardType.BAG)) {
            for (char symbol : symbolArray) {
                g.drawImage(
                        ImageIO.read(new File("./input/symbol/" + symbol + "B.png")),
                        horizontalOffset,
                        verticalOffset,
                        null);

                horizontalOffset += symbolWidth + symbolHorizontalPadding;
            }
        } else if (Objects.equals(card.getCardType(), Card.CardType.CHARM)) {
            g.drawImage(
                    ImageIO.read(new File("./input/symbol/" + card.getSymbols() + "C.png")),
                    horizontalOffset,
                    verticalOffset,
                    null);
        }
    }

    void drawArt(Graphics g, Card card) throws IOException {
        BufferedImage art;

        if (!card.getArtName().isEmpty()) {
            art = ImageIO.read(new File("./input/art/" + card.getArtName() + ".png"));
        } else if (Objects.equals(card.getCardType(), Card.CardType.BAG)) {
            art = ImageIO.read(new File("./input/bag.png"));
        } else {
            art = ImageIO.read(new File("./input/charm.png"));
        }

        g.drawImage(
                resizeImage(art, (int) artRectangle.getWidth(), (int) artRectangle.getHeight()),
                (int) artRectangle.getX(),
                (int) artRectangle.getY(),
                null);
    }

    BufferedImage resizeImage(BufferedImage image, int width, int height) {
        if (image.getWidth() == width && image.getHeight() == height) {
            return image;
        }
        return Scalr.resize(image, width, height);
    }

    String outputDir() {
        String outputDir = "./output/" + new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());

        if (new File(outputDir).mkdirs()) {
            return outputDir;
        } else {
            throw new RuntimeException("Output directory unable to be created");
        }
    }
}
