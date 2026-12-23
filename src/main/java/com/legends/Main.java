package com.legends;

import com.legends.core.EngineManager;
import com.legends.core.WindowManager;
import com.legends.test.TestGame;
import com.legends.utils.Constants;

/** Starts the application and exposes its shared window and game instances. */
public class Main {

    private static WindowManager window;
//    private static EngineManager engine;
    private static TestGame game;

    /** Creates the window and game, then starts the engine loop.
     * @param args command-line arguments (currently unused)
     */
    public static void main(String[] args) {
        window = new WindowManager(Constants.TITLE, 1600, 900, false);
        game = new TestGame();

        EngineManager engine = new EngineManager();

        try {
            engine.start();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    /** Returns the application window shared with engine components.
     * @return the configured window manager
     */
    public static WindowManager getWindow() {
        return window;
    }

    /** Returns the game logic instance used by the engine.
     * @return the configured test game
     */
    public static TestGame getGame() {
        return game;
    }
}