package javase;

import javase.interfaces.Shape;
import java.util.List;


public class FormServer {
    public static void displayAllFormes(List<Shape> shapes) {
        for (Shape shape : shapes) {
            System.out.println(shape.draw());
        }
    }
}
