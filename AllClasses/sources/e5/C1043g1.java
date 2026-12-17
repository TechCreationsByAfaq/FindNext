package e5;

import c5.C0824l;
import c5.EnumC0823k;
import java.util.logging.Level;

/* renamed from: e5.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1043g1 implements c5.L {

    /* renamed from: a, reason: collision with root package name */
    public C0824l f11675a;

    /* renamed from: b, reason: collision with root package name */
    public C1052j1 f11676b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1055k1 f11677c;

    public C1043g1(C1055k1 r12) {
        this.f11677c = r12;
        this.f11675a = C0824l.a(EnumC0823k.f10001d);
    }

    @Override // c5.L
    public final void a(C0824l r6) {
        C1055k1.f11717o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{r6, this.f11676b.f11709a});
        this.f11675a = r6;
        C1055k1 r62 = this.f11677c;
        if (r62.f11719h.c() == true) goto L5;
        return;
    L5:
        if (((C1052j1) r62.g.get(r62.f11719h.a())).f11711c != this) goto L9;
        r62.j(this.f11676b);
        return;
    }
}
