package a0;

import S.AbstractC0477j0;
import S.InterfaceC0473h0;
import S.T0;
import X.n;

/* loaded from: classes.dex */
public final class d extends X.c implements InterfaceC0473h0 {

    /* renamed from: d, reason: collision with root package name */
    public static final d f7650d = null;

    static {
        f7650d = new d(n.f7246e, 0);
    }

    @Override // X.c
    public final X.e b() {
        c r02 = new c(this);
        r02.f7649l = this;
        return r02;
    }

    @Override // X.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object r22) {
        if ((r22 instanceof AbstractC0477j0) == true) goto L7;
        return false;
    L7:
        return super.containsKey((AbstractC0477j0) r22);
    }

    @Override // p5.AbstractC1539e, java.util.Map
    public final /* bridge */ boolean containsValue(Object r22) {
        if ((r22 instanceof T0) == true) goto L7;
        return false;
    L7:
        return super.containsValue((T0) r22);
    }

    @Override // X.c, java.util.Map
    public final /* bridge */ Object get(Object r22) {
        if ((r22 instanceof AbstractC0477j0) == true) goto L7;
        return null;
    L7:
        return (T0) super.get((AbstractC0477j0) r22);
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object r22, Object r32) {
        if ((r22 instanceof AbstractC0477j0) == true) goto L6;
        return r32;
    L6:
        return (T0) super.getOrDefault((AbstractC0477j0) r22, (T0) r32);
    }

    @Override // X.c, V.d
    public final V.c i() {
        c r02 = new c(this);
        r02.f7649l = this;
        return r02;
    }
}
