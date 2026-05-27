import ui.App;
import ui.StartConfig;

public class Main {
    public static void main(String[] args) {
        StartConfig config = StartConfig.CONFIG;
        App app = new App(config);
        app.run();
    }
}
