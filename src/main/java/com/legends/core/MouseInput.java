package com.legends.core;

import com.legends.Main;
import org.joml.Vector2f;

import static org.lwjgl.glfw.GLFW.*;

/** Captures mouse position changes, cursor presence, and mouse-button state. */
public class MouseInput {
    private final Vector2f priviousPosition, curentPosition;
    private final Vector2f displVec;

    private boolean inWindow = false, leftButtonPressed = false, rightButtonPressed = false;

    /** Creates input state with the cursor's initial position unset. */
    public MouseInput(){
        priviousPosition = new Vector2f(-1, -1);
        curentPosition = new Vector2f(0, 0);
        displVec = new Vector2f();
    }

    /** Registers GLFW callbacks on the application's window. */
    public void init(){
        glfwSetCursorPosCallback(Main.getWindow().getWindow(), (window, xpos, ypos) -> {
            curentPosition.x = (float) xpos;
            curentPosition.y = (float) ypos;
        });

        glfwSetCursorEnterCallback(Main.getWindow().getWindow(), (window, entered) -> {
            inWindow = entered;
        });

        glfwSetMouseButtonCallback(Main.getWindow().getWindow(), (window, button, action, mods) -> {
            leftButtonPressed = button == GLFW_MOUSE_BUTTON_1 && action == GLFW_PRESS;
            rightButtonPressed = button == GLFW_MOUSE_BUTTON_2 && action == GLFW_PRESS;
        });
    }

    /** Calculates mouse displacement since the previous input update. */
    public void input(){
        displVec.x = 0;
        displVec.y = 0;
        if (priviousPosition.x > 0 && priviousPosition.y > 0 && inWindow) {
            double x = curentPosition.x - priviousPosition.x;
            double y = curentPosition.y - priviousPosition.y;
            boolean rotateX = x != 0;
            boolean rotateY = y != 0;
            if (rotateX)
                displVec.y = (float) x;
            if (rotateY)
                displVec.x = (float) y;
        }
        priviousPosition.x = curentPosition.x;
        priviousPosition.y = curentPosition.y;
    }

    /** Reports whether the left mouse button is currently pressed.
     * @return {@code true} while the left button is pressed
     */
    public boolean isLeftButtonPressed() {
        return leftButtonPressed;
    }

    /** Reports whether the right mouse button is currently pressed.
     * @return {@code true} while the right button is pressed
     */
    public boolean isRightButtonPressed() {
        return rightButtonPressed;
    }

    /** Returns the displacement calculated by the most recent input update.
     * @return the mutable mouse displacement vector
     */
    public Vector2f getDisplVec() {
        return displVec;
    }
}
