package com.legends.core.lichting;

import org.joml.Vector3f;

/** Describes light with a fixed direction, color, and intensity. */
public class DirectionalLight {

    private Vector3f color, directiom;
    private float intensity;

    /** Creates a directional light with the specified appearance and direction.
     * @param color light color
     * @param direction direction in which the light travels
     * @param intensity brightness multiplier
     */
    public DirectionalLight(Vector3f color, Vector3f direction, float intensity) {
        this.color = color;
        this.directiom = direction;
        this.intensity = intensity;
    }

    /** Returns the mutable light color.
     * @return the light color
     */
    public Vector3f getColor() {
        return color;
    }

    /** Replaces the light color.
     * @param color new light color
     */
    public void setColor(Vector3f color) {
        this.color = color;
    }

    /** Returns the mutable light direction.
     * @return the direction in which the light travels
     */
    public Vector3f getDirectiom() {
        return directiom;
    }

    /** Replaces the light direction.
     * @param directiom new direction in which the light travels
     */
    public void setDirectiom(Vector3f directiom) {
        this.directiom = directiom;
    }

    /** Returns the light intensity.
     * @return the brightness multiplier
     */
    public float getIntensity() {
        return intensity;
    }

    /** Sets the light intensity.
     * @param intensity new brightness multiplier
     */
    public void setIntensity(float intensity) {
        this.intensity = intensity;
    }
}
