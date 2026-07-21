import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class RBT {
    private static final int NODE_WIDTH = 64;
    private static final int NODE_LENGTH = 64;
    private static final int H_GAP = 32;
    private static final int V_GAP = 160;
    private static final double LAYOUT_OFFSETZERO = 280;

    private final Node TNULL;
    private Node root;
    private int nodeCount = 0;

    private final Consumer<String> logSink;
    private List<Step> steps = new ArrayList<>();

    public RBT (Consumer<String> logSink) {
        this.logSink = logSink;
        TNULL = new Node("");
        TNULL.colour = NodeColour.BLACK;
        TNULL.left = TNULL;
        TNULL.right = TNULL;
        TNULL.parent = TNULL;
        root = TNULL;
    }

    public int nodeCount () { return nodeCount; }
    public void reset () { root = TNULL; nodeCount = 0; }
    private void log (String message) { logSink.accept(message); }

    // Layout
    TreeSnapshot snapshot(Node r) {
        Map <Node, NodeColour> colours = new HashMap<>();
        Map <Node, Point2D.Double> poss = new HashMap<>();
        List <Node []> edges = new ArrayList<>();
        if (r != TNULL) { snapshotRecurse(r, 0, 0, LAYOUT_OFFSETZERO, colours, poss, edges); }

        return new TreeSnapshot(colours, poss, edges);
    }

    private void snapshotRecurse
            (Node node, double x, double y, double offset,
             Map<Node,NodeColour> colours, Map<Node, Point2D.Double> poss, List<Node[]> edges) {
        if (node == TNULL) return;
        colours.put (node, node.colour);
        poss.put (node, new Point2D.Double(x,y));
        if (node.left != TNULL) {
            edges.add(new Node[]{node, node.left});
            snapshotRecurse(node.left, x - offset, y + V_GAP, offset / 1.6, colours, poss, edges);
        }
        if (node.right != TNULL) {
            edges.add (new Node[]{node, node.right});
            snapshotRecurse(node.right, x + offset, y + V_GAP, offset / 1.6, colours, poss, edges);
        }
    }

    // Queries

    // Mutations

}
