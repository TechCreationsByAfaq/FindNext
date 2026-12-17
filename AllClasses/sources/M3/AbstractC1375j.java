package m3;

import java.util.Comparator;

/* renamed from: m3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1375j implements InterfaceC1373h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13419a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13420b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1373h f13421c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1373h f13422d;

    public AbstractC1375j(Object r12, Object r22, InterfaceC1373h r32, InterfaceC1373h r42) {
        this.f13419a = r12;
        this.f13420b = r22;
        C1372g r13 = C1372g.f13418a;
        if (r32 != null) goto L5;
        r32 = r13;
    L5:
        this.f13421c = r32;
        if (r42 != null) goto L8;
        r42 = r13;
    L8:
        this.f13422d = r42;
    }

    @Override // m3.InterfaceC1373h
    public final InterfaceC1373h a(Object r32, Object r42, Comparator r52) {
        int r02 = r52.compare(r32, this.f13419a);
        if (r02 >= 0) goto L5;
        AbstractC1375j r33 = j(null, null, this.f13421c.a(r32, r42, r52), null);
    L9:
        return r33.k();
    L5:
        if (r02 != 0) goto L7;
        r33 = j(r32, r42, null, null);
        goto L9
    L7:
        r33 = j(null, null, null, this.f13422d.a(r32, r42, r52));
        goto L9
    }

    @Override // m3.InterfaceC1373h
    public final InterfaceC1373h c(Object r6, Comparator r7) {
        if (r7.compare(r6, this.f13419a) >= 0) goto L14;
        if (this.f13421c.isEmpty() == false) goto L7;
    L11:
        AbstractC1375j r02 = this;
    L12:
        AbstractC1375j r62 = r02.j(null, null, r02.f13421c.c(r6, r7), null);
    L35:
        return r62.k();
    L7:
        if (this.f13421c.b() == true) goto L11;
        if (((AbstractC1375j) this.f13421c).f13421c.b() == true) goto L11;
        r02 = m();
        goto L12
    L14:
        if (this.f13421c.b() == false) goto L16;
        AbstractC1375j r03 = p();
    L17:
        InterfaceC1373h r22 = r03.f13422d;
        if (r22.isEmpty() == true) goto L27;
        if (r22.b() == true) goto L27;
        if (((AbstractC1375j) r22).f13421c.b() == true) goto L27;
        r03 = r03.h();
        if (r03.f13421c.e().b() == false) goto L27;
        r03 = r03.p().h();
    L27:
        if (r7.compare(r6, r03.f13419a) != 0) goto L33;
        InterfaceC1373h r23 = r03.f13422d;
        if (r23.isEmpty() == true) goto L31;
        InterfaceC1373h r32 = r23.d();
        r03 = r03.j(r32.getKey(), r32.getValue(), null, ((AbstractC1375j) r23).o());
        goto L33
    L31:
        return C1372g.f13418a;
    L33:
        r62 = r03.j(null, null, null, r03.f13422d.c(r6, r7));
        goto L35
    L16:
        r03 = this;
        goto L17
    }

    @Override // m3.InterfaceC1373h
    public final InterfaceC1373h d() {
        if (this.f13421c.isEmpty() == false) goto L6;
        return this;
    L6:
        return this.f13421c.d();
    }

    @Override // m3.InterfaceC1373h
    public final InterfaceC1373h e() {
        return this.f13421c;
    }

    @Override // m3.InterfaceC1373h
    public final /* bridge */ /* synthetic */ InterfaceC1373h f(int r12, AbstractC1375j r22, AbstractC1375j r32) {
        return i(r12, r22, r32);
    }

    @Override // m3.InterfaceC1373h
    public final InterfaceC1373h g() {
        InterfaceC1373h r02 = this.f13422d;
        if (r02.isEmpty() == false) goto L6;
        return this;
    L6:
        return r02.g();
    }

    @Override // m3.InterfaceC1373h
    public final Object getKey() {
        return this.f13419a;
    }

    @Override // m3.InterfaceC1373h
    public final Object getValue() {
        return this.f13420b;
    }

    public final AbstractC1375j h() {
        InterfaceC1373h r02 = this.f13421c;
        int r22 = 1;
        if (r02.b() == false) goto L5;
        int r12 = 2;
    L6:
        InterfaceC1373h r03 = r02.f(r12, null, null);
        InterfaceC1373h r13 = this.f13422d;
        if (r13.b() == false) goto L9;
        int r52 = 2;
    L10:
        InterfaceC1373h r14 = r13.f(r52, null, null);
        if (b() == false) goto L14;
        r22 = 2;
    L14:
        return i(r22, r03, r14);
    L9:
        r52 = 1;
        goto L10
    L5:
        r12 = 1;
        goto L6
    }

    public final AbstractC1375j i(int r42, InterfaceC1373h r52, InterfaceC1373h r6) {
        if (r52 != null) goto L4;
        r52 = this.f13421c;
    L4:
        if (r6 != null) goto L6;
        r6 = this.f13422d;
    L6:
        Object r12 = this.f13419a;
        Object r22 = this.f13420b;
        if (r42 != 1) goto L11;
        return new C1374i(r12, r22, r52, r6);
    L11:
        return new C1371f(r12, r22, r52, r6);
    }

    @Override // m3.InterfaceC1373h
    public final boolean isEmpty() {
        return false;
    }

    public abstract AbstractC1375j j(Object r12, Object r22, InterfaceC1373h r32, InterfaceC1373h r42);

    public final AbstractC1375j k() {
        InterfaceC1373h r02 = this.f13422d;
        if (r02.b() == true) goto L5;
    L7:
        AbstractC1375j r03 = this;
    L9:
        if (r03.f13421c.b() == false) goto L14;
        if (((AbstractC1375j) r03.f13421c).f13421c.b() == false) goto L14;
        r03 = r03.p();
    L14:
        if (r03.f13421c.b() == true) goto L16;
        return r03;
    L16:
        if (r03.f13422d.b() == true) goto L18;
        return r03;
    L18:
        return r03.h();
    L5:
        if (this.f13421c.b() == true) goto L7;
        AbstractC1375j r12 = i(1, null, ((AbstractC1375j) r02).f13421c);
        r03 = (AbstractC1375j) r02.f(l(), r12, null);
        goto L9
    }

    public abstract int l();

    public final AbstractC1375j m() {
        AbstractC1375j r02 = h();
        InterfaceC1373h r12 = r02.f13422d;
        if (r12.e().b() == false) goto L6;
        AbstractC1375j r03 = r02.j(null, null, null, ((AbstractC1375j) r12).p());
        InterfaceC1373h r13 = r03.f13422d;
        AbstractC1375j r32 = r03.i(1, null, ((AbstractC1375j) r13).f13421c);
        return ((AbstractC1375j) r13.f(r03.l(), r32, null)).h();
    L6:
        return r02;
    }

    @Override // m3.InterfaceC1373h
    public final InterfaceC1373h n() {
        return this.f13422d;
    }

    public final InterfaceC1373h o() {
        if (this.f13421c.isEmpty() == false) goto L7;
        return C1372g.f13418a;
    L7:
        if (this.f13421c.b() == false) goto L9;
    L11:
        AbstractC1375j r02 = this;
    L13:
        return r02.j(null, null, ((AbstractC1375j) r02.f13421c).o(), null).k();
    L9:
        if (this.f13421c.e().b() == true) goto L11;
        r02 = m();
        goto L13
    }

    public final AbstractC1375j p() {
        AbstractC1375j r02 = i(1, ((AbstractC1375j) this.f13421c).f13422d, null);
        return (AbstractC1375j) this.f13421c.f(l(), null, r02);
    }

    public void q(AbstractC1375j r12) {
        this.f13421c = r12;
    }
}
