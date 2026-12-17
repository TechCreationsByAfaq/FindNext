package J0;

import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class d extends m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final d f3082b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final d f3083c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final d f3084d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3085a;

    static {
        f3082b = new d(1, 0);
        f3083c = new d(1, 1);
        f3084d = new d(1, 2);
    }

    public /* synthetic */ d(int r12, int r22) {
        this.f3085a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f3085a) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L5;
        };
    L8:
        ((Number) r22).longValue();
        return C1514n.f14137a;
    L5:
        return Integer.valueOf(((l) r22).f3105c.a());
    L7:
        return Integer.valueOf(((l) r22).f3104b);
    }
}
