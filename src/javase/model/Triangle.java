package javase.model;

import javase.interfaces.Shape;

public class Triangle extends ShapeAbs implements Shape {
    public Triangle(Integer dimension, String symbol) {
        super(dimension, symbol);
    }

    @Override
    public String draw() {
        var s = "";
        for (int i = 1; i <= getDimension(); i++) {

            for (int j = 1; j <= i; j++) {
                s += getSymbol();
            }
            s +="\n";
        }
        return s;
    }
}
