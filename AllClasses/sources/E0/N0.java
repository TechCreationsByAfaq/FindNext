package E0;

import android.graphics.Matrix;

/* loaded from: classes.dex */
public final class N0 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.m f1878a;

    /* renamed from: b, reason: collision with root package name */
    public Matrix f1879b;

    /* renamed from: c, reason: collision with root package name */
    public Matrix f1880c;

    /* renamed from: d, reason: collision with root package name */
    public float[] f1881d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f1882e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1883f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1884h;

    /* JADX WARN: Multi-variable type inference failed */
    public N0(B5.e r12) {
        this.f1878a = (kotlin.jvm.internal.m) r12;
        this.f1883f = true;
        this.g = true;
        this.f1884h = true;
    }

    public final float[] a(Object r32) {
        float[] r02 = this.f1882e;
        if (r02 != null) goto L6;
        r02 = l0.G.a();
        this.f1882e = r02;
    L6:
        if (this.g == false) goto L9;
        this.f1884h = Y.r(b(r32), r02);
        this.g = false;
    L9:
        if (this.f1884h == true) goto L13;
        return null;
    L13:
        return r02;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.e, kotlin.jvm.internal.m] */
    public final float[] b(Object r42) {
        float[] r02 = this.f1881d;
        if (r02 != null) goto L6;
        r02 = l0.G.a();
        this.f1881d = r02;
    L6:
        if (this.f1883f == true) goto L8;
        return r02;
    L8:
        Matrix r12 = this.f1879b;
        if (r12 != null) goto L11;
        r12 = new Matrix();
        this.f1879b = r12;
    L11:
        this.f1878a.invoke(r42, r12);
        Matrix r43 = this.f1880c;
        if (r43 != null) goto L14;
    L15:
        l0.M.y(r12, r02);
        this.f1879b = r43;
        this.f1880c = r12;
    L16:
        this.f1883f = false;
        return r02;
    L14:
        if (r12.equals(r43) == true) goto L16;
        goto L15
    }

    public final void c() {
        this.f1883f = true;
        this.g = true;
    }
}
