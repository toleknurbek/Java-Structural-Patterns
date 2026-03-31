public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(new TV(), new AudioSystem(), new DVDPlayer(), new GameConsole());
        homeTheater.watchMovie();
        homeTheater.playGame("Minecraft");

        System.out.println("\n" + "=".repeat(20) + "\n");

        Directory root = new Directory("Root");
        Directory work = new Directory("Work");
        work.addComponent(new File("Project.java", 10));
        root.addComponent(work);
        root.addComponent(new File("Image.png", 500));

        root.display("");
        System.out.println("Жалпы өлшем: " + root.getSize() + " KB");
    }
}