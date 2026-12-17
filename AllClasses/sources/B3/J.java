package B3;

import c5.j0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class J implements N {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f548a;

    public J(L r12) {
        this.f548a = r12;
    }

    @Override // B3.N
    public final void a() {
        L r02 = this.f548a;
        Iterator r12 = ((HashMap) r02.f555f).values().iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        r02.h((x3.H) r12.next());
        goto L4
    }

    @Override // B3.N
    public final void b(j0 r8) {
        L r02 = this.f548a;
        r02.getClass();
        boolean r22 = true;
        if (r8.e() == false) goto L5;
        D5.b.B(!r02.i(), "Watch stream was stopped gracefully while still needed.", new Object[0]);
    L5:
        r02.j = null;
        boolean r42 = r02.i();
        F r52 = (F) r02.g;
        if (r42 == true) goto L8;
        r52.c(1);
        return;
    L8:
        if (r52.f530a != 2) goto L18;
        r52.b(1);
        if (r52.f531b != 0) goto L12;
        boolean r82 = true;
    L13:
        D5.b.B(r82, "watchStreamFailures must be 0", new Object[0]);
        if (r52.f532c == null) goto L17;
        r22 = false;
    L17:
        D5.b.B(r22, "onlineStateTimer must be null", new Object[0]);
    L24:
        r02.k();
        return;
    L12:
        r82 = false;
        goto L13
    L18:
        int r32 = r52.f531b + 1;
        r52.f531b = r32;
        if (r32 < 1) goto L24;
        B.O r23 = r52.f532c;
        if (r23 == null) goto L23;
        r23.k();
        r52.f532c = null;
    L23:
        Locale r12 = Locale.ENGLISH;
        r52.a("Connection failed 1 times. Most recent error: " + r8);
        r52.b(3);
        goto L24
    }
}
