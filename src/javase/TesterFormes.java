package javase;

import javase.interfaces.Shape;
import javase.model.Line;
import javase.model.Square;
import javase.model.Triangle;

import java.util.ArrayList;
import java.util.List;

public class TesterFormes {
    public static void main(String[] args) {

        List<Shape> shapes = new ArrayList<>();


        Line line1 = new Line(9,"__");
        Line line2 = new Line(6,"__");

        System.out.printf(" ---------- LINE %s ----------\n", line1.getVersion());
        System.out.println(line1.draw());
        System.out.println("\n");


        Square square1 = new Square(9,"()");
        Square square2 = new Square(6,"()");

        System.out.printf(" ---------- SQUARE %s ----------\n", square1.getVersion());

        System.out.println(square1.draw());

        System.out.println("\n");

        Triangle triangle1 = new Triangle(9,"/ ");
        Triangle triangle2 = new Triangle(6,"/ ");

        System.out.printf(" ---------- TRIANGLE %s ----------\n", triangle1.getVersion());

        System.out.println(triangle1.draw());


        System.out.println();


        // SHAPES SERVER FORMES
        shapes.add(line2);
        shapes.add(square2);
        shapes.add(triangle2);

        FormServer.displayAllFormes(shapes);
        System.out.println("FIN...");
    }
}
