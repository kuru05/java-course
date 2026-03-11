package javase.model;


import javase.interfaces.Shape;

public class Square extends ShapeAbs implements Shape {
    public Square(Integer dimension, String symbol) {
        super(dimension, symbol);
    }

    @Override
    public String draw() {
        var s = "";
        for (int i = 1; i<=getDimension(); i++) {
            for (int j = 1; j <= getDimension(); j++) {
                s +=getSymbol();
            }
        s +="\n";
        }
        return s;
    }
}
