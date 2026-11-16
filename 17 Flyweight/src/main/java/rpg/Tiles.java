package rpg;

class BuildingTile extends Tile {
    public char getCharacter() { return 'B'; }
    public String getType() { return "building"; }
    public void action() { System.out.println("You enter a building."); }
}

class ForestTile extends Tile {
    public char getCharacter() { return 'F'; }
    public String getType() { return "forest"; }
    public void action() { System.out.println("You wander through the forest."); }
}

class RoadTile extends Tile {
    public char getCharacter() { return 'R'; }
    public String getType() { return "road"; }
    public void action() { System.out.println("You walk along the road."); }
}

class SwampTile extends Tile {
    public char getCharacter() { return 'S'; }
    public String getType() { return "swamp"; }
    public void action() { System.out.println("You trudge through the murky swamp."); }
}

class WaterTile extends Tile {
    public char getCharacter() { return 'W'; }
    public String getType() { return "water"; }
    public void action() { System.out.println("You wade through the water."); }
}
