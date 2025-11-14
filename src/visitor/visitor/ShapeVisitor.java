package visitor.visitor;

import visitor.model.Circle;
import visitor.model.Rectangle;

public interface ShapeVisitor {
    void visitCircle(Circle circle);
    void visitRectangle(Rectangle rectangle);
}
