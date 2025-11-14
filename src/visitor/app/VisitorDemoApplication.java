package visitor.app;

import java.util.ArrayList;
import java.util.List;
import visitor.model.Circle;
import visitor.model.Rectangle;
import visitor.model.Shape;
import visitor.visitor.AreaVisitor;
import visitor.visitor.PerimeterVisitor;

public class VisitorDemoApplication {

    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(2));
        shapes.add(new Rectangle(3, 4));
        shapes.add(new Circle(1.5));

        AreaVisitor areaVisitor = new AreaVisitor();
        PerimeterVisitor perimeterVisitor = new PerimeterVisitor();

        for (Shape shape : shapes) {
            shape.accept(areaVisitor);
            shape.accept(perimeterVisitor);
        }

        System.out.println("Total area: " + areaVisitor.getTotalArea());
        System.out.println("Total perimeter: " + perimeterVisitor.getTotalPerimeter());
    }
}
