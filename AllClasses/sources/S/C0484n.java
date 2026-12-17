package S;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import s5.InterfaceC1696j;

/* renamed from: S.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0484n extends r {

    /* renamed from: a, reason: collision with root package name */
    public final int f6471a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6472b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6473c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f6474d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f6475e;

    /* renamed from: f, reason: collision with root package name */
    public final C0467e0 f6476f;
    public final /* synthetic */ C0488p g;

    public C0484n(C0488p r12, int r22, boolean r32, boolean r42, Q r52) {
        this.g = r12;
        this.f6471a = r22;
        this.f6472b = r32;
        this.f6473c = r42;
        this.f6475e = new LinkedHashSet();
        this.f6476f = C0464d.M(a0.d.f7650d, Q.f6394d);
    }

    @Override // S.r
    public final void a(C0495t r22, a0.a r32) {
        this.g.f6498b.a(r22, r32);
    }

    @Override // S.r
    public final void b() {
        C0488p r02 = this.g;
        r02.f6520z--;
    }

    @Override // S.r
    public final boolean c() {
        return this.g.f6498b.c();
    }

    @Override // S.r
    public final boolean d() {
        return this.f6472b;
    }

    @Override // S.r
    public final boolean e() {
        return this.f6473c;
    }

    @Override // S.r
    public final InterfaceC0473h0 f() {
        return (InterfaceC0473h0) this.f6476f.getValue();
    }

    @Override // S.r
    public final int g() {
        return this.f6471a;
    }

    @Override // S.r
    public final InterfaceC1696j h() {
        return this.g.f6498b.h();
    }

    @Override // S.r
    public final void i(C0495t r42) {
        C0488p r02 = this.g;
        r02.f6498b.i(r02.g);
        r02.f6498b.i(r42);
    }

    @Override // S.r
    public final void j(Set r22) {
        HashSet r02 = this.f6474d;
        if (r02 != null) goto L5;
        r02 = new HashSet();
        this.f6474d = r02;
    L5:
        r02.add(r22);
    }

    @Override // S.r
    public final void k(C0488p r22) {
        this.f6475e.add(r22);
    }

    @Override // S.r
    public final void l(C0495t r22) {
        this.g.f6498b.l(r22);
    }

    @Override // S.r
    public final void m() {
        this.g.f6520z++;
    }

    @Override // S.r
    public final void n(C0488p r42) {
        HashSet r02 = this.f6474d;
        if (r02 == null) goto L8;
        Iterator r03 = r02.iterator();
    L6:
        if (r03.hasNext() == false) goto L8;
        Set r12 = (Set) r03.next();
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
        r12.remove(r42.f6499c);
    L8:
        LinkedHashSet r04 = this.f6475e;
        kotlin.jvm.internal.A.a(r04);
        r04.remove(r42);
    }

    @Override // S.r
    public final void o(C0495t r22) {
        this.g.f6498b.o(r22);
    }

    public final void p() {
        LinkedHashSet r02 = this.f6475e;
        if (r02.isEmpty() == true) goto L17;
        HashSet r12 = this.f6474d;
        if (r12 == null) goto L13;
        Iterator r22 = r02.iterator();
    L8:
        if (r22.hasNext() == false) goto L13;
        C0488p r32 = (C0488p) r22.next();
        Iterator r42 = r12.iterator();
    L11:
        if (r42.hasNext() == false) goto L8;
        ((Set) r42.next()).remove(r32.f6499c);
    L13:
        r02.clear();
        return;
    }
}
