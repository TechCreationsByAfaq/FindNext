package L5;

/* loaded from: classes.dex */
public abstract class H {

    /* renamed from: a, reason: collision with root package name */
    public static final K f3552a = null;

    static {
        int r12 = Q5.t.f5999a;
        String r02 = System.getProperty("kotlinx.coroutines.main.delay");     // Catch: SecurityException -> L5
    L6:
        if (r02 == null) goto L8;
        boolean r03 = Boolean.parseBoolean(r02);
    L9:
        if (r03 == true) goto L11;
        K r04 = G.f3549m;
    L14:
        f3552a = r04;
        return;
    L11:
        S5.e r05 = P.f3565a;
        M5.d r06 = Q5.m.f5990a;
        M5.d r13 = r06.f4068d;
        boolean r14 = r06 instanceof K;
        r04 = r06;
        if (r14 == true) goto L14;
        r04 = G.f3549m;
        goto L14
    L8:
        r03 = false;
    L5:
        r02 = null;
        goto L6
    }
}
