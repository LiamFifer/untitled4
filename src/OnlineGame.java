public class OnlineGame extends Game{

    private int players;
    private boolean connected = false;

    public OnlineGame(String name, int size, Game.Genre genre, int players) {
        super(name, size, genre);
        this.players = players;
    }
    void connect(){
        System.out.println("Connected To The Server!");
        connected = true;
    }


    public void play() {
        if (connected){
            System.out.println("The Game Is Playing!");
        }
    }
}
