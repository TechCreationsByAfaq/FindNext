package m3;

/* renamed from: m3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1374i extends AbstractC1375j {
    @Override // m3.InterfaceC1373h
    public final boolean b() {
        return true;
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
        return new C1374i(r22, r32, r42, r52);
    }

    @Override // m3.AbstractC1375j
    public final int l() {
        return 1;
    }

    @Override // m3.InterfaceC1373h
    public final int size() {
        int r02 = this.f13421c.size() + 1;
        return this.f13422d.size() + r02;
    }
}
