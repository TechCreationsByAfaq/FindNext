package E0;

import java.util.Comparator;
import k0.C1244d;
import o5.C1507g;

/* loaded from: classes.dex */
public final class I implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final I f1823b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final I f1824c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final I f1825d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1826a;

    static {
        f1823b = new I(0);
        f1824c = new I(1);
        f1825d = new I(2);
    }

    public /* synthetic */ I(int r12) {
        this.f1826a = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r32, Object r42) {
        switch(this.f1826a) {
            case 0: goto L20;
            case 1: goto L9;
            default: goto L4;
        };
    L4:
        C1507g r33 = (C1507g) r32;
        C1507g r43 = (C1507g) r42;
        int r02 = Float.compare(((C1244d) r33.f14126a).f12876b, ((C1244d) r43.f14126a).f12876b);
        if (r02 == 0) goto L8;
        return r02;
    L8:
        return Float.compare(((C1244d) r33.f14126a).f12878d, ((C1244d) r43.f14126a).f12878d);
    L9:
        C1244d r34 = ((K0.o) r32).f();
        C1244d r44 = ((K0.o) r42).f();
        int r03 = Float.compare(r44.f12877c, r34.f12877c);
        if (r03 != 0) goto L32;
        int r04 = Float.compare(r34.f12876b, r44.f12876b);
        if (r04 != 0) goto L33;
        int r05 = Float.compare(r34.f12878d, r44.f12878d);
        if (r05 == 0) goto L19;
        return r05;
    L19:
        return Float.compare(r44.f12875a, r34.f12875a);
    L33:
        return r04;
    L32:
        return r03;
    L20:
        C1244d r35 = ((K0.o) r32).f();
        C1244d r45 = ((K0.o) r42).f();
        int r06 = Float.compare(r35.f12875a, r45.f12875a);
        if (r06 != 0) goto L35;
        int r07 = Float.compare(r35.f12876b, r45.f12876b);
        if (r07 != 0) goto L36;
        int r08 = Float.compare(r35.f12878d, r45.f12878d);
        if (r08 == 0) goto L30;
        return r08;
    L30:
        return Float.compare(r35.f12877c, r45.f12877c);
    L36:
        return r07;
    L35:
        return r06;
    }
}
