package com.legends.core;

import com.legends.core.lichting.DirectionalLight;
import com.legends.core.lichting.PointLight;
import com.legends.entity.Material;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

import java.util.HashMap;
import java.util.Map;

import static org.lwjgl.opengl.GL30.*;

/** Compiles and links an OpenGL shader program and manages its uniforms. */
public class ShaderManager {

    private final int programID;
    private int vertexShaderID, fragmentShaderID;

    private final Map<String, Integer> uniforms;

    /** Creates an empty OpenGL shader program.
     * @throws Exception if OpenGL cannot create the program
     */
    public ShaderManager() throws Exception {
        programID = glCreateProgram();
        if (programID == 0){
            throw new Exception("Could not Create shader!");
        }

        uniforms = new HashMap<>();
    }

    /** Looks up a shader uniform and stores its location by name.
     * @param uniformName shader uniform name
     * @throws Exception if the shader program has no uniform with that name
     */
    public void createUniform(String uniformName) throws Exception {
        int uniformLocation = glGetUniformLocation(programID, uniformName);
        if (uniformLocation < 0){
            throw new Exception("Could not find Uniform " + uniformName);
        }
        uniforms.put(uniformName, uniformLocation);

    }

    /** Registers the component uniforms of a directional-light structure.
     * @param uniformName base name of the shader light uniform
     * @throws Exception if any component uniform cannot be found
     */
    public void createDirectionalLightUniform(String uniformName) throws Exception {
        createUniform(uniformName + ".color");
        createUniform(uniformName + ".direction");
        createUniform(uniformName + ".intensity");
    }

    /** Registers the component uniforms of a material structure.
     * @param uniformName base name of the shader material uniform
     * @throws Exception if any component uniform cannot be found
     */
    public void createMaterialUniform(String uniformName) throws Exception {
        createUniform(uniformName + ".ambient");
        createUniform(uniformName + ".diffuse");
        createUniform(uniformName + ".specular");
        createUniform(uniformName + ".hasTexture");
        createUniform(uniformName + ".reflectance");
    }

    /** Registers the component uniforms of a point-light structure.
     * @param uniformName base name of the shader light uniform
     * @throws Exception if any component uniform cannot be found
     */
    public void createPointLightUniform(String uniformName) throws Exception {
        createUniform(uniformName + ".color");
        createUniform(uniformName + ".position");
        createUniform(uniformName + ".constant");
        createUniform(uniformName + ".intensity");
        createUniform(uniformName + ".liniar");
        createUniform(uniformName + ".exponent");
    }

    /** Uploads a 4x4 matrix to a previously registered uniform.
     * @param uniformName registered uniform name
     * @param value matrix value
     */
    public void setUniform(String uniformName, Matrix4f value){
        try(MemoryStack stack = MemoryStack.stackPush()) {
            glUniformMatrix4fv(uniforms.get(uniformName), false,
                    value.get(stack.mallocFloat(16)));
        }
    }


    /** Uploads a four-component vector to a previously registered uniform.
     * @param uniformName registered uniform name
     * @param value vector value
     */
    public void setUniform(String uniformName, Vector4f value){
        glUniform4f(uniforms.get(uniformName), value.x, value.y, value.z, value.w);
    }

    /** Uploads a three-component vector to a previously registered uniform.
     * @param uniformName registered uniform name
     * @param value vector value
     */
    public void setUniform(String uniformName, Vector3f value){
        glUniform3f(uniforms.get(uniformName), value.x, value.y, value.z);
    }

    /** Uploads a boolean value as a floating-point zero or one.
     * @param uniformName registered uniform name
     * @param value value to upload
     */
    public void setUniform(String uniformName, boolean value){
        float res = 0;
        if (value){
            res = 1;
        }
        glUniform1f(uniforms.get(uniformName), res);
    }

    /** Uploads an integer value to a previously registered uniform.
     * @param uniformName registered uniform name
     * @param value value to upload
     */
    public void setUniform(String uniformName, int value){
        glUniform1i(uniforms.get(uniformName), value);
    }

    /** Uploads a floating-point value to a previously registered uniform.
     * @param uniformName registered uniform name
     * @param value value to upload
     */
    public void setUniform(String uniformName, float value){
        glUniform1f(uniforms.get(uniformName), value);
    }

