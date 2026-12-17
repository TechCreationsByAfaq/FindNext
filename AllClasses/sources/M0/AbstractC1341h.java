package m0;

import r.AbstractC1601j;
import r.C1609r;

/* renamed from: m0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1341h {

    /* renamed from: a, reason: collision with root package name */
    public static final C1609r f13355a = null;

    static {
        C1350q r02 = C1337d.f13332c;
        int r12 = r02.f13329c;
        int r13 = r12 | (r12 << 6);
        C1338e r22 = new C1338e(r02, r02, 1);
        C1345l r32 = C1337d.f13347t;
        int r42 = r32.f13329c << 6;
        int r52 = r02.f13329c;
        int r43 = r42 | r52;
        C1340g r6 = new C1340g(r02, r32, 0);
        int r53 = (r52 << 6) | r32.f13329c;
        C1340g r8 = new C1340g(r32, r02, 0);
        C1609r r03 = AbstractC1601j.f15031a;
        C1609r r04 = new C1609r();
        r04.i(r13, r22);
        r04.i(r43, r6);
        r04.i(r53, r8);
        f13355a = r04;
    }
}
