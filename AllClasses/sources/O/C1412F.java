package o;

/* renamed from: o.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1412F extends AbstractViewOnTouchListenerC1481y0 {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1420N f13670o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1423Q f13671p;

    public C1412F(C1423Q r12, C1423Q r22, C1420N r32) {
        this.f13671p = r12;
        this.f13670o = r32;
        super(r22);
    }

    @Override // o.AbstractViewOnTouchListenerC1481y0
    public final n.C b() {
        return this.f13670o;
    }

    @Override // o.AbstractViewOnTouchListenerC1481y0
    public final boolean c() {
        C1423Q r02 = this.f13671p;
        if (r02.getInternalPopup().c() == true) goto L7;
        int r12 = AbstractC1414H.b(r02);
        int r22 = AbstractC1414H.a(r02);
        r02.f13730f.l(r12, r22);
        return true;
    L7:
        return true;
    }
}
