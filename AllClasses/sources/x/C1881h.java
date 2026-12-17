package x;

import L5.C0309n;
import s5.AbstractC1693g;

/* renamed from: x.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1881h {

    /* renamed from: a, reason: collision with root package name */
    public final D.e f16545a;

    /* renamed from: b, reason: collision with root package name */
    public final C0309n f16546b;

    public C1881h(D.e r12, C0309n r22) {
        this.f16545a = r12;
        this.f16546b = r22;
    }

    public final String toString() {
        C0309n r02 = this.f16546b;
        L5.A r12 = L5.C.f3531b;
        L5.C r13 = (L5.C) r02.f3620e.get(r12);
        if (r13 == null) goto L5;
        String r14 = r13.f3532a;
    L6:
        StringBuilder r22 = new StringBuilder("Request@");
        int r32 = hashCode();
        AbstractC1693g.p(16);
        String r33 = Integer.toString(r32, 16);
        kotlin.jvm.internal.l.f(r33, "toString(this, checkRadix(radix))");
        r22.append(r33);
        if (r14 == null) goto L10;
        String r15 = f5.f.s("[", r14, "](");
        if (r15 == null) goto L10;
    L11:
        r22.append(r15);
        r22.append("currentBounds()=");
        r22.append(this.f16545a.invoke());
        r22.append(", continuation=");
        r22.append(r02);
        r22.append(')');
        return r22.toString();
    L10:
        r15 = "(";
        goto L11
    L5:
        r14 = null;
        goto L6
    }
}
