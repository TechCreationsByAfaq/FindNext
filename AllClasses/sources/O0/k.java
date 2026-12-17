package o0;

import android.graphics.Outline;
import l0.C1281i;
import l0.L;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f14069a = null;

    static {
        f14069a = new k();
    }

    public final void a(Outline r22, L r32) {
        if ((r32 instanceof C1281i) == false) goto L7;
        N0.h.m(r22, ((C1281i) r32).f13051a);
        return;
    L7:
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
