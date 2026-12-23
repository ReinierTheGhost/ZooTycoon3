package com.legends.utils;

import com.legends.core.Camera;
import com.legends.entity.Entity;
import org.joml.Math;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** Builds model and view matrices from entity and camera transforms. */
public class Transformation {

    /** Creates a model transformation from an entity's position, rotation, and scale.
     * @param entity entity whose transform is applied
     * @return the resulting model matrix
     */
    public static Matrix4f createTransformationMatrix(Entity entity){
        Matrix4f matrix = new Matrix4f();
        matrix.identity().translate(entity.getPos())
                .rotateX((float) Math.toRadians(entity.getRotation().x))
                .rotateY((float) Math.toRadians(entity.getRotation().y))
                .rotateZ((float) Math.toRadians(entity.getRotation().z))
                .scale(entity.getScale());
        return matrix;
    }

    /** Creates a view matrix from the camera's rotation and position.
     * @param camera camera defining the view transform
     * @return the resulting view matrix
     */
    public static Matrix4f getViewMatrix(Camera camera){
        Vector3f pos = camera.getPosition();
        Vector3f rot = camera.getRotation();
        Matrix4f matrix = new Matrix4f();
        matrix.identity();
        matrix.rotate(Math.toRadians(rot.x), new Vector3f(1, 0, 0))
                .rotate(Math.toRadians(rot.y), new Vector3f(0, 1, 0))
                .rotate((float) Math.toRadians(rot.z), new Vector3f(0, 0, 1));
        matrix.translate(-pos.x, -pos.y, -pos.z);
        return matrix;
    }
}
