package o;

import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final /* synthetic */ class k1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13859a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f13860b;

    public /* synthetic */ k1(Toolbar r12, int r22) {
        this.f13859a = r22;
        this.f13860b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f13859a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        this.f13860b.n();
        return;
    L6:
        m1 r02 = this.f13860b.f8887Q;
        if (r02 != null) goto L9;
        n.n r03 = null;
    L10:
        if (r03 == null) goto L13;
        r03.collapseActionView();
        return;
    L13:
        return;
    L9:
        r03 = r02.f13869b;
        goto L10
    }
}
