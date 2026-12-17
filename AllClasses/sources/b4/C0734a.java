package b4;

import java.util.Arrays;

/* renamed from: b4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0734a {

    /* renamed from: a, reason: collision with root package name */
    public final int f9545a;

    public /* synthetic */ C0734a(int r12) {
        this.f9545a = r12;
    }

    public final boolean equals(Object r42) {
        if (r42 != this) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0734a) == true) goto L8;
        return false;
    L8:
        int r43 = ((C0734a) r42).f9545a;
        if (this.f9545a != r43) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9545a), Boolean.FALSE, Boolean.TRUE});
    }
}
