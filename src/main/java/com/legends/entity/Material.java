package com.legends.entity;

import com.legends.utils.Constants;
import org.joml.Vector4f;

/** Holds the colors, reflectance, and optional texture used when shading a model. */
public class Material {

    private Vector4f ambientColor, diffuseColor, specularColor;
    private float reflectance;
    private Texture texture;


    /** Creates a material with separate lighting colors and an optional texture.
     * @param ambientColor ambient color component
     * @param diffuseColor diffuse color component
     * @param specularColor specular color component
     * @param reflectance specular reflectance value
     * @param texture optional texture, or {@code null}
     */
    public Material(Vector4f ambientColor, Vector4f diffuseColor, Vector4f specularColor, float reflectance, Texture texture) {
        this.ambientColor = ambientColor;
        this.diffuseColor = diffuseColor;
        this.specularColor = specularColor;
        this.reflectance = reflectance;
        this.texture = texture;
    }

    /** Creates a white, untextured material with no reflectance. */
    public Material() {
        this.ambientColor = Constants.DEFAULT_COLOR;
        this.diffuseColor = Constants.DEFAULT_COLOR;
        this.specularColor = Constants.DEFAULT_COLOR;
        this.texture = null;
        this.reflectance = 0;
    }

    /** Creates a material using one color for all lighting components.
     * @param color shared ambient, diffuse, and specular color
     * @param reflectance specular reflectance value
     */
    public Material(Vector4f color, float reflectance) {
        this(color, color, color, reflectance, null);
    }

    /** Creates a default-colored material with the specified texture.
     * @param texture texture to use
     */
    public Material(Texture texture) {
        this(Constants.DEFAULT_COLOR, Constants.DEFAULT_COLOR, Constants.DEFAULT_COLOR, 0, texture);
    }

    /** Creates a material using one color for all components and an optional texture.
     * @param color shared ambient, diffuse, and specular color
     * @param reflectance specular reflectance value
     * @param texture texture to use, or {@code null}
     */
    public Material(Vector4f color, float reflectance, Texture texture) {
        this(color, color, color, reflectance, texture);
    }


    /** Returns the ambient color component.
     * @return ambient color
     */
    public Vector4f getAmbientColor() {
        return ambientColor;
    }

    /** Sets the ambient color component.
     * @param ambientColor new ambient color
     */
    public void setAmbientColor(Vector4f ambientColor) {
        this.ambientColor = ambientColor;
    }

    /** Returns the diffuse color component.
     * @return diffuse color
     */
    public Vector4f getDiffuseColor() {
        return diffuseColor;
    }

    /** Sets the diffuse color component.
     * @param diffuseColor new diffuse color
     */
    public void setDiffuseColor(Vector4f diffuseColor) {
        this.diffuseColor = diffuseColor;
    }

    /** Returns the specular color component.
     * @return specular color
     */
    public Vector4f getSpecularColor() {
        return specularColor;
    }

    /** Sets the specular color component.
     * @param specularColor new specular color
     */
    public void setSpecularColor(Vector4f specularColor) {
        this.specularColor = specularColor;
    }

    /** Returns the specular reflectance value.
     * @return material reflectance
     */
    public float getReflectance() {
        return reflectance;
    }

    /** Sets the specular reflectance value.
     * @param reflectance new reflectance value
     */
    public void setReflectance(float reflectance) {
        this.reflectance = reflectance;
    }

    /** Returns the optional material texture.
     * @return the texture, or {@code null} if none is assigned
     */
    public Texture getTexture() {
        return texture;
    }

    /** Assigns or removes the material texture.
     * @param texture texture to assign, or {@code null} to remove it
     */
    public void setTexture(Texture texture) {
        this.texture = texture;
    }

    /** Checks whether a texture is assigned.
     * @return {@code true} if this material has a texture
     */
    public boolean hasTexture() {
        return texture != null;
    }
}
