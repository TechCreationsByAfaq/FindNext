package l0;

import k0.C1244d;

/* loaded from: classes.dex */
public final class I extends K {

    /* renamed from: a, reason: collision with root package name */
    public final C1244d f12994a;

    public I(C1244d r12) {
        this.f12994a = r12;
    }

    @Override // l0.K
    public final C1244d a() {
        return this.f12994a;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof I) == true) goto L8;
        return false;
    L8:
        C1244d r43 = ((I) r42).f12994a;
        if (kotlin.jvm.internal.l.c(this.f12994a, r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f12994a.hashCode();
    }
}
