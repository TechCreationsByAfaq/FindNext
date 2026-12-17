package com.mapbox.bindgen;

/* loaded from: classes.dex */
public class Size {
    private final int height;
    private final int width;

    public Size(int r12, int r22) {
        this.width = r12;
        this.height = r22;
    }

    public boolean equals(Object r52) {
        if (r52 != null) goto L6;
        return false;
    L6:
        if (this != r52) goto L9;
        return true;
    L9:
        if ((r52 instanceof Size) == false) goto L16;
        Size r53 = (Size) r52;
        if (this.width == r53.width) goto L13;
        return false;
    L13:
        if (this.height == r53.height) goto L15;
        return false;
    L15:
        return true;
    L16:
        return false;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int r02 = this.height;
        int r12 = this.width;
        int r22 = r12 << 16;
        return r02 ^ ((r12 >>> 16) | r22);
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
