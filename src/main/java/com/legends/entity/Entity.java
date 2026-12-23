package com.legends.entity;

import org.joml.Vector3f;

/** Represents a positioned, rotated, and scaled instance of a model. */
public class Entity {

    private Model model;
    private Vector3f pos, rotation;
    private float scale;

    /** Creates an entity with the supplied model and transform.
     * @param model model to render
     * @param pos initial world-space position
     * @param rotation initial rotation in degrees
     * @param scale uniform scale factor
     */
    public Entity(Model model, Vector3f pos, Vector3f rotation, float scale) {
        this.pos = pos;
        this.model = model;
        this.rotation = rotation;
        this.scale = scale;
    }

    /** Adds offsets to the current position.
     * @param x change in world-space X
     * @param y change in world-space Y
     * @param z change in world-space Z
     */
    public void incPos(float x, float y, float z){
        this.pos.x += x;
        this.pos.y += y;
        this.pos.z += z;
    }

    /** Replaces the entity position.
     * @param x world-space X coordinate
     * @param y world-space Y coordinate
     * @param z world-space Z coordinate
     */
    public void setPos(float x, float y, float z){
        this.pos.x = x;
        this.pos.y = y;
        this.pos.z = z;
    }

    /** Adds rotation offsets in degrees to the current rotation.
     * @param x rotation change about the X axis
     * @param y rotation change about the Y axis
     * @param z rotation change about the Z axis
     */
    public void incRotation(float x, float y, float z){
        this.rotation.x += x;
        this.rotation.y += y;
        this.rotation.z += z;
    }

    /** Replaces the entity rotation, in degrees on each axis.
     * @param x rotation about the X axis
     * @param y rotation about the Y axis
     * @param z rotation about the Z axis
     */
    public void setRotation(float x, float y, float z){
        this.rotation.x = x;
        this.rotation.y = y;
        this.rotation.z = z;
    }

    /** Returns the model rendered for this entity.
     * @return the entity model
     */
    public Model getModel() {
        return model;
    }

    /** Returns the mutable world-space position.
     * @return the entity position
     */
    public Vector3f getPos() {
        return pos;
    }

    /** Returns the mutable rotation in degrees.
     * @return the entity rotation
     */
    public Vector3f getRotation() {
        return rotation;
    }

    /** Returns the uniform scale factor.
     * @return the entity scale
     */
    public float getScale() {
        return scale;
    }
}
