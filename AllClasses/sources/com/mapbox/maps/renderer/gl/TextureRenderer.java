package com.mapbox.maps.renderer.gl;

import android.opengl.GLES20;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class TextureRenderer {

    @Deprecated
    public static final int BYTES_PER_FLOAT = 4;

    @Deprecated
    public static final int COORDS_PER_TEX = 2;

    @Deprecated
    public static final int COORDS_PER_VERTEX = 3;
    private static final Companion Companion = null;

    @Deprecated
    private static final String FRAGMENT_SHADER_CODE = null;

    @Deprecated
    public static final int TEX_STRIDE = 8;

    @Deprecated
    public static final int VERTEX_COUNT = 4;

    @Deprecated
    private static final String VERTEX_SHADER_CODE = null;

    @Deprecated
    public static final int VERTEX_STRIDE = 12;
    private int attributePosition;
    private int attributeTextureCoord;
    private final float depth;
    private int program;
    private int uniformTexture;
    private int[] vbo;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final String getFRAGMENT_SHADER_CODE() {
            return TextureRenderer.access$getFRAGMENT_SHADER_CODE$cp();
        }

        public final String getVERTEX_SHADER_CODE() {
            return TextureRenderer.access$getVERTEX_SHADER_CODE$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        VERTEX_SHADER_CODE = "precision highp float;\nattribute vec4 aPosition;\nattribute vec2 aTexCoord;\nvarying vec2 vTexCoord;\nvoid main()\n{\n    gl_Position = aPosition;\n    vTexCoord = aTexCoord;\n}";
        FRAGMENT_SHADER_CODE = "precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D uTexture;\nvoid main()\n{\n    gl_FragColor = texture2D(uTexture, vTexCoord);\n}";
    }

    public TextureRenderer() {
        float r22 = 0.0f;
        this(r22, 1, null);
    }

    public static final /* synthetic */ String access$getFRAGMENT_SHADER_CODE$cp() {
        return FRAGMENT_SHADER_CODE;
    }

    public static final /* synthetic */ String access$getVERTEX_SHADER_CODE$cp() {
        return VERTEX_SHADER_CODE;
    }

    private final void prepare() {
        float r02 = this.depth;
        setupVbo(new float[]{-1.0f, -1.0f, r02, 1.0f, -1.0f, r02, -1.0f, 1.0f, r02, 1.0f, 1.0f, r02}, new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        GlUtils r03 = GlUtils.INSTANCE;
        int r12 = r03.loadShader(35633, VERTEX_SHADER_CODE);
        r03.checkCompileStatus(r12);
        int r22 = r03.loadShader(35632, FRAGMENT_SHADER_CODE);
        r03.checkCompileStatus(r22);
        int r04 = GLES20.glCreateProgram();
        GLES20.glAttachShader(r04, r12);
        GLES20.glAttachShader(r04, r22);
        GLES20.glLinkProgram(r04);
        this.program = r04;
        this.attributePosition = GLES20.glGetAttribLocation(r04, "aPosition");
        this.attributeTextureCoord = GLES20.glGetAttribLocation(this.program, "aTexCoord");
        this.uniformTexture = GLES20.glGetUniformLocation(this.program, "uTexture");
    }

    private final void setupVbo(float[] r6, float[] r7) {
        GLES20.glGenBuffers(2, this.vbo, 0);
        GLES20.glBindBuffer(34962, this.vbo[0]);
        int r02 = r6.length * 4;
        GlUtils r32 = GlUtils.INSTANCE;
        GLES20.glBufferData(34962, r02, r32.toFloatBuffer(r6), 35044);
        GLES20.glBindBuffer(34962, this.vbo[1]);
        GLES20.glBufferData(34962, r7.length * 4, r32.toFloatBuffer(r7), 35044);
        GLES20.glBindBuffer(34962, 0);
    }

    public final void release() {
        if (this.program == 0) goto L6;
        int[] r02 = this.vbo;
        GLES20.glDeleteBuffers(r02.length, r02, 0);
        GLES20.glDeleteProgram(this.program);
        this.program = 0;
        return;
    }

    public final void render(int r10) {
        if (this.program != 0) goto L5;
        prepare();
    L5:
        GLES20.glUseProgram(this.program);
        GLES20.glBindBuffer(34962, this.vbo[0]);
        GLES20.glVertexAttribPointer(this.attributePosition, 3, 5126, false, 12, 0);
        GLES20.glEnableVertexAttribArray(this.attributePosition);
        GLES20.glBindBuffer(34962, this.vbo[1]);
        GLES20.glVertexAttribPointer(this.attributeTextureCoord, 2, 5126, false, 8, 0);
        GLES20.glEnableVertexAttribArray(this.attributeTextureCoord);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r10);
        GLES20.glUniform1i(this.uniformTexture, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.attributePosition);
        GLES20.glDisableVertexAttribArray(this.attributeTextureCoord);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glUseProgram(0);
    }

    public TextureRenderer(float r12) {
        this.depth = r12;
        this.vbo = new int[2];
    }

    public /* synthetic */ TextureRenderer(float r12, int r22, f r32) {
        if ((r22 & 1) == 0) goto L5;
        r12 = 0.0f;
    L5:
        this(r12);
    }
}
