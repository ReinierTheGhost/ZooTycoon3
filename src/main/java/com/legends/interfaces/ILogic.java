package com.legends.interfaces;

import com.legends.core.MouseInput;

/** Defines the lifecycle hooks implemented by game logic managed by the engine. */
public interface ILogic {

    /** Initializes game resources and state.
     * @throws Exception if initialization fails
     */
    void init() throws Exception;

    /** Reads game-specific input for the current frame. */
    void input();

    /** Advances game state by the supplied time interval.
     * @param interval elapsed time represented by this update
     * @param input current mouse input state
     */
    void update(float interval, MouseInput input);

    /** Renders the current game state. */
    void render();

    /** Releases resources owned by the game logic. */
    void cleanup();
}
