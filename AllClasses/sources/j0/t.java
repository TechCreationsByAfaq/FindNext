package j0;

import D0.AbstractC0124f;
import D0.F;
import java.util.Arrays;
import java.util.Comparator;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class t implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final t f12665a = null;

    static {
        f12665a = new t();
    }

    @Override // java.util.Comparator
    public final int compare(Object r9, Object r10) {
        r r92 = (r) r9;
        r r102 = (r) r10;
        int r12 = 0;
        if (AbstractC1215d.t(r92) == false) goto L37;
        if (AbstractC1215d.t(r102) == false) goto L37;
        F r93 = AbstractC0124f.v(r92);
        F r103 = AbstractC0124f.v(r102);
        if (kotlin.jvm.internal.l.c(r93, r103) == true) goto L54;
        Object[] r32 = new F[16];
        int r42 = 0;
    L12:
        if (r93 == null) goto L19;
        int r6 = r42 + 1;
        if (r32.length >= r6) goto L16;
        r32 = Arrays.copyOf(r32, Math.max(r6, r32.length * 2));
        kotlin.jvm.internal.l.f(r32, "copyOf(this, newSize)");
    L16:
        if (r42 == 0) goto L18;
        AbstractC1544j.Y(r32, 0 + 1, r32, 0, r42);
    L18:
        r32[0] = r93;
        r42 = r42 + 1;
        r93 = r93.s();
        goto L12
    L19:
        Object[] r94 = new F[16];
        int r02 = 0;
    L20:
        if (r103 == null) goto L27;
        int r62 = r02 + 1;
        if (r94.length >= r62) goto L24;
        r94 = Arrays.copyOf(r94, Math.max(r62, r94.length * 2));
        kotlin.jvm.internal.l.f(r94, "copyOf(this, newSize)");
    L24:
        if (r02 == 0) goto L26;
        AbstractC1544j.Y(r94, 0 + 1, r94, 0, r02);
    L26:
        r94[0] = r103;
        r02 = r02 + 1;
        r103 = r103.s();
        goto L20
    L27:
        int r104 = Math.min(r42 - 1, r02 - 1);
        if (r104 < 0) goto L35;
    L30:
        if (kotlin.jvm.internal.l.c(r32[r12], r94[r12]) == false) goto L51;
        if (r12 == r104) goto L35;
        r12 = r12 + 1;
        goto L30
    L51:
        return kotlin.jvm.internal.l.h(((F) r32[r12]).t(), ((F) r94[r12]).t());
    L35:
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    L54:
        return 0;
    L37:
        if (AbstractC1215d.t(r92) == false) goto L40;
        return -1;
    L40:
        if (AbstractC1215d.t(r102) == true) goto L42;
        return 0;
    L42:
        return 1;
    }
}
