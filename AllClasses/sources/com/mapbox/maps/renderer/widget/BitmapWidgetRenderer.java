package com.mapbox.maps.renderer.widget;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import com.mapbox.maps.renderer.gl.GlUtils;
import com.mapbox.maps.renderer.widget.WidgetPosition;
import java.nio.FloatBuffer;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class BitmapWidgetRenderer implements WidgetRenderer {

    @Deprecated
    public static final int BYTES_PER_FLOAT = 4;

    @Deprecated
    public static final int COORDS_PER_VERTEX = 2;
    private static final Companion Companion = null;

    @Deprecated
    private static final String FRAGMENT_SHADER_CODE = null;

    @Deprecated
    public static final int VERTEX_COUNT = 4;

    @Deprecated
    private static final String VERTEX_SHADER_CODE = null;

    @Deprecated
    public static final int VERTEX_STRIDE = 8;
    private int attributeTexturePosition;
    private int attributeVertexPosition;
    private Bitmap bitmap;
    private int fragmentShader;
    private float halfBitmapHeight;
    private float halfBitmapWidth;
    private final ReentrantLock lock;
    private final float[] mvpMatrix;
    private final FloatBuffer mvpMatrixBuffer;
    private boolean needRender;
    private volatile WidgetPosition position;
    private int program;
    private volatile float rotationDegrees;
    private final float[] rotationMatrix;
    private float[] screenMatrix;
    private int surfaceHeight;
    private int surfaceWidth;
    private final FloatBuffer texturePositionBuffer;
    private final int[] textures;
    private final float[] translateMatrix;
    private float[] translateRotate;
    private int uniformMvpMatrix;
    private int uniformTexture;
    private boolean updateBitmap;
    private boolean updateMatrix;
    private final FloatBuffer vertexPositionBuffer;
    private int vertexShader;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final String getFRAGMENT_SHADER_CODE() {
            return BitmapWidgetRenderer.access$getFRAGMENT_SHADER_CODE$cp();
        }

        public final String getVERTEX_SHADER_CODE() {
            return BitmapWidgetRenderer.access$getVERTEX_SHADER_CODE$cp();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
            int[] r02 = new int[WidgetPosition.Vertical.values().length];
            r02[WidgetPosition.Vertical.TOP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L20:
            r02[WidgetPosition.Vertical.CENTER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L26:
            r02[WidgetPosition.Vertical.BOTTOM.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L8:
            $EnumSwitchMapping$0 = r02;
            int[] r03 = new int[WidgetPosition.Horizontal.values().length];
            r03[WidgetPosition.Horizontal.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L22:
            r03[WidgetPosition.Horizontal.CENTER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L28:
            r03[WidgetPosition.Horizontal.RIGHT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L12:
            $EnumSwitchMapping$1 = r03;
        }
    }

    static {
        Companion = new Companion(null);
        VERTEX_SHADER_CODE = "precision highp float;\nuniform mat4 uMvpMatrix;\nattribute vec2 aPosition;\nattribute vec2 aCoordinate;\nvarying vec2 vCoordinate;\nvoid main() {\n  vCoordinate = aCoordinate;\n  gl_Position = uMvpMatrix * vec4(aPosition, 0.0, 1.0);\n}";
        FRAGMENT_SHADER_CODE = "precision mediump float;\nuniform sampler2D uTexture;\nvarying vec2 vCoordinate;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vCoordinate);\n}";
    }

    public BitmapWidgetRenderer(Bitmap r32, WidgetPosition r42) {
        l.g(r42, "position");
        this.bitmap = r32;
        this.position = r42;
        this.lock = new ReentrantLock();
        Bitmap r33 = this.bitmap;
        if (r33 == null) goto L5;
        int r34 = r33.getWidth();
    L6:
        this.halfBitmapWidth = r34 / 2.0f;
        Bitmap r35 = this.bitmap;
        if (r35 == null) goto L9;
        int r36 = r35.getHeight();
    L10:
        this.halfBitmapHeight = r36 / 2.0f;
        this.textures = new int[]{0};
        this.screenMatrix = new float[16];
        this.translateRotate = new float[16];
        GlUtils r37 = GlUtils.INSTANCE;
        this.rotationMatrix = r37.getIdentityMatrix();
        this.translateMatrix = r37.getIdentityMatrix();
        float[] r43 = r37.getIdentityMatrix();
        this.mvpMatrix = r43;
        this.mvpMatrixBuffer = r37.toFloatBuffer(r43);
        this.updateBitmap = true;
        this.updateMatrix = true;
        this.vertexPositionBuffer = r37.toFloatBuffer(new float[8]);
        this.texturePositionBuffer = r37.toFloatBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f});
        this.needRender = true;
        return;
    L9:
        r36 = 0;
        goto L10
    L5:
        r34 = 0;
        goto L6
    }

    public static final /* synthetic */ String access$getFRAGMENT_SHADER_CODE$cp() {
        return FRAGMENT_SHADER_CODE;
    }

    public static final /* synthetic */ String access$getVERTEX_SHADER_CODE$cp() {
        return VERTEX_SHADER_CODE;
    }

    private final float leftX() {
        float r02 = this.position.getOffsetX();
        int r12 = WhenMappings.$EnumSwitchMapping$1[this.position.getHorizontalAlignment().ordinal()];
        if (r12 != 1) goto L5;
        float r13 = this.halfBitmapWidth;
    L14:
        return r02 + r13;
    L5:
        if (r12 != 2) goto L7;
        r13 = this.surfaceWidth / 2;
        goto L14
    L7:
        if (r12 != 3) goto L10;
        r13 = this.surfaceWidth - this.halfBitmapWidth;
        goto L14
    L10:
        throw new I0.f();
    }

    private final void textureFromBitmapIfChanged() {
        if (this.updateBitmap == true) goto L5;
        return;
    L5:
        if (this.bitmap == null) goto L12;
        int[] r02 = this.textures;
        if (r02[0] != 0) goto L9;
        GLES20.glGenTextures(1, r02, 0);
    L9:
        GLES20.glBindTexture(3553, this.textures[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, this.bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        this.updateBitmap = false;
        return;
    }

    private final float topY() {
        float r02 = this.position.getOffsetY();
        int r12 = WhenMappings.$EnumSwitchMapping$0[this.position.getVerticalAlignment().ordinal()];
        if (r12 != 1) goto L5;
        float r13 = this.halfBitmapHeight;
    L14:
        return r02 + r13;
    L5:
        if (r12 != 2) goto L7;
        r13 = this.surfaceHeight / 2;
        goto L14
    L7:
        if (r12 != 3) goto L10;
        r13 = this.surfaceHeight - this.halfBitmapHeight;
        goto L14
    L10:
        throw new I0.f();
    }

    private final void updateTranslateMatrix() {
        Matrix.setIdentityM(this.translateMatrix, 0);
        Matrix.translateM(this.translateMatrix, 0, leftX(), topY(), 0.0f);
        this.updateMatrix = true;
        setNeedRender(true);
    }

    private final void updateVertexBuffer() {
        GlUtils r02 = GlUtils.INSTANCE;
        FloatBuffer r12 = this.vertexPositionBuffer;
        float r22 = this.halfBitmapWidth;
        float r42 = this.halfBitmapHeight;
        r02.put(r12, new float[]{-r22, -r42, -r22, r42, r22, -r42, r22, r42});
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public boolean getNeedRender() {
        return this.needRender;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public WidgetPosition getPosition() {
        return this.position;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public float getRotation() {
        return this.rotationDegrees;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void onSurfaceChanged(int r8, int r9) {
        ReentrantLock r22 = this.lock;
        r22.lock();
        this.surfaceWidth = r8;     // Catch: Throwable -> L6
        this.surfaceHeight = r9;     // Catch: Throwable -> L6
        GlUtils.INSTANCE.put(this.screenMatrix, new float[]{2.0f / r8, 0.0f, 0.0f, 0.0f, 0.0f, (-2.0f) / r9, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f});     // Catch: Throwable -> L6
        updateVertexBuffer();     // Catch: Throwable -> L6
        updateTranslateMatrix();     // Catch: Throwable -> L6
        r22.unlock();
        return;
    L6:
        th = move-exception;
        r22.unlock();
        throw th;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void prepare() {
        ReentrantLock r02 = this.lock;
        r02.lock();
        GLES20.glGetIntegerv(34921, new int[1], 0);     // Catch: Throwable -> L6
        GlUtils r22 = GlUtils.INSTANCE;     // Catch: Throwable -> L6
        int r32 = r22.loadShader(35633, VERTEX_SHADER_CODE);     // Catch: Throwable -> L6
        r22.checkCompileStatus(r32);     // Catch: Throwable -> L6
        this.vertexShader = r32;     // Catch: Throwable -> L6
        int r33 = r22.loadShader(35632, FRAGMENT_SHADER_CODE);     // Catch: Throwable -> L6
        r22.checkCompileStatus(r33);     // Catch: Throwable -> L6
        this.fragmentShader = r33;     // Catch: Throwable -> L6
        int r23 = GLES20.glCreateProgram();     // Catch: Throwable -> L6
        GLES20.glAttachShader(r23, this.vertexShader);     // Catch: Throwable -> L6
        GLES20.glAttachShader(r23, this.fragmentShader);     // Catch: Throwable -> L6
        GLES20.glLinkProgram(r23);     // Catch: Throwable -> L6
        this.program = r23;     // Catch: Throwable -> L6
        this.uniformMvpMatrix = GLES20.glGetUniformLocation(r23, "uMvpMatrix");     // Catch: Throwable -> L6
        this.attributeVertexPosition = GLES20.glGetAttribLocation(this.program, "aPosition");     // Catch: Throwable -> L6
        this.attributeTexturePosition = GLES20.glGetAttribLocation(this.program, "aCoordinate");     // Catch: Throwable -> L6
        this.uniformTexture = GLES20.glGetUniformLocation(this.program, "uTexture");     // Catch: Throwable -> L6
        setNeedRender(true);     // Catch: Throwable -> L6
        this.updateBitmap = true;     // Catch: Throwable -> L6
        r02.unlock();
        return;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void release() {
        ReentrantLock r02 = this.lock;
        r02.lock();
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    L4:
        if (this.program == 0) goto L8;
        GLES20.glDisableVertexAttribArray(this.attributeVertexPosition);     // Catch: Throwable -> L6
        GLES20.glDetachShader(this.program, this.vertexShader);     // Catch: Throwable -> L6
        GLES20.glDetachShader(this.program, this.fragmentShader);     // Catch: Throwable -> L6
        GLES20.glDeleteShader(this.vertexShader);     // Catch: Throwable -> L6
        GLES20.glDeleteShader(this.fragmentShader);     // Catch: Throwable -> L6
        int[] r12 = this.textures;     // Catch: Throwable -> L6
        GLES20.glDeleteTextures(r12.length, r12, 0);     // Catch: Throwable -> L6
        GLES20.glDeleteProgram(this.program);     // Catch: Throwable -> L6
        this.program = 0;     // Catch: Throwable -> L6
    L8:
        setNeedRender(false);     // Catch: Throwable -> L6
        r02.unlock();
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void render() {
        ReentrantLock r02 = this.lock;
        r02.lock();
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    L4:
        if (this.program != 0) goto L8;
        prepare();     // Catch: Throwable -> L6
    L8:
        GLES20.glUseProgram(this.program);     // Catch: Throwable -> L6
        GlUtils r12 = GlUtils.INSTANCE;     // Catch: Throwable -> L6
        if (this.updateMatrix == false) goto L11;
        Matrix.setIdentityM(this.mvpMatrix, 0);     // Catch: Throwable -> L6
        Matrix.multiplyMM(this.translateRotate, 0, this.translateMatrix, 0, this.rotationMatrix, 0);     // Catch: Throwable -> L6
        Matrix.multiplyMM(this.mvpMatrix, 0, this.screenMatrix, 0, this.translateRotate, 0);     // Catch: Throwable -> L6
        this.mvpMatrixBuffer.rewind();     // Catch: Throwable -> L6
        this.mvpMatrixBuffer.put(this.mvpMatrix);     // Catch: Throwable -> L6
        this.mvpMatrixBuffer.rewind();     // Catch: Throwable -> L6
        this.updateMatrix = false;     // Catch: Throwable -> L6
    L11:
        GLES20.glUniformMatrix4fv(this.uniformMvpMatrix, 1, false, this.mvpMatrixBuffer);     // Catch: Throwable -> L6
        textureFromBitmapIfChanged();     // Catch: Throwable -> L6
        GLES20.glBindTexture(3553, this.textures[0]);     // Catch: Throwable -> L6
        GLES20.glUniform1i(this.uniformTexture, 0);     // Catch: Throwable -> L6
        GLES20.glEnableVertexAttribArray(this.attributeVertexPosition);     // Catch: Throwable -> L6
        GLES20.glVertexAttribPointer(this.attributeVertexPosition, 2, 5126, false, 8, this.vertexPositionBuffer);     // Catch: Throwable -> L6
        GLES20.glEnableVertexAttribArray(this.attributeTexturePosition);     // Catch: Throwable -> L6
        GLES20.glVertexAttribPointer(this.attributeTexturePosition, 2, 5126, false, 8, this.texturePositionBuffer);     // Catch: Throwable -> L6
        GLES20.glDrawArrays(5, 0, 4);     // Catch: Throwable -> L6
        GLES20.glDisableVertexAttribArray(this.attributeVertexPosition);     // Catch: Throwable -> L6
        GLES20.glDisableVertexAttribArray(this.attributeTexturePosition);     // Catch: Throwable -> L6
        GLES20.glBindBuffer(34962, 0);     // Catch: Throwable -> L6
        GLES20.glBindTexture(3553, 0);     // Catch: Throwable -> L6
        GLES20.glUseProgram(0);     // Catch: Throwable -> L6
        setNeedRender(false);     // Catch: Throwable -> L6
        r02.unlock();
    }

    public void setNeedRender(boolean r12) {
        this.needRender = r12;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void setPosition(WidgetPosition r22) {
        l.g(r22, "widgetPosition");
        ReentrantLock r02 = this.lock;
        r02.lock();
        this.position = r22;     // Catch: Throwable -> L6
        updateTranslateMatrix();     // Catch: Throwable -> L6
        r02.unlock();
        return;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void setRotation(float r10) {
        ReentrantLock r02 = this.lock;
        r02.lock();
        this.rotationDegrees = r10;     // Catch: Throwable -> L6
        Matrix.setIdentityM(this.rotationMatrix, 0);     // Catch: Throwable -> L6
        Matrix.setRotateM(this.rotationMatrix, 0, r10, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L6
        this.updateMatrix = true;     // Catch: Throwable -> L6
        setNeedRender(true);     // Catch: Throwable -> L6
        r02.unlock();
        return;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }

    public final void updateBitmap(Bitmap r42) {
        l.g(r42, "bitmap");
        ReentrantLock r02 = this.lock;
        r02.lock();
        this.bitmap = r42;     // Catch: Throwable -> L6
        this.halfBitmapWidth = r42.getWidth() / 2.0f;     // Catch: Throwable -> L6
        this.halfBitmapHeight = r42.getHeight() / 2.0f;     // Catch: Throwable -> L6
        updateTranslateMatrix();     // Catch: Throwable -> L6
        updateVertexBuffer();     // Catch: Throwable -> L6
        this.updateBitmap = true;     // Catch: Throwable -> L6
        this.updateMatrix = true;     // Catch: Throwable -> L6
        setNeedRender(true);     // Catch: Throwable -> L6
        r02.unlock();
        return;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }
}
