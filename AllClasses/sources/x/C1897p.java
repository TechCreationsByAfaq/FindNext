package x;

import S.C0464d;
import S.C0467e0;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: x.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1897p implements InterfaceC1890l0 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.m f16624a;

    /* renamed from: b, reason: collision with root package name */
    public final C1895o f16625b;

    /* renamed from: c, reason: collision with root package name */
    public final v.i0 f16626c;

    /* renamed from: d, reason: collision with root package name */
    public final C0467e0 f16627d;

    /* renamed from: e, reason: collision with root package name */
    public final C0467e0 f16628e;

    /* renamed from: f, reason: collision with root package name */
    public final C0467e0 f16629f;

    /* JADX WARN: Multi-variable type inference failed */
    public C1897p(B5.c r32) {
        this.f16624a = (kotlin.jvm.internal.m) r32;
        this.f16625b = new C1895o(this);
        this.f16626c = new v.i0();
        Boolean r33 = Boolean.FALSE;
        S.Q r02 = S.Q.f6396f;
        this.f16627d = C0464d.M(r33, r02);
        this.f16628e = C0464d.M(r33, r02);
        this.f16629f = C0464d.M(r33, r02);
    }

    @Override // x.InterfaceC1890l0
    public final /* synthetic */ boolean a() {
        return true;
    }

    @Override // x.InterfaceC1890l0
    public final boolean b() {
        return ((Boolean) this.f16627d.getValue()).booleanValue();
    }

    @Override // x.InterfaceC1890l0
    public final /* synthetic */ boolean c() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // x.InterfaceC1890l0
    public final float d(float r22) {
        Float r23 = Float.valueOf(r22);
        return ((Number) this.f16624a.invoke(r23)).floatValue();
    }

    @Override // x.InterfaceC1890l0
    public final Object e(v.f0 r32, B5.e r42, AbstractC1783c r52) {
        Object r33 = L5.F.h(new C1893n(this, r32, r42, null), r52);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }
}
