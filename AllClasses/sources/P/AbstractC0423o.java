package P;

import S.C0488p;
import l0.C1292u;

/* renamed from: P.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0423o {

    /* renamed from: a, reason: collision with root package name */
    public static final A.h0 f5343a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final A.h0 f5344b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final float f5345c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f5346d = 0.0f;

    static {
        float r02 = 24;
        float r12 = 8;
        f5343a = new A.h0(r02, r12, r02, r12);
        float r22 = 16;
        androidx.compose.foundation.layout.b.b(r22, r12, r02, r12);
        float r03 = 12;
        f5344b = new A.h0(r03, r12, r03, r12);
        androidx.compose.foundation.layout.b.b(r03, r12, r22, r12);
        f5345c = 58;
        f5346d = 40;
        float r04 = R.d.f6048a;
    }

    public static C0421n a(long r18, long r20, C0488p r22, int r23) {
        if ((r23 & 2) == 0) goto L5;
        long r02 = C1292u.g;
    L6:
        long r24 = C1292u.g;
        C0421n r42 = c((G) r22.k(I.f4895a));
        if (r18 == 16) goto L9;
        long r10 = r18;
    L11:
        if (r02 == 16) goto L13;
    L12:
        long r12 = r02;
        if (r24 == 16) goto L17;
        long r14 = r24;
    L19:
        if (r24 == 16) goto L22;
        r42.getClass();
    L24:
        return new C0421n(r10, r12, r14, r24);
    L22:
        r24 = r42.f5283d;
        goto L24
    L17:
        r14 = r42.f5282c;
        goto L19
    L13:
        r02 = r42.f5281b;
        goto L12
    L9:
        r10 = r42.f5280a;
        goto L11
    L5:
        r02 = r20;
        goto L6
    }

    public static C0430s b(int r6, float r7) {
        if ((r6 & 1) == 0) goto L6;
        r7 = R.d.f6048a;
    L6:
        return new C0430s(r7, R.d.f6055i, R.d.f6053f, R.d.g, R.d.f6051d);
    }

    public static C0421n c(G r10) {
        C0421n r02 = r10.f4836K;
        if (r02 != null) goto L6;
        float r12 = R.d.f6048a;
        C0421n r03 = new C0421n(I.c(r10, 26), I.c(r10, R.d.f6054h), C1292u.b(0.12f, I.c(r10, R.d.f6050c)), C1292u.b(0.38f, I.c(r10, R.d.f6052e)));
        r10.f4836K = r03;
        return r03;
    L6:
        return r02;
    }
}
