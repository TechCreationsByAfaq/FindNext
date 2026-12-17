package x3;

import java.util.HashMap;
import java.util.HashSet;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.C1760m;
import u.U;
import x.C1894n0;
import y.C1951a;
import y.InterfaceC1952b;
import y3.C1974m;

/* loaded from: classes.dex */
public final class l implements InterfaceC1952b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16921a;

    public l() {
        this.f16921a = new HashMap();
    }

    public boolean a(C1974m r42) {
        boolean r22 = true;
        if ((r42.f17066a.size() % 2) == 1) goto L6;
        r22 = false;
    L6:
        D5.b.B(r22, "Expected a collection path.", new Object[0]);
        String r02 = r42.f();
        C1974m r43 = (C1974m) r42.j();
        HashMap r12 = (HashMap) this.f16921a;
        HashSet r23 = (HashSet) r12.get(r02);
        if (r23 != null) goto L10;
        r23 = new HashSet();
        r12.put(r02, r23);
    L10:
        return r23.add(r43);
    }

    @Override // y.InterfaceC1952b
    public Object c(C1894n0 r8, Float r9, Float r10, y.d r11, y.g r12) {
        float r22 = r9.floatValue();
        float r92 = r10.floatValue();
        C1760m r32 = AbstractC1751d.b(0.0f, r92);
        float r102 = Math.abs(r22);
        Object r82 = y.l.b(r8, Math.signum(r92) * r102, r22, r32, (U) this.f16921a, r11, r12);
        if (r82 != EnumC1740a.f15587a) goto L6;
        return r82;
    L6:
        return (C1951a) r82;
    }

    public l(U r12) {
        this.f16921a = r12;
    }
}
