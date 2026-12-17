package E4;

import D4.n;
import D4.o;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.util.MathUtils;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class e extends d {

    /* renamed from: s, reason: collision with root package name */
    public final boolean f2215s;

    /* renamed from: t, reason: collision with root package name */
    public final o f2216t;

    public e(n r22, B5.c r32) {
        EdgeInsets r02 = l.f2227a;
        super(k.f2222b, r22);
        this.f2215s = true;
        if (r32 == null) goto L5;
        r32.invoke(this);
    L5:
        this.f2216t = o.f1652c;
    }

    @Override // E4.d
    public final o o() {
        return this.f2216t;
    }

    @Override // E4.d
    public final Object[] r(Object r8) {
        kotlin.jvm.internal.l.g(r8, "startValue");
        if (this.f2215s == false) goto L12;
        MathUtils r02 = MathUtils.INSTANCE;
        Object[] r12 = this.f2206d;
        int r22 = r12.length + 1;
        double[] r32 = new double[r22];
        int r42 = 0;
    L5:
        if (r42 >= r22) goto L16;
        if (r42 != 0) goto L8;
        double r52 = ((Double) r8).doubleValue();
    L9:
        r32[r42] = r52;
        r42 = r42 + 1;
        goto L5
    L8:
        r52 = ((Double[]) r12)[r42 - 1].doubleValue();
        goto L9
    L16:
        return AbstractC1544j.l0(r02.prepareOptimalBearingPath(r32));
    L12:
        return super.r(r8);
    }
}
