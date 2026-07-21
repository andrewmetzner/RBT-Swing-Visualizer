import java.awt.geom.Point2D;
import java.util.List;
import java.util.Map;

public class Step {
    enum Type { INSERT_LEAF, REMOVE_NODE, RECOLOUR, RESTRUCTURE }
    private final Type type;
    private Node node;
    List<RecolourChange> changes;
    Map<Node, Point2D.Double> beforePoss;
    TreeSnapshot snap;

    public Step(Type type) { this.type = type; }
}
