package B0;

import D0.C0137t;
import D0.C0138u;
import java.util.Map;

/* renamed from: B0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0071v implements G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f484a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f485b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f486c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0072w f487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B f488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5.c f489f;

    public C0071v(int r12, int r22, Map r32, C0072w r42, B r52, B5.c r6) {
        this.f484a = r12;
        this.f485b = r22;
        this.f486c = r32;
        this.f487d = r42;
        this.f488e = r52;
        this.f489f = r6;
    }

    @Override // B0.G
    public final int g() {
        return this.f485b;
    }

    @Override // B0.G
    public final int o() {
        return this.f484a;
    }

    @Override // B0.G
    public final Map p() {
        return this.f486c;
    }

    @Override // B0.G
    public final void q() {
        boolean r02 = this.f487d.q();
        B5.c r12 = this.f489f;
        B r22 = this.f488e;
        if (r02 == false) goto L8;
        C0137t r03 = ((C0138u) r22.f396a.f1052B.f1202c).f1319P;
        if (r03 == null) goto L8;
        r12.invoke(r03.f1174n);
        return;
    L8:
        r12.invoke(((C0138u) r22.f396a.f1052B.f1202c).f1174n);
    }

    @Override // B0.G
    public final B5.c r() {
        return null;
    }
}
