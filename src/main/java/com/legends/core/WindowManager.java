package com.legends.core;

import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

import static com.legends.utils.Constants.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.stb.STBImage.*;
import static org.lwjgl.system.MemoryStack.stackPush;
import static org.lwjgl.system.MemoryUtil.NULL;
import static org.lwjgl.system.MemoryUtil.memFree;

/** Creates and manages the GLFW window, its OpenGL context, and projection state. */
public class WindowManager {


    private final String title;
    private final Matrix4f projectionMatrix;

    private int width, height;
    private long window;

    private boolean resize, vSync;

    /** Configures the window title, initial dimensions, and vertical synchronization.
     * @param title window title
     * @param width initial width in pixels, or zero to maximize
     * @param height initial height in pixels, or zero to maximize
     * @param vSync whether buffer swaps should use vertical synchronization
     */
    public WindowManager(String title, int width, int height, boolean vSync) {
        this.title = title;
        this.width = width;
        this.height = height;
        this.vSync = vSync;
        projectionMatrix = new Matrix4f();
    }

    /** Initializes GLFW, creates the window and OpenGL context, and configures rendering state. */
    public void init(){
        GLFWErrorCallback.createPrint(System.err).set();

        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        // Basic window hints
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GL_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GL_TRUE);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 2);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
        glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GL_TRUE);

        boolean maximized = false;
        if (width == 0 || height == 0){
            width = 100;
            height = 100;
            glfwWindowHint(GLFW_MAXIMIZED, GLFW_TRUE);
            maximized = true;
        }

        window = glfwCreateWindow(width, height, title, NULL, NULL);
        if (window == NULL)
            throw new RuntimeException("Failed to create the GLFW window");
        setWindowIcon(window);

        glfwSetFramebufferSizeCallback(window, (window, width, height) -> {
            this.width = width;
            this.height = height;
            this.setResize(true);
        });
        // ESC = close
        glfwSetKeyCallback(window, (window, key, scancode, action, mods) -> {
            if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE) {
                glfwSetWindowShouldClose(window, true);
            }
        });

        // Center window
        if (maximized){
            glfwMaximizeWindow(window);
        } else {
            GLFWVidMode vidMode = glfwGetVideoMode(glfwGetPrimaryMonitor());
            glfwSetWindowPos(window, (vidMode.width() - width) / 2, (vidMode.height() - height) / 2);
        }

        glfwMakeContextCurrent(window);
        if (isvSync())
            glfwSwapInterval(1); // vsync
        glfwShowWindow(window);

        // Create OpenGL capabilities *after* making context current
        GL.createCapabilities();

        glClearColor(0f, 0f, 0f, 1f);

        glEnable(GL_DEPTH_TEST);
        glEnable(GL_STENCIL_TEST);

        glViewport(0, 0, width, height);
        updateProjectionMatrix();
        setResize(false);
        glEnable(GL_CULL_FACE);
        glCullFace(GL_BACK);
    }

    /** Swaps the front and back buffers to display the rendered frame. */
    public void update() {
        glfwSwapBuffers(window);
    }

    /** Processes pending GLFW events and invokes registered callbacks. */
    public void pollEvents() {
        glfwPollEvents();
    }

    /** Destroys the GLFW window. */
    public void cleanup(){
        glfwDestroyWindow(window);
    }

    /** Sets the OpenGL color used when clearing the color buffer.
     * @param r red component
     * @param g green component
     * @param b blue component
     * @param a alpha component
     */
    public void setClearColor(float r, float g, float b, float a){
        glClearColor(r, g, b, a);
    }

    /** Checks whether a keyboard key is currently pressed.
     * @param keyCode GLFW key code to check
     * @return {@code true} if the key is pressed
     */
    public boolean isKeyPressed(int keyCode){
        return glfwGetKey(window, keyCode) == GLFW_PRESS;
    }

    /** Checks whether GLFW has requested that the window close.
     * @return {@code true} if the window should close
     */
    public boolean windowShouldClose(){
        return glfwWindowShouldClose(window);
    }

    /** Returns the title configured when this window manager was created.
     * @return configured title
     */
    public String getTitle() {
        return title;
    }

    /** Changes the visible window title.
     * @param title new window title
     */
    public void setTitle(String title){
        glfwSetWindowTitle(window, title);
    }

    /** Returns whether vertical synchronization is configured.
     * @return {@code true} if VSync is enabled
     */
    public boolean isvSync() {
        return vSync;
    }

    /** Updates the VSync setting used when the window context is initialized.
     * @param vSync whether to enable VSync
     */
    public void setvSync(boolean vSync) {
        this.vSync = vSync;
    }

    /** Reports whether the framebuffer resize callback has marked the window resized.
     * @return {@code true} if a resize is pending
     */
    public boolean isResize() {
        return resize;
    }

    /** Sets the pending resize flag.
     * @param resize whether a resize should be processed
     */
    public void setResize(boolean resize) {
        this.resize = resize;
    }

    /** Loads the configured classpath icon images and assigns them to a GLFW window.
     * @param window GLFW window handle
     */
    private static void setWindowIcon(long window) {
        // PNGs in resources (classpath). Voeg toe/verwijder wat je wil.
        String[] paths = {
                "/icons/zt2ult.png"
        };

        try (MemoryStack stack = stackPush()) {
            GLFWImage.Buffer icons = GLFWImage.malloc(paths.length, stack);

            // We bewaren de raw pixel buffers om ze na glfwSetWindowIcon weer vrij te geven
            ByteBuffer[] pixelBuffers = new ByteBuffer[paths.length];

            for (int i = 0; i < paths.length; i++) {
                ImageData img = loadIconRGBA(paths[i]);
                pixelBuffers[i] = img.pixels;

                icons.position(i);
                icons.width(img.width);
                icons.height(img.height);
                icons.pixels(img.pixels);
            }
            icons.position(0);

            glfwSetWindowIcon(window, icons);

            // STBImage levert native memory; die moet je vrijgeven
            for (ByteBuffer p : pixelBuffers) {
                if (p != null) stbi_image_free(p);
            }
        }
    }

    /** Decodes a classpath image into RGBA pixel data for use as a window icon.
     * @param resourcePath classpath path of the image resource
     * @return decoded image dimensions and native pixel buffer
     */
    private static ImageData loadIconRGBA(String resourcePath) {
        try (InputStream is = WindowManager.class.getResourceAsStream(resourcePath)) {
            if (is == null) throw new RuntimeException("Icon not found on classpath: " + resourcePath);

            byte[] bytes = is.readAllBytes();
            ByteBuffer fileData = MemoryUtil.memAlloc(bytes.length);
            fileData.put(bytes).flip();

            try (MemoryStack stack = stackPush()) {
                var w = stack.mallocInt(1);
                var h = stack.mallocInt(1);
                var comp = stack.mallocInt(1);

                // Force RGBA
                ByteBuffer pixels = stbi_load_from_memory(fileData, w, h, comp, 4);
                if (pixels == null) {
                    throw new RuntimeException("Failed to load icon " + resourcePath + ": " + stbi_failure_reason());
                }
                return new ImageData(w.get(0), h.get(0), pixels);
            } finally {
                memFree(fileData);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed reading icon: " + resourcePath, e);
        }
    }

    /** Holds decoded icon dimensions and the native RGBA pixel buffer.
     * @param width image width in pixels
     * @param height image height in pixels
     * @param pixels decoded RGBA pixel data
     */
    private record ImageData(int width, int height, ByteBuffer pixels) {}


    /** Returns the current framebuffer width in pixels.
     * @return framebuffer width
     */
    public int getWidth() {
        return width;
    }

    /** Returns the current framebuffer height in pixels.
     * @return framebuffer height
     */
    public int getHeight() {
        return height;
    }

    /** Returns the native GLFW window handle.
     * @return GLFW window handle
     */
    public long getWindow() {
        return window;
    }

    /** Returns the mutable perspective projection matrix.
     * @return projection matrix
     */
    public Matrix4f getProjectionMatrix() {
        return projectionMatrix;
    }

    /** Recalculates the projection matrix using the current framebuffer dimensions.
     * @return the updated projection matrix
     */
    public Matrix4f updateProjectionMatrix(){
        float aspectRatio = (float) width / height;
        return projectionMatrix.setPerspective(FOV, aspectRatio, Z_NEAR, Z_FAR);
    }

    /** Calculates a perspective projection matrix for the supplied dimensions.
     * @param matrix matrix to update
     * @param width viewport width in pixels
     * @param height viewport height in pixels
     * @return the updated matrix
     */
    public Matrix4f updateProjectionMatrix(Matrix4f matrix, int width, int height){
        float aspectRatio = (float) width / height;
        return matrix.setPerspective(FOV, aspectRatio, Z_NEAR, Z_FAR);
    }
}
