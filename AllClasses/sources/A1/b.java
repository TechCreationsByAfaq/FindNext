package A1;

import android.database.DataSetObserver;
import o.H0;
import o.g1;

/* loaded from: classes.dex */
public final class b extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f247b;

    public /* synthetic */ b(Object r12, int r22) {
        this.f246a = r22;
        this.f247b = r12;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch(this.f246a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        H0 r02 = (H0) this.f247b;
        if (r02.f13680D.isShowing() == false) goto L10;
        r02.a();
        return;
    L10:
        return;
    L8:
        g1 r03 = (g1) this.f247b;
        r03.f248a = true;
        r03.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch(this.f246a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((H0) this.f247b).dismiss();
        return;
    L6:
        g1 r02 = (g1) this.f247b;
        r02.f248a = false;
        r02.notifyDataSetInvalidated();
    }
}
