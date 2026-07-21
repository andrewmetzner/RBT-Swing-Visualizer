import com.sun.source.tree.Tree;

import java.awt.geom.Point2D;
import java.util.List;
import java.util.Map;

public class TreeSnapshot {
    private final Map<Node, NodeColour> colours;
    private final Map<Node, Point2D.Double> poss;
    private final List<Node []> edges;

    public TreeSnapshot
            (Map <Node, NodeColour> colours, Map <Node, Point2D.Double> poss, List <Node []> edges) {
        this.colours = colours;
        this.poss = poss;
        this.edges = edges;
    }
}
