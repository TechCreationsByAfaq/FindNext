package K;

/* renamed from: K.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0274o {

    /* renamed from: a, reason: collision with root package name */
    public final C0273n f3283a;

    /* renamed from: b, reason: collision with root package name */
    public final C0273n f3284b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3285c;

    public C0274o(C0273n r12, C0273n r22, boolean r32) {
        this.f3283a = r12;
        this.f3284b = r22;
        this.f3285c = r32;
    }

    public static C0274o a(C0274o r12, C0273n r22, C0273n r32, boolean r42, int r52) {
        if ((r52 & 1) == 0) goto L6;
        r22 = r12.f3283a;
    L6:
        if ((r52 & 2) == 0) goto L8;
        r32 = r12.f3284b;
    L8:
        r12.getClass();
        return new C0274o(r22, r32, r42);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0274o) == true) goto L8;
        return false;
    L8:
        C0274o r53 = (C0274o) r52;
        C0273n r12 = r53.f3283a;
        if (kotlin.jvm.internal.l.c(this.f3283a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3284b, r53.f3284b) == true) goto L15;
        return false;
    L15:
        if (this.f3285c == r53.f3285c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f3283a.hashCode() * 31;
        int r12 = (this.f3284b.hashCode() + r02) * 31;
        if (this.f3285c == false) goto L5;
        int r03 = 1231;
    L7:
        return r12 + r03;
    L5:
        r03 = 1237;
        goto L7
    }

    public final String toString() {
        return "Selection(start=" + this.f3283a + ", end=" + this.f3284b + ", handlesCrossed=" + this.f3285c + ')';
    }
}
