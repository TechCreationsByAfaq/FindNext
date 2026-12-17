package S;

import c0.AbstractC0782g;
import o5.C1514n;
import u.C1758k;

/* loaded from: classes.dex */
public final class T extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f6400b;

    /* JADX WARN: Multi-variable type inference failed */
    public T(B5.c r12, int r22) {
        this.f6399a = r22;
        switch(r22) {
            case 1: goto L8;
            case 2: goto L4;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        this.f6400b = (kotlin.jvm.internal.m) r12;
        super(1);
        return;
    L6:
        this.f6400b = (kotlin.jvm.internal.m) r12;
        super(1);
        return;
    L8:
        this.f6400b = (kotlin.jvm.internal.m) r12;
        super(1);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v4, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v9, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r1v4, types: [B5.e, kotlin.jvm.internal.m] */
    @Override // B5.c
    public final Object invoke(Object r52) {
        switch(this.f6399a) {
            case 0: goto L16;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        Long r53 = Long.valueOf(((Number) r52).longValue());
        return this.f6400b.invoke(r53);
    L6:
        C1758k r54 = (C1758k) r52;
        Object r02 = r54.f15781e.getValue();
        u.m0 r12 = u.n0.f15798a;
        u.r r55 = r54.f15782f;
        Object r56 = u.g0.f15755m.invoke(r55);
        this.f6400b.invoke(r02, r56);
        return C1514n.f14137a;
    L8:
        ?? r03 = this.f6400b;
        AbstractC0782g r57 = (AbstractC0782g) r03.invoke((c0.k) r52);
        Object r04 = c0.m.f9689b;
        monitor-enter(r04);
        c0.m.f9690c = c0.m.f9690c.m(r57.d());     // Catch: Throwable -> L13
        monitor-exit(r04);
        return r57;
    L13:
        th = move-exception;
        throw th;
    L16:
        Long r58 = Long.valueOf(((Number) r52).longValue() / 1000000);
        return this.f6400b.invoke(r58);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T(B5.e r22) {
        this.f6399a = 2;
        u.m0 r02 = u.n0.f15798a;
        this.f6400b = (kotlin.jvm.internal.m) r22;
        super(1);
    }
}
