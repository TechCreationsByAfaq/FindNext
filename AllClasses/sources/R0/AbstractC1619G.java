package r0;

import l0.C1284l;
import l0.C1292u;
import l0.M;

/* renamed from: r0.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1619G {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15121a = 0;

    static {
        int r02 = C1292u.f13071h;
    }

    public static final boolean a(C1284l r42) {
        if ((r42 instanceof C1284l) == true) goto L5;
        if (r42 != null) goto L12;
        return true;
    L12:
        return false;
    L5:
        if (M.p(r42.f13057c, 5) == false) goto L7;
        return true;
    L7:
        if (M.p(r42.f13057c, 3) == false) goto L12;
        return true;
    }
}
