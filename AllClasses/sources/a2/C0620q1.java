package a2;

import L5.C0309n;
import android.location.Location;
import java.util.ArrayList;
import o1.AbstractC1493e;
import o1.C1492d;
import q1.InterfaceC1569a;
import r.C1590H;

/* renamed from: a2.q1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0620q1 implements InterfaceC1569a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8514b;

    public /* synthetic */ C0620q1(Object r12, int r22) {
        this.f8513a = r22;
        this.f8514b = r12;
    }

    @Override // q1.InterfaceC1569a
    public final void accept(Object r52) {
        switch(this.f8513a) {
            case 0: goto L26;
            case 1: goto L21;
            default: goto L4;
        };
    L4:
        C1492d r53 = (C1492d) r52;
        Object r02 = AbstractC1493e.f14095c;
        monitor-enter(r02);
        C1590H r12 = AbstractC1493e.f14096d;     // Catch: Throwable -> L10
        ArrayList r22 = (ArrayList) r12.get((String) this.f8514b);     // Catch: Throwable -> L10
        if (r22 != null) goto L12;
        monitor-exit(r02);     // Catch: Throwable -> L10
        return;
    L12:
        r12.remove((String) this.f8514b);     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        int r03 = 0;
    L16:
        if (r03 >= r22.size()) goto L30;
        ((InterfaceC1569a) r22.get(r03)).accept(r53);
        r03 = r03 + 1;
        goto L16
    L30:
        return;
    L10:
        th = move-exception;
        throw th;
    L21:
        C1492d r54 = (C1492d) r52;
        if (r54 != null) goto L24;
        r54 = new C1492d(-3);
    L24:
        ((c5.p0) this.f8514b).t(r54);
        return;
    L26:
        C0309n r04 = (C0309n) this.f8514b;
        r04.resumeWith((Location) r52);
    }
}
