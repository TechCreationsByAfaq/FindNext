package r;

import java.util.ConcurrentModificationException;
import s.AbstractC1670a;

/* renamed from: r.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1605n {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f15038a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Object[] f15039b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f15040c = null;

    static {
        f15038a = new Object();
        f15039b = new Object[0];
        f15040c = new Object();
    }

    public static final void a(C1597f r12, int r22) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        r12.f15025a = new int[r22];
        r12.f15026b = new Object[r22];
    }

    public static final int b(C1597f r42, Object r52, int r6) {
        kotlin.jvm.internal.l.g(r42, "<this>");
        int r02 = r42.f15027c;
        if (r02 != 0) goto L32;
        return -1;
    L32:
        int r12 = AbstractC1670a.a(r42.f15027c, r6, r42.f15025a);     // Catch: IndexOutOfBoundsException -> L30
        if (r12 >= 0) goto L10;
        return r12;
    L10:
        if (kotlin.jvm.internal.l.c(r52, r42.f15026b[r12]) == false) goto L12;
        return r12;
    L12:
        int r22 = r12 + 1;
    L13:
        if (r22 >= r02) goto L20;
        if (r42.f15025a[r22] != r6) goto L20;
        if (kotlin.jvm.internal.l.c(r52, r42.f15026b[r22]) == true) goto L18;
        r22 = r22 + 1;
        goto L13
    L18:
        return r22;
    L20:
        int r13 = r12 - 1;
    L21:
        if (r13 < 0) goto L29;
        if (r42.f15025a[r13] != r6) goto L29;
        if (kotlin.jvm.internal.l.c(r52, r42.f15026b[r13]) == true) goto L26;
        r13 = r13 - 1;
        goto L21
    L26:
        return r13;
    L29:
        return ~r22;
    L31:
        throw new ConcurrentModificationException();
    }
}
