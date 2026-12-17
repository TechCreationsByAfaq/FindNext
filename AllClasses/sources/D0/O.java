package D0;

import java.util.Map;

/* loaded from: classes.dex */
public final class O implements B0.G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1166b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f1167c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.c f1168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f1169e;

    public O(int r12, int r22, Map r32, B5.c r42, Q r52) {
        this.f1165a = r12;
        this.f1166b = r22;
        this.f1167c = r32;
        this.f1168d = r42;
        this.f1169e = r52;
    }

    @Override // B0.G
    public final int g() {
        return this.f1166b;
    }

    @Override // B0.G
    public final int o() {
        return this.f1165a;
    }

    @Override // B0.G
    public final Map p() {
        return this.f1167c;
    }

    @Override // B0.G
    public final void q() {
        B0.C r02 = this.f1169e.f1174n;
        this.f1168d.invoke(r02);
    }

    @Override // B0.G
    public final B5.c r() {
        return null;
    }
}
