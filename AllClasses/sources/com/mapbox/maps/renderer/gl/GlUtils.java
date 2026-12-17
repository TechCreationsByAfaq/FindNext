package com.mapbox.maps.renderer.gl;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class GlUtils {
    public static final GlUtils INSTANCE = null;

    static {
        INSTANCE = new GlUtils();
    }

    private GlUtils() {
    }

    public static final /* synthetic */ void access$throwIfError(GlUtils r02, String r12) {
        r02.throwIfError(r12);
    }

    public static /* synthetic */ void checkError$default(GlUtils r02, String r12, int r22, Object r32) {
    }

    private final void throwIfError(String r42) {
        int r02 = GLES20.glGetError();
        if (r02 == 0) goto L14;
        StringBuilder r22 = new StringBuilder();
        r22.append(r42);
        r22.append(" - error in GL : ");
        switch(r02) {
            case 1280: goto L11;
            case 1281: goto L10;
            case 1282: goto L9;
            case 1283: goto L6;
            case 1284: goto L6;
            case 1285: goto L8;
            case 1286: goto L7;
            default: goto L6;
        };
    L6:
        Object r43 = Integer.valueOf(r02);
    L12:
        r22.append(r43);
        throw new RuntimeException(r22.toString());
    L7:
        r43 = "GL_INVALID_FRAMEBUFFER_OPERATION";
        goto L12
    L8:
        r43 = "GL_OUT_OF_MEMORY";
        goto L12
    L9:
        r43 = "GL_INVALID_OPERATION";
        goto L12
    L10:
        r43 = "GL_INVALID_VALUE";
        goto L12
    L11:
        r43 = "GL_INVALID_ENUM";
        goto L12
    }

    public final void checkCompileStatus(int r12) {
    }

    public final void checkError(String r12) {
    }

    public final float[] getIdentityMatrix() {
        float[] r02 = new float[16];
        Matrix.setIdentityM(r02, 0);
        return r02;
    }

    public final int loadShader(int r22, String r32) {
        l.g(r32, "shaderCode");
        int r23 = GLES20.glCreateShader(r22);
        GLES20.glShaderSource(r23, r32);
        GLES20.glCompileShader(r23);
        return r23;
    }

    public final void put(FloatBuffer r42, float... r52) {
        l.g(r42, "<this>");
        l.g(r52, "values");
        r42.rewind();
        int r02 = r52.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        r42.put(r52[r12]);
        r12 = r12 + 1;
        goto L3
    L5:
        r42.rewind();
    }

    public final FloatBuffer toFloatBuffer(float[] r32) {
        l.g(r32, "<this>");
        FloatBuffer r02 = ByteBuffer.allocateDirect(r32.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        r02.put(r32);
        r02.rewind();
        return r02;
    }

    public final void put(float[] r6, float... r7) {
        l.g(r6, "<this>");
        l.g(r7, "values");
        int r02 = r7.length;
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r12 >= r02) goto L5;
        r6[r22] = r7[r12];
        r12 = r12 + 1;
        r22 = r22 + 1;
        goto L3
    }
}
