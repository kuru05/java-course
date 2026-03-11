package javase.model;

public abstract class ShapeAbs {
    private static final String VERSION = " French Model 1.0";


    private final Integer dimension;
    private final String symbol;

    public ShapeAbs(Integer dimension, String symbol) {
        this.dimension = dimension;
        this.symbol = symbol;
    }

    public Integer getDimension() {
        return dimension;
    }

    public String getSymbol() {
        return symbol;
    }

    public abstract String draw();

    public String getVersion() {
        return VERSION;
    }

    @Override
    public String toString() {
        return "Shape{" +
                "dimension=" + dimension +
                ", symbol='" + symbol + '\'' +
                '}';
    }

}
