package o;

import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class V0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13754a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f13755b;

    public /* synthetic */ V0(SearchView r12, int r22) {
        this.f13754a = r22;
        this.f13755b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f13754a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        A1.c r02 = this.f13755b.f8849T;
        if ((r02 instanceof g1) == false) goto L10;
        r02.b(null);
        return;
    L10:
        return;
    L8:
        this.f13755b.t();
    }
}
