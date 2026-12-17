package B;

import E0.D0;
import E0.E1;
import c.InterfaceC0747c;
import com.mapbox.common.Cancelable;
import d.C0959a;
import d.C0962d;
import java.util.Iterator;
import o5.C1514n;

/* renamed from: B.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0044m implements S.E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f354b;

    public /* synthetic */ C0044m(Object r12, int r22) {
        this.f353a = r22;
        this.f354b = r12;
    }

    @Override // S.E
    public final void a() {
        switch(this.f353a) {
            case 0: goto L41;
            case 1: goto L39;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L27;
            case 6: goto L22;
            case 7: goto L17;
            case 8: goto L9;
            default: goto L4;
        };
    L4:
        Iterator r02 = ((C0962d) this.f354b).f9632b.iterator();
    L6:
        if (r02.hasNext() == false) goto L8;
        ((InterfaceC0747c) r02.next()).cancel();
        goto L6
    L8:
        return;
    L9:
        f.h r03 = ((C0959a) this.f354b).f11011a;
        if (r03 == null) goto L12;
        r03.b();
        C1514n r04 = C1514n.f14137a;
    L13:
        if (r04 == null) goto L16;
        return;
    L16:
        throw new IllegalStateException("Launcher has not been initialized");
    L12:
        r04 = null;
        goto L13
    L17:
        c1.s r05 = (c1.s) this.f354b;
        E1 r12 = r05.f1999c;
        if (r12 == null) goto L20;
        r12.a();
    L20:
        r05.f1999c = null;
        r05.requestLayout();
        androidx.lifecycle.Q.g(r05, null);
        r05.f9802s.removeViewImmediate(r05);
        return;
    L22:
        c1.q r06 = (c1.q) this.f354b;
        r06.dismiss();
        c1.o r07 = r06.f9784l;
        E1 r13 = r07.f1999c;
        if (r13 == null) goto L25;
        r13.a();
    L25:
        r07.f1999c = null;
        r07.requestLayout();
        return;
    L27:
        Cancelable r08 = (Cancelable) this.f354b;
        if (r08 == null) goto L45;
        r08.cancel();
        return;
    L45:
        return;
    L31:
        ((K.O) this.f354b).k();
        return;
    L33:
        ((D0) this.f354b).f1798a.invoke();
        return;
    L35:
        w r09 = (w) this.f354b;
        int r14 = r09.f388d.f();
        int r22 = 0;
    L36:
        if (r22 >= r14) goto L38;
        r09.b();
        r22 = r22 + 1;
        goto L36
    L38:
        return;
    L39:
        ((z) this.f354b).f393b = null;
        return;
    L41:
        ((C0046o) this.f354b).f359c = null;
    }
}
