package com.legends.utils;

import org.lwjgl.system.MemoryUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Provides classpath resource loading and native buffer conversion helpers. */
public class Utils {

    /** Copies float values into a newly allocated native float buffer.
     * @param data values to copy
     * @return flipped native buffer containing the values; the caller must free it
     */
    public static FloatBuffer storeDataInFloatBuffer(float[] data){
        FloatBuffer buffer = MemoryUtil.memAllocFloat(data.length);
        buffer.put(data).flip();
        return buffer;
    }

    /** Copies integer values into a newly allocated native integer buffer.
     * @param data values to copy
     * @return flipped native buffer containing the values; the caller must free it
     */
    public static IntBuffer storeDataInIntBuffer(int[] data){
        IntBuffer buffer = MemoryUtil.memAllocInt(data.length);
        buffer.put(data).flip();
        return buffer;
    }

    /** Reads a classpath resource as a UTF-8 string.
     * @param filename classpath path of the resource
     * @return complete resource contents
     * @throws Exception if the resource cannot be read
     */
    public static String loadResource(String filename) throws Exception{
        String result;
        try(InputStream in = Utils.class.getResourceAsStream(filename);
            Scanner scanner = new Scanner(in, StandardCharsets.UTF_8.name())) {
            result = scanner.useDelimiter("\\A").next();
        }
        return result;
    }

    /** Reads a classpath resource into a newly allocated native byte buffer.
     * @param resourcePath classpath path of the resource
     * @return flipped native buffer containing the resource bytes; the caller must free it
     * @throws Exception if the resource is missing or cannot be read
     */
    public static ByteBuffer loadResourceToByteBuffer(String resourcePath) throws Exception {
        try (InputStream in = Utils.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("Resource not found: " + resourcePath);
            }
            byte[] bytes = in.readAllBytes();
            ByteBuffer buffer = MemoryUtil.memAlloc(bytes.length);
            buffer.put(bytes);
            buffer.flip();
            return buffer;
        }
    }

    /** Reads a classpath text resource into a list of lines.
     * @param filename classpath path of the text resource
     * @return resource lines, or the lines read before an I/O error
     */
    public static List<String> readAllLines(String filename) {
        List<String> list = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new InputStreamReader(Class.forName(Utils.class.getName()).getResourceAsStream(filename)))) {
            String line;
            while ((line = br.readLine()) != null){
                list.add(line);
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return list;
    }
}
