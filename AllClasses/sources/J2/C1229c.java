package j2;

import java.util.Set;

/* renamed from: j2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1229c {

    /* renamed from: a, reason: collision with root package name */
    public final long f12694a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12695b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f12696c;

    public C1229c(long r12, long r32, Set r52) {
        this.f12694a = r12;
        this.f12695b = r32;
        this.f12696c = r52;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1229c) == false) goto L16;
        C1229c r82 = (C1229c) r8;
        long r32 = r82.f12694a;
        if (this.f12694a != r32) goto L15;
        if (this.f12695b != r82.f12695b) goto L15;
        if (this.f12696c.equals(r82.f12696c) == false) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        long r02 = this.f12694a;
        int r03 = (((int) (r02 ^ (r02 >>> 32))) ^ 1000003) * 1000003;
        long r32 = this.f12695b;
        return ((r03 ^ ((int) ((r32 >>> 32) ^ r32))) * 1000003) ^ this.f12696c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f12694a + ", maxAllowedDelay=" + this.f12695b + ", flags=" + this.f12696c + "}";
    }
}
