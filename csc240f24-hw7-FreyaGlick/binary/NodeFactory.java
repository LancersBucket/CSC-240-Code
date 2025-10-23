package binary;

import java.util.Random;

public class NodeFactory {
    private Node[] currentOps;
    private int numIndepVars;

    public NodeFactory(Binop[] b, int numVars) {
        Node[] ops = new Node[b.length];
        for (int i = 0; i < b.length; i++) {
            ops[i] = new Node(b[i],null,null);
        }
        this.currentOps = ops;

        this.numIndepVars = numVars;
    }

    public Node getOperator(Random rand) {
        return (Node)(currentOps[rand.nextInt(currentOps.length)].clone());
    }
    public Node getTerminal(Random rand) {
        int i = rand.nextInt(numIndepVars+1);
        if (i < numIndepVars) {
            return new Node(new Variable(i));
        }
        else {
            return new Node(new Const(rand.nextDouble()));
        }
    }
    public int getNumOps() {
        return currentOps.length;
    }
    public int getNumIndepVars() {
        return numIndepVars;
    }
}
