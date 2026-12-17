package A;

import java.util.List;
import o5.C1514n;

/* renamed from: A.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0021o extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0.O[] f174a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f175b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B0.H f176c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.v f177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.v f178e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0022p f179f;

    public C0021o(B0.O[] r12, List r22, B0.H r32, kotlin.jvm.internal.v r42, kotlin.jvm.internal.v r52, C0022p r6) {
        this.f174a = r12;
        this.f175b = r22;
        this.f176c = r32;
        this.f177d = r42;
        this.f178e = r52;
        this.f179f = r6;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r12) {
        B0.N r122 = (B0.N) r12;
        B0.O[] r7 = this.f174a;
        int r8 = r7.length;
        int r02 = 0;
        int r9 = 0;
    L3:
        if (r9 >= r8) goto L6;
        B0.O r13 = r7[r9];
        kotlin.jvm.internal.l.e(r13, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
        AbstractC0019m.b(r122, r13, (B0.E) this.f175b.get(r02), this.f176c.getLayoutDirection(), this.f177d.f12979a, this.f178e.f12979a, this.f179f.f180a);
        r9 = r9 + 1;
        r02 = r02 + 1;
        goto L3
    L6:
        return C1514n.f14137a;
    }
}
