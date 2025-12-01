/**
 * Item.java
 *
 * Generic container class that holds a tile of any type (ImageTile or ColorTile).
 * It extends Region and adds the tile to its children so it can be shown in the scene graph.
 *
 * Note: The assignment instructions showed casting to Node in the constructor;
 * we follow that approach here so the class stays generic (no type bounds).
 */

import javafx.scene.Node;
import javafx.scene.layout.Region;

public class Item<T> extends Region {
    private T tile;

    public Item(T tile) {
        this.tile = tile;
        // The tile is expected to be a Node (ImageTile or ColorTile).
        // The cast is used exactly as the assignment specifies.
        getChildren().add((Node) tile);
    }

    public T getTile() {
        return tile;
    }

    public void setTile(T tile) {
        this.tile = tile;
        getChildren().clear();
        getChildren().add((Node) tile);
    }
}
