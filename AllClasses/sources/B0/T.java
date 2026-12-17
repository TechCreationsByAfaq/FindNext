package B0;

import a.AbstractC0552a;
import java.util.ArrayList;
import java.util.List;
import p5.C1554t;

/* loaded from: classes.dex */
public final class T extends D0.D {

    /* renamed from: b, reason: collision with root package name */
    public static final T f435b = null;

    static {
        f435b = new T("Undefined intrinsics block and it is required");
    }

    @Override // B0.F
    public final G i(H r8, List r9, long r10) {
        boolean r02 = r9.isEmpty();
        C1554t r12 = C1554t.f14915a;
        if (r02 == true) goto L18;
        int r32 = 0;
        if (r9.size() != 1) goto L8;
        O r92 = ((E) r9.get(0)).a(r10);
        return r8.i(AbstractC0552a.C(r92.f423a, r10), AbstractC0552a.B(r92.f424b, r10), r12, new A.B(r92, 4));
    L8:
        ArrayList r03 = new ArrayList(r9.size());
        int r22 = r9.size();
        int r42 = 0;
    L9:
        if (r42 >= r22) goto L11;
        r03.add(((E) r9.get(r42)).a(r10));
        r42 = r42 + 1;
        goto L9
    L11:
        int r93 = r03.size();
        int r23 = 0;
        int r43 = 0;
    L12:
        if (r32 >= r93) goto L15;
        O r52 = (O) r03.get(r32);
        r23 = Math.max(r52.f423a, r23);
        r43 = Math.max(r52.f424b, r43);
        r32 = r32 + 1;
        goto L12
    L15:
        return r8.i(AbstractC0552a.C(r23, r10), AbstractC0552a.B(r43, r10), r12, new S(0, r03));
    L18:
        return r8.i(Y0.a.j(r10), Y0.a.i(r10), r12, P.f429c);
    }
}
