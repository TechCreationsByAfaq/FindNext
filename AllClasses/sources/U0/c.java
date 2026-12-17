package U0;

import B.O;
import R0.k;
import R0.o;
import R0.q;
import android.graphics.Typeface;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class c extends m implements B5.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f6969a;

    public c(d r12) {
        this.f6969a = r12;
        super(4);
    }

    @Override // B5.g
    public final Object a(Object r32, Comparable r42, Object r52, Object r6) {
        int r53 = ((R0.i) r52).f6242a;
        d r02 = this.f6969a;
        R0.e r12 = (R0.e) r02.f6974e;
        q r33 = r12.b((o) r32, (k) r42, r53, ((R0.j) r6).f6243a);
        if ((r33 instanceof q) == true) goto L5;
        O r43 = new O(r33, r02.f6979o);
        r02.f6979o = r43;
        Object r34 = r43.f320d;
        l.e(r34, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) r34;
    L5:
        Object r35 = r33.f6260a;
        l.e(r35, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) r35;
    }
}
