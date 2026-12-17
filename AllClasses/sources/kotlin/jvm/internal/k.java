package kotlin.jvm.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final Object[] f12974a = null;

    static {
        f12974a = new Object[0];
    }

    public static final Object[] a(Collection r52) {
        l.g(r52, "collection");
        int r02 = r52.size();
        Object[] r12 = f12974a;
        if (r02 == 0) goto L32;
        Iterator r53 = r52.iterator();
        if (r53.hasNext() == false) goto L33;
        Object[] r13 = new Object[r02];
        int r03 = 0;
    L9:
        int r22 = r03 + 1;
        r13[r03] = r53.next();
        if (r22 < r13.length) goto L24;
        if (r53.hasNext() == false) goto L34;
        int r04 = ((r22 * 3) + 1) >>> 1;
        if (r04 > r22) goto L21;
        r04 = 2147483645;
        if (r22 < 2147483645) goto L21;
        throw new OutOfMemoryError();
    L21:
        r13 = Arrays.copyOf(r13, r04);
    L22:
        r03 = r22;
        goto L9
    L34:
        return r13;
    L24:
        if (r53.hasNext() == true) goto L22;
        Object[] r14 = Arrays.copyOf(r13, r22);
        l.f(r14, "copyOf(...)");
        return r14;
    L33:
        return r12;
    L32:
        return r12;
    }

    public static final Object[] b(Collection r52, Object[] r6) {
        l.g(r52, "collection");
        r6.getClass();
        int r02 = r52.size();
        int r22 = 0;
        if (r02 == 0) goto L5;
        Iterator r53 = r52.iterator();
        if (r53.hasNext() == true) goto L13;
        if (r6.length <= 0) goto L44;
        r6[0] = null;
        return r6;
    L44:
        return r6;
    L13:
        if (r02 > r6.length) goto L15;
        Object[] r03 = r6;
    L16:
        int r32 = r22 + 1;
        r03[r22] = r53.next();
        if (r32 < r03.length) goto L31;
        if (r53.hasNext() == false) goto L46;
        int r23 = ((r32 * 3) + 1) >>> 1;
        if (r23 > r32) goto L28;
        r23 = 2147483645;
        if (r32 < 2147483645) goto L28;
        throw new OutOfMemoryError();
    L28:
        r03 = Arrays.copyOf(r03, r23);
    L29:
        r22 = r32;
        goto L16
    L46:
        return r03;
    L31:
        if (r53.hasNext() == true) goto L29;
        if (r03 != r6) goto L34;
        r6[r32] = null;
        return r6;
    L34:
        Object[] r62 = Arrays.copyOf(r03, r32);
        l.f(r62, "copyOf(...)");
        return r62;
    L15:
        Object r04 = Array.newInstance(r6.getClass().getComponentType(), r02);
        l.e(r04, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        r03 = (Object[]) r04;
        goto L16
    L5:
        if (r6.length <= 0) goto L42;
        r6[0] = null;
        return r6;
    L42:
        return r6;
    }
}
