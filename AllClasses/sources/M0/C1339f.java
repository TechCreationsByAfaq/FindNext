package m0;

import java.util.Arrays;
import l0.C1292u;
import l0.M;

/* renamed from: m0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1339f extends C1340g {

    /* renamed from: e, reason: collision with root package name */
    public final C1350q f13349e;

    /* renamed from: f, reason: collision with root package name */
    public final C1350q f13350f;
    public final float[] g;

    public C1339f(C1350q r11, C1350q r12) {
        super(r12, r11, r12, null);
        this.f13349e = r11;
        this.f13350f = r12;
        C1352s r02 = r12.f13374d;
        C1352s r13 = r11.f13374d;
        boolean r03 = AbstractC1343j.d(r13, r02);
        float[] r112 = r11.f13378i;
        float[] r22 = r12.j;
        if (r03 == false) goto L5;
        float[] r113 = AbstractC1343j.h(r22, r112);
    L12:
        this.g = r113;
        return;
    L5:
        float[] r04 = r13.a();
        C1352s r32 = r12.f13374d;
        float[] r42 = r32.a();
        C1352s r52 = AbstractC1343j.f13357b;
        boolean r14 = AbstractC1343j.d(r13, r52);
        float[] r6 = AbstractC1343j.f13360e;
        float[] r7 = C1334a.f13320b.f13321a;
        if (r14 == true) goto L9;
        float[] r15 = Arrays.copyOf(r6, 3);
        kotlin.jvm.internal.l.f(r15, "copyOf(this, size)");
        r112 = AbstractC1343j.h(AbstractC1343j.c(r7, r04, r15), r112);
    L9:
        if (AbstractC1343j.d(r32, r52) == true) goto L11;
        float[] r05 = Arrays.copyOf(r6, 3);
        kotlin.jvm.internal.l.f(r05, "copyOf(this, size)");
        r22 = AbstractC1343j.g(AbstractC1343j.h(AbstractC1343j.c(r7, r42, r05), r12.f13378i));
    L11:
        r113 = AbstractC1343j.h(r22, r112);
        goto L12
    }

    @Override // m0.C1340g
    public final long a(long r8) {
        float r02 = C1292u.h(r8);
        float r12 = C1292u.g(r8);
        float r22 = C1292u.e(r8);
        float r82 = C1292u.d(r8);
        C1346m r9 = this.f13349e.f13384p;
        float r03 = (float) r9.c(r02);
        float r13 = (float) r9.c(r12);
        float r92 = (float) r9.c(r22);
        float[] r23 = this.g;
        float r32 = (r23[6] * r92) + ((r23[3] * r13) + (r23[0] * r03));
        float r42 = (r23[7] * r92) + ((r23[4] * r13) + (r23[1] * r03));
        float r14 = (r23[8] * r92) + ((r23[5] * r13) + (r23[2] * r03));
        C1350q r93 = this.f13350f;
        float r04 = (float) r93.f13381m.c(r32);
        double r24 = r42;
        C1346m r43 = r93.f13381m;
        return M.b(r04, (float) r43.c(r24), (float) r43.c(r14), r82, r93);
    }
}
