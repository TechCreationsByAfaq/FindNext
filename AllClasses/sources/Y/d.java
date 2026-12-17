package y;

import kotlin.jvm.internal.u;
import o5.C1514n;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16997a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f16998b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16999c;

    /* JADX WARN: Multi-variable type inference failed */
    public d(u r12, B5.c r22, int r32) {
        this.f16997a = r32;
        switch(r32) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        this.f16998b = r12;
        this.f16999c = (kotlin.jvm.internal.m) r22;
        super(1);
        return;
    L6:
        this.f16998b = r12;
        this.f16999c = (kotlin.jvm.internal.m) r22;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v4, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f16997a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        float r33 = ((Number) r32).floatValue();
        u r02 = this.f16998b;
        float r12 = r02.f12978a - r33;
        r02.f12978a = r12;
        Float r34 = Float.valueOf(r12);
        this.f16999c.invoke(r34);
        return C1514n.f14137a;
    L6:
        float r35 = ((Number) r32).floatValue();
        u r03 = this.f16998b;
        float r13 = r03.f12978a - r35;
        r03.f12978a = r13;
        Float r36 = Float.valueOf(r13);
        this.f16999c.invoke(r36);
        return C1514n.f14137a;
    }
}