    /** Uploads all color, texture-presence, and reflectance fields of a material.
     * @param uniformName base name of the material uniform
     * @param material material values to upload
     */
    public void setUniform(String uniformName, Material material){
        setUniform(uniformName + ".ambient", material.getAmbientColor());
        setUniform(uniformName + ".diffuse", material.getDiffuseColor());
        setUniform(uniformName + ".specular", material.getSpecularColor());
        setUniform(uniformName + ".hasTexture", material.hasTexture() ? 1 : 0);
        setUniform(uniformName + ".reflectance", material.getReflectance());
    }

    /** Uploads the color, direction, and intensity of a directional light.
     * @param uniformName base name of the directional-light uniform
     * @param directionalLight light values to upload
     */
    public void setUniform(String uniformName, DirectionalLight directionalLight){
        setUniform(uniformName + ".color", directionalLight.getColor());
        setUniform(uniformName + ".direction", directionalLight.getDirectiom());
        setUniform(uniformName + ".intensity", directionalLight.getIntensity());
    }

    /** Uploads the position, color, intensity, and attenuation of a point light.
     * @param uniformName base name of the point-light uniform
     * @param pointLight light values to upload
     */
    public void setUniform(String uniformName, PointLight pointLight){
        setUniform(uniformName + ".color", pointLight.getColor());
        setUniform(uniformName + ".position", pointLight.getPosition());
        setUniform(uniformName + ".intensity", pointLight.getIntensity());
        setUniform(uniformName + ".constant", pointLight.getConstant());
        setUniform(uniformName + ".liniar", pointLight.getLinear());
        setUniform(uniformName + ".exponent",  pointLight.getExponent());
    }

    /** Compiles and attaches a vertex shader from source code.
     * @param shaderCode GLSL vertex shader source
     * @throws Exception if shader compilation fails
     */
    public void createVertexShader(String shaderCode) throws Exception{
        vertexShaderID = createShader(shaderCode, GL_VERTEX_SHADER);
    }

    /** Compiles and attaches a fragment shader from source code.
     * @param shaderCode GLSL fragment shader source
     * @throws Exception if shader compilation fails
     */
    public void createFragmentShader(String shaderCode) throws Exception{
        fragmentShaderID = createShader(shaderCode, GL_FRAGMENT_SHADER);
    }

    /** Compiles GLSL source, attaches the resulting shader to the program, and returns its ID.
     * @param shaderCode GLSL shader source
     * @param shaderType OpenGL shader type, such as vertex or fragment
     * @return compiled shader identifier
     * @throws Exception if shader creation or compilation fails
     */
    public int createShader(String shaderCode, int shaderType) throws Exception {
        int shaderID = glCreateShader(shaderType);
        if (shaderID == 0){
            throw new Exception("Error creating shader, Type : " + shaderType);
        }
        glShaderSource(shaderID, shaderCode);
        glCompileShader(shaderID);

        if (glGetShaderi(shaderID, GL_COMPILE_STATUS) == 0){
            throw new Exception("Error compiling shader code, Type : " + shaderType + " Info: "
                    + glGetShaderInfoLog(shaderID, 1024));
        }

        glAttachShader(programID, shaderID);

        return shaderID;
    }

    /** Links and validates the program, then detaches its compiled shaders.
     * @throws Exception if linking or validation fails
     */
    public void link() throws Exception {
        glLinkProgram(programID);

        if (glGetProgrami(programID, GL_LINK_STATUS) == 0){
            throw new Exception("Error linking shader code Info: "
                    + glGetProgramInfoLog(programID, 1024));
        }

        if (vertexShaderID != 0){
            glDetachShader(programID, vertexShaderID);
        }

        if (fragmentShaderID != 0){
            glDetachShader(programID, fragmentShaderID);
        }

        glValidateProgram(programID);
        if (glGetProgrami(programID, GL_VALIDATE_STATUS) == 0){
            throw new Exception("Unable to validate shader code: " + glGetProgramInfoLog(programID, 1024));
        }
    }

    /** Makes this shader program active for subsequent OpenGL operations. */
    public void bind(){
        glUseProgram(programID);
    }

    /** Clears the active shader program. */
    public void unbind(){
        glUseProgram(0);
    }

    /** Unbinds and deletes this shader program. */
    public void cleanup(){
        unbind();
        if (programID != 0){
            glDeleteProgram(programID);
        }
    }

}
