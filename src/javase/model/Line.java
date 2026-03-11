package javase.model;


import javase.interfaces.Shape;

public class Line extends ShapeAbs implements Shape {
    public Line(Integer dimension, String symbol) {
        super(dimension, symbol);
    }

    @Override
    public String draw() {
        var s ="";
        for (int i = 1; i <= getDimension(); i++) {
            s += getSymbol();

        }
        return s;
    }


}
