public class Node {
    private String name;
    Node left,right,parent;
    NodeColour colour;

    public Node(String name) { this.name = name; this.colour = NodeColour.RED; }
}
