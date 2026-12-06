public class Game extends program {

    public enum Genre {Fighting, Action, RPG, JRPG, Platformer}
    private Genre genre;
    public Game(String name, int size, Genre genre) {
        super(name, size);
        this.genre = genre;
    }

    private void play(){
        System.out.println("The Game Is Playing!");

    }

    public void run() {
        play();
    }
}
