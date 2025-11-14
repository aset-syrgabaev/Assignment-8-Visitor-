package visitor.visitor;

import visitor.model.Circle;
import visitor.model.Rectangle;

public class AreaVisitor implements ShapeVisitor {

    private double totalArea;

    @Override
    public void visitCircle(Circle circle) {
        double area = Math.PI * circle.getRadius() * circle.getRadius();
        totalArea += area;
    }

    @Override
    public void visitRectangle(Rectangle rectangle) {
        double area = rectangle.getWidth() * rectangle.getHeight();
        totalArea += area;
    }

    public double getTotalArea() {
        return totalArea;
    }
}
