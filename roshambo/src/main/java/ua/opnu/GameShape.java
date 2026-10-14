package ua.opnu;

public class GameShape {

    @Override
    public String toString() {
        return "Game shape";
    }
}
class Rock extends GameShape {
    @Override
    public String toString() {
        return "Камінь";
    }
}
class Paper extends GameShape {
    @Override
    public String toString() {
        return "Папір";
    }
}
class Scissors extends GameShape {
    @Override
    public String toString() {
        return "Ножиці";
    }
}
