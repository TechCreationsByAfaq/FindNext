package m3;

/* renamed from: m3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1371f extends AbstractC1375j {

    /* renamed from: e, reason: collision with root package name */
    public int f13417e;

    public C1371f(Object r12, Object r22, InterfaceC1373h r32, InterfaceC1373h r42) {
        super(r12, r22, r32, r42);
        this.f13417e = -1;
    }

    @Override // m3.InterfaceC1373h
    public final boolean b() {
        return false;
    }

    @Override // m3.AbstractC1375j
    public final AbstractC1375j j(Object r22, Object r32, InterfaceC1373h r42, InterfaceC1373h r52) {
        if (r22 != null) goto L4;
        r22 = this.f13419a;
    L4:
        if (r32 != null) goto L6;
        r32 = this.f13420b;
    L6:
        if (r42 != null) goto L8;
        r42 = this.f13421c;
    L8:
        if (r52 != null) goto L11;
        r52 = this.f13422d;
    L11:
        return new C1371f(r22, r32, r42, r52);
    }

    @Override // m3.AbstractC1375j
    public final int l() {
        return 2;
    }

    @Override // m3.AbstractC1375j
    public final void q(AbstractC1375j r32) {
        if (this.f13417e != (-1)) goto L7;
        this.f13421c = r32;
        return;
    L7:
        throw new IllegalStateException("Can't set left after using size");
    }

    @Override // m3.InterfaceC1373h
    public final int size() {
        if (this.f13417e != (-1)) goto L6;
        int r02 = this.f13421c.size() + 1;
        this.f13417e = this.f13422d.size() + r02;
    L6:
        return this.f13417e;
    }
}
