package Z0;

import java.util.Arrays;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f7600a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f7601b;

    public c(float[] r32, float[] r42) {
        if (r32.length != r42.length) goto L9;
        if (r32.length == 0) goto L9;
        this.f7600a = r32;
        this.f7601b = r42;
        return;
    L9:
        throw new IllegalArgumentException("Array lengths must match and be nonzero");
    }

    @Override // Z0.a
    public final float a(float r32) {
        return Z3.a.k(r32, this.f7601b, this.f7600a);
    }

    @Override // Z0.a
    public final float b(float r32) {
        return Z3.a.k(r32, this.f7600a, this.f7601b);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if ((r52 instanceof c) == true) goto L11;
        return false;
    L11:
        c r53 = (c) r52;
        float[] r22 = r53.f7600a;
        if (Arrays.equals(this.f7600a, r22) == false) goto L17;
        if (Arrays.equals(this.f7601b, r53.f7601b) == false) goto L17;
        return true;
    L17:
        return false;
    }

    public final int hashCode() {
        int r02 = Arrays.hashCode(this.f7600a) * 31;
        return Arrays.hashCode(this.f7601b) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("FontScaleConverter{fromSpValues=");
        String r12 = Arrays.toString(this.f7600a);
        l.f(r12, "toString(this)");
        r02.append(r12);
        r02.append(", toDpValues=");
        String r13 = Arrays.toString(this.f7601b);
        l.f(r13, "toString(this)");
        r02.append(r13);
        r02.append('}');
        return r02.toString();
    }

    static {
    }
}
