package y;

import S.C0467e0;
import kotlin.jvm.internal.u;
import o5.C1514n;
import u.C1758k;
import x.C1894n0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17021a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f17022b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f17023c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1894n0 f17024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f17025e;

    /* JADX WARN: Multi-variable type inference failed */
    public j(float r22, u r32, C1894n0 r42, B5.c r52) {
        this.f17021a = 1;
        this.f17022b = r22;
        this.f17023c = r32;
        this.f17024d = r42;
        this.f17025e = (kotlin.jvm.internal.m) r52;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r5v1, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r9v12, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r9) {
        switch(this.f17021a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        C1758k r92 = (C1758k) r9;
        float r02 = l.c(((Number) r92.f15781e.getValue()).floatValue(), this.f17022b);
        u r12 = this.f17023c;
        float r22 = r02 - r12.f12978a;
        float r32 = this.f17024d.a(r22);
        this.f17025e.invoke(Float.valueOf(r32));
        if (Math.abs(r22 - r32) <= 0.5f) goto L7;
    L9:
        r92.f15784i.setValue(Boolean.FALSE);
        r92.f15780d.invoke();
    L10:
        r12.f12978a += r32;
        return C1514n.f14137a;
    L7:
        if (r02 != ((Number) r92.f15781e.getValue()).floatValue()) goto L9;
    L12:
        C1758k r93 = (C1758k) r9;
        float r03 = Math.abs(((Number) r93.f15781e.getValue()).floatValue());
        float r13 = this.f17022b;
        float r23 = Math.abs(r13);
        u r24 = this.f17023c;
        ?? r42 = r93.f15780d;
        C0467e0 r52 = r93.f15784i;
        C0467e0 r94 = r93.f15781e;
        d r6 = (d) this.f17025e;
        C1894n0 r7 = this.f17024d;
        if (r03 < r23) goto L18;
        float r95 = l.c(((Number) r94.getValue()).floatValue(), r13);
        float r04 = r95 - r24.f12978a;
        float r14 = r7.a(r04);
        r6.invoke(Float.valueOf(r14));
        if (Math.abs(r04 - r14) <= 0.5f) goto L17;
        r52.setValue(Boolean.FALSE);
        r42.invoke();
    L17:
        r52.setValue(Boolean.FALSE);
        r42.invoke();
        r24.f12978a = r95;
    L23:
        return C1514n.f14137a;
    L18:
        float r05 = ((Number) r94.getValue()).floatValue() - r24.f12978a;
        float r15 = r7.a(r05);
        r6.invoke(Float.valueOf(r15));
        if (Math.abs(r05 - r15) <= 0.5f) goto L21;
        r52.setValue(Boolean.FALSE);
        r42.invoke();
    L21:
        r24.f12978a = ((Number) r94.getValue()).floatValue();
        goto L23
    }

    public j(float r22, u r32, C1894n0 r42, d r52) {
        this.f17021a = 0;
        this.f17022b = r22;
        this.f17023c = r32;
        this.f17024d = r42;
        this.f17025e = r52;
        super(1);
    }
}
