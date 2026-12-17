package D1;

import java.util.concurrent.CancellationException;
import o5.C1514n;

/* loaded from: classes.dex */
public final class M extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public static final M f1381a = null;

    static {
        f1381a = new M(2);
    }

    @Override // B5.e
    public final Object invoke(Object r22, Object r32) {
        c0 r23 = (c0) r22;
        Throwable r33 = (Throwable) r32;
        kotlin.jvm.internal.l.g(r23, "msg");
        if (r33 != null) goto L5;
        r33 = new CancellationException("DataStore scope was cancelled before updateData could complete");
    L5:
        r23.f1443b.X(r33);
        return C1514n.f14137a;
    }
}
