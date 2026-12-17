package C3;

import D0.F;
import E0.N;
import S.K;
import java.util.Comparator;
import o5.C1507g;
import x3.C1940a;
import y3.C1962a;
import y3.C1963b;
import y3.C1969h;
import y3.C1972k;

/* loaded from: classes.dex */
public final /* synthetic */ class t implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f957a;

    public /* synthetic */ t(int r12) {
        this.f957a = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r52, Object r6) {
        switch(this.f957a) {
            case 0: goto L52;
            case 1: goto L46;
            case 2: goto L45;
            case 3: goto L42;
            case 4: goto L41;
            case 5: goto L28;
            case 6: goto L23;
            case 7: goto L18;
            case 8: goto L17;
            case 9: goto L12;
            case 10: goto L11;
            case 11: goto L9;
            case 12: goto L7;
            default: goto L5;
        };
    L12:
        C1962a r53 = (C1962a) r52;
        C1962a r62 = (C1962a) r6;
        int r02 = Long.compare(r53.f17056d.f17062a, r62.f17056d.f17062a);
        if (r02 == 0) goto L15;
        return r02;
    L15:
        return r53.f17054b.compareTo(r62.f17054b);
    L18:
        C1940a r54 = (C1940a) r52;
        C1940a r63 = (C1940a) r6;
        int r03 = Integer.compare(r54.f16884b, r63.f16884b);
        if (r03 == 0) goto L22;
        return r03;
    L22:
        return r54.f16883a.a(r63.f16883a);
    L23:
        C1940a r55 = (C1940a) r52;
        C1940a r64 = (C1940a) r6;
        int r04 = r55.f16883a.a(r64.f16883a);
        if (r04 == 0) goto L27;
        return r04;
    L27:
        return Integer.compare(r55.f16884b, r64.f16884b);
    L28:
        byte[] r56 = (byte[]) r52;
        byte[] r65 = (byte[]) r6;
        if (r56.length != r65.length) goto L58;
        int r12 = 0;
    L33:
        if (r12 >= r56.length) goto L39;
        byte r22 = r56[r12];
        byte r32 = r65[r12];
        if (r22 != r32) goto L59;
        r12 = r12 + 1;
        goto L33
    L59:
        return r22 - r32;
    L39:
        return 0;
    L58:
        return r56.length - r65.length;
    L42:
        C1507g r57 = (C1507g) r52;
        C1507g r66 = (C1507g) r6;
        return (((Number) r57.f14127b).intValue() - ((Number) r57.f14126a).intValue()) - (((Number) r66.f14127b).intValue() - ((Number) r66.f14126a).intValue());
    L46:
        F r58 = (F) r52;
        F r67 = (F) r6;
        float r05 = r58.f1053C.f1161r.f1119D;
        float r13 = r67.f1053C.f1161r.f1119D;
        if (r05 != r13) goto L50;
        return kotlin.jvm.internal.l.h(r58.t(), r67.t());
    L50:
        return Float.compare(r05, r13);
    L5:
        return ((v3.j) r52).f16211c.d(((v3.j) r6).f16211c);
    L7:
        return C1963b.b((C1972k) r52).a(C1963b.b((C1972k) r6));
    L9:
        return ((C1969h) r52).a((C1969h) r6);
    L11:
        return Integer.compare(((z3.i) r52).f17146a, ((z3.i) r6).f17146a);
    L17:
        return ((Long) r6).compareTo((Long) r52);
    L41:
        return kotlin.jvm.internal.l.h(((K) r52).f6353b, ((K) r6).f6353b);
    L45:
        return ((Number) N.f1873b.invoke(r52, r6)).intValue();
    L52:
        return ((Comparable) r52).compareTo((Comparable) r6);
    }
}
