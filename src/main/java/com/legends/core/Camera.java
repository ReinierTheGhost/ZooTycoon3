package com.legends.core;

import org.joml.Vector3f;

/** Stores a camera's position and rotation and supports movement in world space. */
public class Camera {

    private Vector3f position, rotation;


    /** Creates a camera at the origin with no rotation. */
    public Camera(){
        position = new Vector3f(0,0,0);
        rotation = new Vector3f(0,0,0);
    }

    /** Creates a camera with the supplied position and rotation vectors.
     * @param position initial camera position
     * @param rotation initial camera rotation in degrees
     */
    public Camera(Vector3f position, Vector3f rotation) {
        this.position = position;
        this.rotation = rotation;
    }

    /** Moves along the camera-relative horizontal axes and the world vertical axis.
     * @param x movement along the camera-relative horizontal axis
     * @param y vertical movement
     * @param z movement along the camera's forward/backward axis
     */
    public void movePosition(float x, float y, float z){
        if (z != 0){
            position.x += (float) Math.sin(Math.toRadians(rotation.y)) * -1.0f * z;
            position.z += (float) Math.cos(Math.toRadians(rotation.y)) * z;
        }
        if (x != 0){
            position.x += (float) Math.sin(Math.toRadians(rotation.y - 90)) * -1.0f * x;
            position.z += (float) Math.cos(Math.toRadians(rotation.y - 90)) * x;
        }
        position.y += y;
    }

    /** Replaces the camera position.
     * @param x world-space X coordinate
     * @param y world-space Y coordinate
     * @param z world-space Z coordinate
     */
    public void setPosition(float x, float y, float z) {
        position.x = x;
        position.y = y;
        position.z = z;
    }

    /** Replaces the camera rotation, in degrees on each axis.
     * @param x rotation about the X axis
     * @param y rotation about the Y axis
     * @param z rotation about the Z axis
     */
    public void setRotation(float x, float y, float z) {
        rotation.x = x;
        rotation.y = y;
        rotation.z = z;
    }

    /** Adds rotation offsets in degrees to the current rotation.
     * @param x rotation change about the X axis
     * @param y rotation change about the Y axis
     * @param z rotation change about the Z axis
     */
    public void moveRotation(float x, float y, float z) {
        rotation.x += x;
        rotation.y += y;
        rotation.z += z;
    }

    /** Returns the mutable camera position vector.
     * @return the current position
     */
    public Vector3f getPosition() {
        return position;
    }

    /** Returns the mutable camera rotation vector, in degrees.
     * @return the current rotation
     */
    public Vector3f getRotation() {
        return rotation;
    }
}
