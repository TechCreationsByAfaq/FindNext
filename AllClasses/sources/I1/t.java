package I1;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f2978a;

    /* renamed from: b, reason: collision with root package name */
    public w f2979b;

    public t(int r22) {
        this.f2978a = new SparseArray(r22);
    }

    public final void a(w r52, int r6, int r7) {
        int r02 = r52.a(r6);
        SparseArray r12 = this.f2978a;
        if (r12 != null) goto L5;
        t r03 = null;
    L7:
        if (r03 != null) goto L9;
        r03 = new t(1);
        r12.put(r52.a(r6), r03);
    L9:
        if (r7 <= r6) goto L11;
        r03.a(r52, r6 + 1, r7);
        return;
    L11:
        r03.f2979b = r52;
        return;
    L5:
        r03 = (t) r12.get(r02);
        goto L7
    }
}
