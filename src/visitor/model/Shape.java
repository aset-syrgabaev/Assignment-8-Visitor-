package visitor.model;

import visitor.visitor.ShapeVisitor;

public interface Shape {
    void accept(ShapeVisitor visitor);
}
