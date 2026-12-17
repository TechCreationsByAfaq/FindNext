package v3;

import T3.t0;
import java.util.Iterator;
import y3.AbstractC1976o;
import y3.C1971j;
import y3.C1972k;

/* renamed from: v3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1825a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16176d;

    public /* synthetic */ C1825a(C1971j r12, i r22, t0 r32, int r42) {
        this.f16176d = r42;
        super(r12, r22, r32);
    }

    @Override // v3.j, v3.k
    public final boolean d(C1972k r42) {
        switch(this.f16176d) {
            case 0: goto L22;
            case 1: goto L15;
            default: goto L4;
        };
    L4:
        t0 r02 = this.f16210b;
        if (AbstractC1976o.d(r02.G(), AbstractC1976o.f17091b) == true) goto L38;
        t0 r43 = r42.f17081e.h(this.f16211c);
        if (r43 != null) goto L10;
        return false;
    L10:
        if (r43.S() == false) goto L12;
        return false;
    L12:
        if (AbstractC1976o.d(r02.G(), r43) == true) goto L37;
        return true;
    L37:
        return false;
    L38:
        return false;
    L15:
        t0 r44 = r42.f17081e.h(this.f16211c);
        if (AbstractC1976o.f(r44) == true) goto L18;
    L20:
        return false;
    L18:
        if (AbstractC1976o.d(r44.G(), this.f16210b) == false) goto L20;
        return true;
    L22:
        t0 r45 = r42.f17081e.h(this.f16211c);
        if (AbstractC1976o.f(r45) == false) goto L40;
        Iterator r46 = r45.G().a().iterator();
    L27:
        if (r46.hasNext() == false) goto L41;
        t0 r03 = (t0) r46.next();
        if (AbstractC1976o.d(this.f16210b.G(), r03) == false) goto L27;
        return true;
    L41:
        return false;
    L40:
        return false;
    }
}
