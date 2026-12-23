package com.legends.entity;

/** Wraps an OpenGL texture identifier. */
public class Texture {
    private final int id;

    /** Creates a texture wrapper for an existing OpenGL texture.
     * @param id OpenGL texture identifier
     */
    public Texture(int id) {
        this.id = id;
    }

    /** Returns the OpenGL texture identifier.
     * @return texture identifier
     */
    public int getId() {
        return id;
    }
}
