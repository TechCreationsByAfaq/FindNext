package o5;

import java.io.Serializable;

/* renamed from: o5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1512l implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f14133a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f14134b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f14135c;

    public C1512l(Object r12, Object r22, Object r32) {
        this.f14133a = r12;
        this.f14134b = r22;
        this.f14135c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1512l) == true) goto L8;
        return false;
    L8:
        C1512l r53 = (C1512l) r52;
        Object r12 = r53.f14133a;
        if (kotlin.jvm.internal.l.c(this.f14133a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f14134b, r53.f14134b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f14135c, r53.f14135c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        Object r12 = this.f14133a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = r13 * 31;
        Object r22 = this.f14134b;
        if (r22 != null) goto L9;
        int r23 = 0;
    L10:
        int r15 = (r14 + r23) * 31;
        Object r24 = this.f14135c;
        if (r24 == null) goto L15;
        r02 = r24.hashCode();
    L15:
        return r15 + r02;
    L9:
        r23 = r22.hashCode();
        goto L10
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        return "(" + this.f14133a + ", " + this.f14134b + ", " + this.f14135c + ')';
    }
}
