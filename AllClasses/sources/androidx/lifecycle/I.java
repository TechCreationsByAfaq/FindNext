package androidx.lifecycle;

import L5.C0309n;
import L5.InterfaceC0302j0;
import a2.C0596k1;
import o5.C1514n;

/* loaded from: classes.dex */
public final class I implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnumC0698n f9334a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f9335b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L5.D f9336c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC0698n f9337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0309n f9338e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ U5.d f9339f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0596k1 f9340l;

    public I(EnumC0698n r12, kotlin.jvm.internal.x r22, L5.D r32, EnumC0698n r42, C0309n r52, U5.d r6, C0596k1 r7) {
        this.f9334a = r12;
        this.f9335b = r22;
        this.f9336c = r32;
        this.f9337d = r42;
        this.f9338e = r52;
        this.f9339f = r6;
        this.f9340l = r7;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r42, EnumC0698n r52) {
        kotlin.jvm.internal.x r43 = this.f9335b;
        if (r52 != this.f9334a) goto L7;
        H r53 = new H(this.f9339f, this.f9340l, null);
        r43.f12981a = L5.F.x(this.f9336c, null, r53, 3);
        return;
    L7:
        if (r52 != this.f9337d) goto L13;
        InterfaceC0302j0 r02 = (InterfaceC0302j0) r43.f12981a;
        if (r02 == null) goto L11;
        r02.cancel(null);
    L11:
        r43.f12981a = null;
    L13:
        if (r52 != EnumC0698n.ON_DESTROY) goto L16;
        C1514n r44 = C1514n.f14137a;
        this.f9338e.resumeWith(r44);
        return;
    }
}
