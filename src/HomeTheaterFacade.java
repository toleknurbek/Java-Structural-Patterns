public class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audio;
    private DVDPlayer dvd;
    private GameConsole console;

    public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
        this.tv = tv;
        this.audio = audio;
        this.dvd = dvd;
        this.console = console;
    }

    public void watchMovie() {
        System.out.println("\n--- Фильм көру режимі ---");
        tv.on();
        audio.on();
        audio.setVolume(20);
        dvd.play();
    }

    public void endMovie() {
        System.out.println("\n--- Кино аяқталды, жүйені өшіру ---");
        dvd.stop();
        audio.off();
        tv.off();
    }

    public void playGame(String gameName) {
        System.out.println("\n--- Ойын режимі ---");
        tv.on();
        console.on();
        console.startGame(gameName);
    }

    public void listenToMusic() {
        System.out.println("\n--- Музыка тыңдау режимі ---");
        tv.on();
        audio.on();
        audio.setVolume(15);
    }
}