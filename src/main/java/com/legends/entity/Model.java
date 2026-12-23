package com.legends.entity;

/** Stores a GPU mesh handle, its index count, and the material used to render it. */
public class Model {
    private int id;
    private int vertexCount;
    private Material material = new Material();

    /** Creates a model with a default material.
     * @param id OpenGL vertex-array object identifier
     * @param vertexCount number of indices to render
     */
    public Model(int id, int vertexCount) {
        this.id = id;
        this.vertexCount = vertexCount;
    }

    /** Creates a model with a material using the specified texture.
     * @param id OpenGL vertex-array object identifier
     * @param vertexCount number of indices to render
     * @param texture texture for the model material
     */
    public Model(int id, int vertexCount, Texture texture) {
        this.id = id;
        this.vertexCount = vertexCount;
        this.material = new Material(texture);
    }

    /** Creates a model based on another model and assigns a texture to its material.
     * @param model model whose mesh data is reused
     * @param texture texture assigned to the new model's material
     */
    public Model(Model model, Texture texture) {
        this.id = model.getId();
        this.vertexCount = model.getVertexCount();
        this.material = getMaterial();
        this.material.setTexture(texture);
    }

    /** Returns the OpenGL vertex-array object identifier.
     * @return VAO identifier
     */
    public int getId() {
        return id;
    }

    /** Returns the number of indices used to draw this model.
     * @return index count
     */
    public int getVertexCount() {
        return vertexCount;
    }

    /** Returns the material used to render this model.
     * @return model material
     */
    public Material getMaterial() {
        return material;
    }

    /** Replaces this model's material.
     * @param material new model material
     */
    public void setMaterial(Material material) {
        this.material = material;
    }

    /** Returns the texture assigned to the model's material.
     * @return model texture, or {@code null} if none is assigned
     */
    public Texture getTexture() {
        return material.getTexture();
    }

    /** Assigns a texture to the model's material.
     * @param texture texture to assign
     */
    public void setTexture(Texture texture) {
        this.material.setTexture(texture);
    }

    /** Assigns a texture and reflectance to the model's material.
     * @param texture texture to assign
     * @param reflectance specular reflectance value
     */
    public void setTexture(Texture texture, float reflectance) {
        this.material.setTexture(texture);
        this.material.setReflectance(reflectance);
    }
}
