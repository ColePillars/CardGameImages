public class Card {
    private CardType cardType;
    private String points;
    private String symbols;
    private String artName;
    private String cardName;
    private String nameFontSize;
    private String text;
    private String wrapLength;
    private String fontSize;
    private GameSize gameSize;
    private EffectType effectType;

    public Card(
            CardType cardType,
            String points,
            String symbols,
            String artName,
            String cardName,
            String nameFontSize,
            String text,
            String wrapLength,
            String fontSize,
            GameSize gameSize,
            EffectType effectType) {
        this.cardType = cardType;
        this.points = points;
        this.symbols = symbols;
        this.artName = artName;
        this.cardName = cardName;
        this.nameFontSize = nameFontSize;
        this.text = text;
        this.wrapLength = wrapLength;
        this.fontSize = fontSize;
        this.gameSize = gameSize;
        this.effectType = effectType;
    }

    @Override
    public String toString() {
        return "Card{" +
                "cardType=" + cardType +
                ", points='" + points + '\'' +
                ", symbols='" + symbols + '\'' +
                ", artName='" + artName + '\'' +
                ", cardName='" + cardName + '\'' +
                ", nameFontSize='" + nameFontSize + '\'' +
                ", text='" + text + '\'' +
                ", wrapLength='" + wrapLength + '\'' +
                ", fontSize='" + fontSize + '\'' +
                ", gameSize=" + gameSize +
                ", effectType=" + effectType +
                '}';
    }

    public CardType getCardType() {
        return cardType;
    }

    public void setCardType(CardType cardType) {
        this.cardType = cardType;
    }

    public String getPoints() {
        return points;
    }

    public void setPoints(String points) {
        this.points = points;
    }

    public String getSymbols() {
        return symbols;
    }

    public void setSymbols(String symbols) {
        this.symbols = symbols;
    }

    public String getArtName() {
        return artName;
    }

    public void setArtName(String artName) {
        this.artName = artName;
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getNameFontSize() {
        return nameFontSize;
    }

    public void setNameFontSize(String nameFontSize) {
        this.nameFontSize = nameFontSize;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getWrapLength() {
        return wrapLength;
    }

    public void setWrapLength(String wrapLength) {
        this.wrapLength = wrapLength;
    }

    public String getFontSize() {
        return fontSize;
    }

    public void setFontSize(String fontSize) {
        this.fontSize = fontSize;
    }

    public EffectType getEffectType() {
        return effectType;
    }

    public void setEffectType(EffectType effectType) {
        this.effectType = effectType;
    }

    public GameSize getGameSize() {
        return gameSize;
    }

    public void setGameSize(GameSize gameSize) {
        this.gameSize = gameSize;
    }

    public String getCardTypeString() {
        switch (cardType) {
            case BAG:
                return "B";
            case CHARM:
                return "C";
            default:
                return "R";
        }
    }

    public static CardType getCardTypeFromString(String string) {
        switch (string) {
            case "B":
                return CardType.BAG;
            case "C":
                return CardType.CHARM;
            case "O":
                return CardType.OTHER;
            default:
                return CardType.UNKNOWN;
        }
    }

    public static GameSize getGameSizeFromString(String string) {
        switch (string) {
            case "S":
                return GameSize.SINGLE_PLAYER;
            case "M":
                return GameSize.MULTIPLAYER;
            case "L":
                return GameSize.MULTIPLAYER_LEFT;
            case "R":
                return GameSize.MULTIPLAYER_RIGHT;
            default:
                return GameSize.UNKNOWN;
        }
    }

    public static EffectType getEffectTypeFromString(String string) {
        switch (string) {
            case "N":
                return EffectType.NONE;
            case "E":
                return EffectType.ENTERS;
            case "S":
                return EffectType.STATIC;
            case "B":
                return EffectType.BOTH;
            default:
                return EffectType.UNKNOWN;
        }
    }

    public enum CardType {BAG, CHARM, OTHER, UNKNOWN}

    public enum GameSize {SINGLE_PLAYER, MULTIPLAYER, MULTIPLAYER_LEFT, MULTIPLAYER_RIGHT, UNKNOWN}

    public enum EffectType {NONE, ENTERS, STATIC, BOTH, UNKNOWN}
}
