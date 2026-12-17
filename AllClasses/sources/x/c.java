package X;

import B3.C0093s;
import p5.AbstractC1539e;

/* loaded from: classes.dex */
public class c extends AbstractC1539e implements V.d {

    /* renamed from: c, reason: collision with root package name */
    public static final c f7222c = null;

    /* renamed from: a, reason: collision with root package name */
    public final n f7223a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7224b;

    static {
        f7222c = new c(n.f7246e, 0);
    }

    public c(n r12, int r22) {
        this.f7223a = r12;
        this.f7224b = r22;
    }

    public e b() {
        return new e(this);
    }

    public final c c(Object r42, Y.a r52) {
        if (r42 == null) goto L5;
        int r12 = r42.hashCode();
    L6:
        C0093s r43 = this.f7223a.u(r42, r12, 0, r52);
        if (r43 != null) goto L10;
        return this;
    L10:
        return new c((n) r43.f658c, this.f7224b + r43.f657b);
    L5:
        r12 = 0;
        goto L6
    }

    @Override // java.util.Map
    public boolean containsKey(Object r42) {
        if (r42 == null) goto L5;
        int r12 = r42.hashCode();
    L7:
        return this.f7223a.d(r42, r12, 0);
    L5:
        r12 = 0;
        goto L7
    }

    @Override // java.util.Map
    public Object get(Object r42) {
        if (r42 == null) goto L5;
        int r12 = r42.hashCode();
    L7:
        return this.f7223a.g(r42, r12, 0);
    L5:
        r12 = 0;
        goto L7
    }

    @Override // V.d
    public /* bridge */ /* synthetic */ V.c i() {
        return b();
    }
}
