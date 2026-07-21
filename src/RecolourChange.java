public final class RecolourChange {
    private final Node node;
    private NodeColour fr;
    private NodeColour to;


    public RecolourChange(Node node, NodeColour fr, NodeColour to) {
        this.node = node;
        this.fr = fr;
        this.to = to;
    }
}
