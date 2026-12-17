package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0687c {

    /* renamed from: a, reason: collision with root package name */
    public final int f9386a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f9387b;

    public C0687c(Method r12, int r22) {
        this.f9386a = r22;
        this.f9387b = r12;
        r12.setAccessible(true);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0687c) == true) goto L8;
        return false;
    L8:
        C0687c r53 = (C0687c) r52;
        int r12 = r53.f9386a;
        if (this.f9386a != r12) goto L14;
        if (this.f9387b.getName().equals(r53.f9387b.getName()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f9386a * 31;
        return this.f9387b.getName().hashCode() + r02;
    }
}
