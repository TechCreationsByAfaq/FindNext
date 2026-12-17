package w;

import S.C0464d;
import S.C0488p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f16308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f16309b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1833a f16310c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f16312e;

    /* JADX WARN: Multi-variable type inference failed */
    public m(String r12, boolean r22, C1833a r32, B5.a r42, int r52) {
        this.f16308a = r12;
        this.f16309b = r22;
        this.f16310c = r32;
        this.f16311d = (kotlin.jvm.internal.m) r42;
        this.f16312e = r52;
        super(2);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.e
    public final Object invoke(Object r7, Object r8) {
        C0488p r42 = (C0488p) r7;
        ((Number) r8).intValue();
        int r52 = C0464d.W(this.f16312e | 1);
        ?? r32 = this.f16311d;
        boolean r12 = this.f16309b;
        C1833a r22 = this.f16310c;
        n.b(this.f16308a, r12, r22, r32, r42, r52);
        return C1514n.f14137a;
    }
}
