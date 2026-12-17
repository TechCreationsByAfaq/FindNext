package S0;

import E0.AbstractC0209q0;
import android.view.inputmethod.CursorAnchorInfo;
import k0.C1244d;

/* renamed from: S0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0506c {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder r6, M0.G r7, C1244d r8) {
        if (r8.e() == true) goto L9;
        int r02 = r7.f3703b.c(r8.f12876b);
        M0.n r12 = r7.f3703b;
        int r82 = r12.c(r8.f12878d);
        if (r02 > r82) goto L9;
    L6:
        AbstractC0209q0.n(r6, r7.f(r02), r12.d(r02), r7.g(r02), r12.b(r02));
        if (r02 == r82) goto L9;
        r02 = r02 + 1;
    L9:
        return r6;
    }
}
