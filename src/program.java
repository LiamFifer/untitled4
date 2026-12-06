public class program {

    private String name;
    private int size;

    public boolean isInstalled() {
        return installed;
    }

    public String getName() {
        return name;
    }

    public int getSize() {
        return size;
    }

    private boolean installed = false;

    public boolean isRunning() {
        return running;
    }

    private boolean running = false;
    public program(String name, int size) {
        this.name = name;
        this.size = size;
    }

    public void install(){
        System.out.println("The program is installed");
        installed = true;
    }
    public void run(){
        if (installed){
            System.out.println("The program is running");
        }
        running = true;
    }
}
