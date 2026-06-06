
import java.util.ArrayList;
import java.util.List;

public class EnemyNode {
    String name;
    List<EnemyNode> children;

    public EnemyNode(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public void addChild(EnemyNode child) {
        children.add(child);
    }

    public List<EnemyNode> getChildren() {
        return children;
    }

    public String getName() {
        return name;
    }
}
