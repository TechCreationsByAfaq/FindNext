package com.mapbox.maps.renderer;

import S0.r;
import kotlin.jvm.internal.f;

/* loaded from: classes.dex */
public final class RendererError {
    public static final Companion Companion = null;
    public static final RendererError NO_VALID_EGL_CONFIG_FOUND = null;
    public static final RendererError OUT_OF_MEMORY = null;
    private final int eglErrorCode;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        NO_VALID_EGL_CONFIG_FOUND = new RendererError(0);
        OUT_OF_MEMORY = new RendererError(12291);
    }

    public RendererError(int r12) {
        this.eglErrorCode = r12;
    }

    public boolean equals(Object r22) {
        if ((r22 instanceof RendererError) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.eglErrorCode != ((RendererError) r22).eglErrorCode) goto L7;
        return true;
    }

    public final int getEglErrorCode() {
        return this.eglErrorCode;
    }

    public int hashCode() {
        return this.eglErrorCode;
    }

    public String toString() {
        if (this.eglErrorCode != 0) goto L6;
        return "RendererError(NO_VALID_EGL_CONFIG_FOUND)";
    L6:
        return r.t(new StringBuilder("RendererError(EGL_ERROR_CODE="), this.eglErrorCode, ')');
    }
}
