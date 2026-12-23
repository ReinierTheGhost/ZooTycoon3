package com.legends.core.lichting;

import org.joml.Vector3f;

/** Describes a positional light with configurable distance attenuation. */
public class PointLight {
    Vector3f color, position;
    private float intensity, constant, linear, exponent;

    /** Creates a point light with explicit attenuation coefficients.
     * @param color light color
     * @param position world-space light position
     * @param intensity brightness multiplier
     * @param constant constant attenuation coefficient
     * @param linear linear attenuation coefficient
     * @param exponent quadratic attenuation coefficient
     */
    public PointLight(Vector3f color, Vector3f position, float intensity, float constant, float linear, float exponent) {
        this.color = color;
        this.position = position;
        this.intensity = intensity;
        this.constant = constant;
        this.linear = linear;
        this.exponent = exponent;
    }

    /** Creates a point light with constant attenuation and no linear or quadratic falloff.
     * @param color light color
     * @param position world-space light position
     * @param intensity brightness multiplier
     */
    public PointLight(Vector3f color, Vector3f position, float intensity) {
        this(color, position, intensity, 1, 0, 0);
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

    /** Returns the mutable world-space position.
     * @return the light position
     */
    public Vector3f getPosition() {
        return position;
    }

    /** Replaces the light position.
     * @param position new world-space position
     */
    public void setPosition(Vector3f position) {
        this.position = position;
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

    /** Returns the constant attenuation coefficient.
     * @return the constant coefficient
     */
    public float getConstant() {
        return constant;
    }

    /** Sets the constant attenuation coefficient.
     * @param constant new constant coefficient
     */
    public void setConstant(float constant) {
        this.constant = constant;
    }

    /** Returns the linear attenuation coefficient.
     * @return the linear coefficient
     */
    public float getLinear() {
        return linear;
    }

    /** Sets the linear attenuation coefficient.
     * @param linear new linear coefficient
     */
    public void setLinear(float linear) {
        this.linear = linear;
    }

    /** Returns the quadratic attenuation coefficient.
     * @return the quadratic coefficient
     */
    public float getExponent() {
        return exponent;
    }

    /** Sets the quadratic attenuation coefficient.
     * @param exponent new quadratic coefficient
     */
    public void setExponent(float exponent) {
        this.exponent = exponent;
    }
}
