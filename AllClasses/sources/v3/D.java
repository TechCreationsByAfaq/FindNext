package v3;

import E0.M;
import java.util.Comparator;
import y3.C1972k;

/* loaded from: classes.dex */
public final /* synthetic */ class D implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16160a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f16161b;

    public /* synthetic */ D(M r12, int r22) {
        this.f16160a = r22;
        this.f16161b = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r32, Object r42) {
        switch(this.f16160a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        C1972k r33 = (C1972k) r32;
        C1972k r43 = (C1972k) r42;
        int r02 = this.f16161b.compare(r33, r43);
        if (r02 == 0) goto L7;
        return r02;
    L7:
        return r33.f17077a.a(r43.f17077a);
    L8:
        C1830f r34 = (C1830f) r32;
        C1830f r44 = (C1830f) r42;
        int r03 = Integer.compare(E.b(r34), E.b(r44));
        if (r03 == 0) goto L12;
        return r03;
    L12:
        return this.f16161b.compare(r34.f16191b, r44.f16191b);
    }
}
