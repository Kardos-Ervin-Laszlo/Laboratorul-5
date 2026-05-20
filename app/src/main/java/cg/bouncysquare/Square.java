package cg.bouncysquare;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLUtils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

public class Square {

    private final FloatBuffer vertexBuffer;
    private final ByteBuffer colorBuffer;
    private final ByteBuffer indexBuffer;
    public FloatBuffer textureBuffer;

    private final int[] textures = new int[1];

    private final float[] textureCoords = {
            0.0f, 2.0f,
            2.0f, 2.0f,
            0.0f, 0.0f,
            2.0f, 0.0f
    };

    private final float texIncrease = 0.01f;

    public Square() {
        float[] vertices = {
                -1.0f, -0.70f,
                 1.0f, -0.30f,
                -1.0f,  0.70f,
                 1.0f,  0.30f
        };

        byte maxColor = (byte) 255;

        byte[] colors = {
                maxColor, maxColor, maxColor, maxColor,
                maxColor, maxColor, maxColor, maxColor,
                maxColor, maxColor, maxColor, maxColor,
                maxColor, maxColor, maxColor, maxColor
        };

        byte[] indices = {
                0, 3, 1,
                0, 2, 3
        };

        ByteBuffer vbb = ByteBuffer.allocateDirect(vertices.length * 4);
        vbb.order(ByteOrder.nativeOrder());

        vertexBuffer = vbb.asFloatBuffer();
        vertexBuffer.put(vertices);
        vertexBuffer.position(0);

        colorBuffer = ByteBuffer.allocateDirect(colors.length);
        colorBuffer.put(colors);
        colorBuffer.position(0);

        indexBuffer = ByteBuffer.allocateDirect(indices.length);
        indexBuffer.put(indices);
        indexBuffer.position(0);

        ByteBuffer tbb = ByteBuffer.allocateDirect(textureCoords.length * 4);
        tbb.order(ByteOrder.nativeOrder());

        textureBuffer = tbb.asFloatBuffer();
        textureBuffer.put(textureCoords);
        textureBuffer.position(0);
    }

    public void createTexture(GL10 gl, Context contextRef, int resource) {
        Bitmap image = BitmapFactory.decodeResource(contextRef.getResources(), resource);

        gl.glGenTextures(1, textures, 0);
        gl.glBindTexture(GL10.GL_TEXTURE_2D, textures[0]);

        GLUtils.texImage2D(GL10.GL_TEXTURE_2D, 0, image, 0);

        gl.glTexParameterf(
                GL10.GL_TEXTURE_2D,
                GL10.GL_TEXTURE_MIN_FILTER,
                GL10.GL_LINEAR
        );

        gl.glTexParameterf(
                GL10.GL_TEXTURE_2D,
                GL10.GL_TEXTURE_MAG_FILTER,
                GL10.GL_LINEAR
        );

        gl.glTexParameterf(
                GL10.GL_TEXTURE_2D,
                GL10.GL_TEXTURE_WRAP_S,
                GL10.GL_REPEAT
        );

        gl.glTexParameterf(
                GL10.GL_TEXTURE_2D,
                GL10.GL_TEXTURE_WRAP_T,
                GL10.GL_REPEAT
        );

        image.recycle();
    }

    public void draw(GL10 gl) {
        animateTexture();

        gl.glFrontFace(GL11.GL_CW);

        gl.glVertexPointer(2, GL11.GL_FLOAT, 0, vertexBuffer);
        gl.glColorPointer(4, GL11.GL_UNSIGNED_BYTE, 0, colorBuffer);
        gl.glTexCoordPointer(2, GL10.GL_FLOAT, 0, textureBuffer);

        gl.glEnableClientState(GL10.GL_VERTEX_ARRAY);
        gl.glEnableClientState(GL10.GL_COLOR_ARRAY);
        gl.glEnableClientState(GL10.GL_TEXTURE_COORD_ARRAY);

        gl.glEnable(GL10.GL_TEXTURE_2D);
        gl.glEnable(GL10.GL_BLEND);
        gl.glBlendFunc(GL10.GL_ONE, GL10.GL_SRC_COLOR);

        gl.glBindTexture(GL10.GL_TEXTURE_2D, textures[0]);

        gl.glDrawElements(
                GL11.GL_TRIANGLES,
                6,
                GL11.GL_UNSIGNED_BYTE,
                indexBuffer
        );

        gl.glDisable(GL10.GL_BLEND);
        gl.glDisable(GL10.GL_TEXTURE_2D);

        gl.glDisableClientState(GL10.GL_TEXTURE_COORD_ARRAY);
        gl.glDisableClientState(GL10.GL_COLOR_ARRAY);
        gl.glDisableClientState(GL10.GL_VERTEX_ARRAY);

        gl.glFrontFace(GL11.GL_CCW);
    }

    private void animateTexture() {
        for (int i = 0; i < textureCoords.length; i++) {
            textureCoords[i] += texIncrease;
        }

        textureBuffer.clear();
        textureBuffer.put(textureCoords);
        textureBuffer.position(0);
    }
}
