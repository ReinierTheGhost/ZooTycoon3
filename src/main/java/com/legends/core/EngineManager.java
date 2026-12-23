package com.legends.core;

import com.legends.interfaces.ILogic;
import com.legends.Main;
import com.legends.utils.Constants;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;

import static org.lwjgl.glfw.GLFW.*;

/** Initializes and coordinates the window, game logic, input, and frame loop. */
public class EngineManager {

    public static final long NANOSECOND = 1000000000L;
    public static final float FRAME_RATE = 160;

    private static int fps;
    private static float frameTime = 1.0f / FRAME_RATE;

    private boolean isRunning;

    private WindowManager window;
    private MouseInput mouseInput;
    private ILogic gameLogic;
    private GLFWErrorCallback errorCallback;


    /** Initializes GLFW callbacks and each engine subsystem. */
    private void init() throws Exception {
        GLFW.glfwSetErrorCallback(errorCallback = GLFWErrorCallback.createPrint(System.err));
        window = Main.getWindow();
        gameLogic = Main.getGame();
        mouseInput = new MouseInput();
        window.init();
        gameLogic.init();
        mouseInput.init();
    }

    /** Initializes the engine and starts the main loop if it is not already running.
     * @throws Exception if a subsystem fails to initialize
     */
    public void start() throws Exception {
        init();
        if(isRunning)
            return;
        run();
    }

    /** Runs fixed-interval updates and renders frames until the window closes. */
    public void run() {
        this.isRunning = true;
        int frames = 0;
        long frameCounter = 0;
        long lastTime = System.nanoTime();
        double unprocessedTime = 0;

        while (isRunning) {
            long startTime = System.nanoTime();
            long passedTime = startTime - lastTime;
            lastTime = startTime;

            unprocessedTime += passedTime / (double) NANOSECOND;
            frameCounter += passedTime;

            window.pollEvents();

            if (window.windowShouldClose()) {
                stop();
            }

            while (unprocessedTime >= frameTime) {
                mouseInput.input();
                gameLogic.input();
                gameLogic.update(frameTime, mouseInput);
                unprocessedTime -= frameTime;
            }

            gameLogic.render();
            window.update();
            frames++;

            if (frameCounter >= NANOSECOND) {
                setFps(frames);
                window.setTitle(Constants.TITLE + " | FPS: " + getFps());
                frames = 0;
                frameCounter = 0;
            }
        }

        cleanup();
    }

    /** Signals the main loop to exit. */
    private void stop(){
        if(!isRunning)
            return;
        isRunning = false;
    }

    /** Collects mouse and game input for a frame. */
    private void input(){
        mouseInput.input();
        gameLogic.input();
    }

    /** Renders the game and presents the resulting frame. */
    private void render(){
        gameLogic.render();
        window.update();
    }

    /** Advances game logic by one update interval.
     * @param interval elapsed time represented by this update
     */
    private void update(float interval) {
        gameLogic.update(interval, mouseInput);
    }

    /** Releases window, game, and GLFW resources after the loop exits. */
    private void cleanup(){
        window.cleanup();
        gameLogic.cleanup();
        errorCallback.free();
        glfwTerminate();
    }

    /** Returns the most recently calculated frames-per-second value.
     * @return the current FPS count
     */
    public static int getFps() {
        return fps;
    }

    /** Updates the shared frames-per-second value.
     * @param fps calculated FPS count
     */
    public static void setFps(int fps) {
        EngineManager.fps = fps;
    }
}
