package A1;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import o.g1;
import o5.C1514n;

/* loaded from: classes.dex */
public final class a extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f244a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f245b;

    public a(N5.c r22, Handler r32) {
        this.f244a = 1;
        this.f245b = r22;
        super(r32);
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch(this.f244a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        return true;
    L5:
        return super.deliverSelfNotifications();
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r22, Uri r32) {
        switch(this.f244a) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        super.onChange(r22, r32);
        return;
    L6:
        C1514n r23 = C1514n.f14137a;
        ((N5.c) this.f245b).g(r23);
    }

    public a(g1 r22) {
        this.f244a = 0;
        this.f245b = r22;
        super(new Handler());
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r22) {
        switch(this.f244a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        super.onChange(r22);
        return;
    L6:
        g1 r23 = (g1) this.f245b;
        if (r23.f249b == false) goto L14;
        Cursor r02 = r23.f250c;
        if (r02 != null) goto L11;
        return;
    L11:
        if (r02.isClosed() == true) goto L16;
        r23.f248a = r23.f250c.requery();
        return;
    L16:
        return;
    }
}
