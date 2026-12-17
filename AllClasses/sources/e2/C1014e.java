package e2;

import b2.C0729b;
import java.util.Arrays;

/* renamed from: e2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1014e {

    /* renamed from: a, reason: collision with root package name */
    public final C0729b f11207a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f11208b;

    public C1014e(C0729b r12, byte[] r22) {
        if (r12 == null) goto L10;
        if (r22 == null) goto L8;
        this.f11207a = r12;
        this.f11208b = r22;
        return;
    L8:
        throw new NullPointerException("bytes is null");
    L10:
        throw new NullPointerException("encoding is null");
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C1014e) == true) goto L8;
        return false;
    L8:
        C1014e r43 = (C1014e) r42;
        C0729b r02 = r43.f11207a;
        if (this.f11207a.equals(r02) == true) goto L12;
        return false;
    L12:
        return Arrays.equals(this.f11208b, r43.f11208b);
    }

    public final int hashCode() {
        return ((this.f11207a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f11208b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f11207a + ", bytes=[...]}";
    }
}
