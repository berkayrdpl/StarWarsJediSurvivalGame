import java.util.LinkedList;
import java.util.Queue;

public class EnemyTree {
    EnemyNode root;

    public EnemyTree() {
        root = new EnemyNode("Darth Vader");

        EnemyNode commander1 = new EnemyNode("Commander 1");
        EnemyNode commander2 = new EnemyNode("Commander 2");
        EnemyNode commander3 = new EnemyNode("Commander 3");

        root.addChild(commander1);
        root.addChild(commander2);
        root.addChild(commander3);

        // Commander 1'in askerleri
        commander1.addChild(new EnemyNode("Stormtrooper A1"));
        commander1.addChild(new EnemyNode("Stormtrooper A2"));
        commander1.addChild(new EnemyNode("Stormtrooper A3"));

        // Commander 2'nin askerleri
        commander2.addChild(new EnemyNode("Stormtrooper B1"));
        commander2.addChild(new EnemyNode("Stormtrooper B2"));
        commander2.addChild(new EnemyNode("Stormtrooper B3"));

        // Commander 3'ün askerleri
        commander3.addChild(new EnemyNode("Stormtrooper C1"));
        commander3.addChild(new EnemyNode("Stormtrooper C2"));
        commander3.addChild(new EnemyNode("Stormtrooper C3"));
    }

    public Queue<String> getEnemyWaveQueue() {
        Queue<String> enemyQueue = new LinkedList<>();
        postOrder(root, enemyQueue);
        return enemyQueue;
    }

    private void postOrder(EnemyNode node, Queue<String> queue) {
        for (EnemyNode child : node.getChildren()) {
            postOrder(child, queue);
        }
        queue.add(node.getName());
    }
}
