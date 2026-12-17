package k2;

import e2.C1010a;
import e2.C1011b;

/* renamed from: k2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1256b {

    /* renamed from: a, reason: collision with root package name */
    public final long f12893a;

    /* renamed from: b, reason: collision with root package name */
    public final C1011b f12894b;

    /* renamed from: c, reason: collision with root package name */
    public final C1010a f12895c;

    public C1256b(long r12, C1011b r32, C1010a r42) {
        this.f12893a = r12;
        this.f12894b = r32;
        this.f12895c = r42;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1256b) == false) goto L16;
        C1256b r82 = (C1256b) r8;
        long r32 = r82.f12893a;
        if (this.f12893a != r32) goto L15;
        if (this.f12894b.equals(r82.f12894b) == false) goto L15;
        if (this.f12895c.equals(r82.f12895c) == false) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f12893a;
        return ((((((int) ((r12 >>> 32) ^ r12)) ^ 1000003) * 1000003) ^ this.f12894b.hashCode()) * 1000003) ^ this.f12895c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f12893a + ", transportContext=" + this.f12894b + ", event=" + this.f12895c + "}";
    }
}
