package v3;

import E0.M;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import m3.C1369d;
import m3.C1370e;
import u.AbstractC1756i;
import y3.AbstractC1968g;
import y3.C1970i;
import y3.C1972k;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final u f16245a;

    /* renamed from: b, reason: collision with root package name */
    public final g f16246b;

    /* renamed from: c, reason: collision with root package name */
    public final C1826b f16247c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16248d;

    /* renamed from: e, reason: collision with root package name */
    public int f16249e;

    /* renamed from: f, reason: collision with root package name */
    public F f16250f;

    public v(u r22, g r32, C1826b r42) {
        this.f16248d = false;
        this.f16249e = 1;
        this.f16245a = r22;
        this.f16247c = r42;
        this.f16246b = r32;
    }

    public final boolean a() {
        return !AbstractC1756i.c(1, 2);
    }

    public final boolean b(F r15) {
        boolean r12 = true;
        if (r15.f16171d.isEmpty() == true) goto L5;
    L8:
        boolean r02 = true;
    L9:
        D5.b.B(r02, "We got a new snapshot with no changes?", new Object[0]);
        g r03 = this.f16246b;
        if (r03.f16192a == true) goto L19;
        ArrayList r8 = new ArrayList();
        Iterator r32 = r15.f16171d.iterator();
    L13:
        if (r32.hasNext() == false) goto L17;
        C1830f r42 = (C1830f) r32.next();
        if (r42.f16190a == EnumC1829e.f16188d) goto L13;
        r8.add(r42);
        goto L13
    L17:
        r15 = new F(r15.f16168a, r15.f16169b, r15.f16170c, r8, r15.f16172e, r15.f16173f, r15.g, true, r15.f16175i);
    L19:
        if (this.f16248d == true) goto L24;
        if (d(r15, this.f16249e) == false) goto L40;
        c(r15);
    L41:
        this.f16250f = r15;
        return r12;
    L40:
        r12 = false;
        goto L41
    L24:
        if (r15.f16171d.isEmpty() == true) goto L27;
        boolean r04 = true;
    L38:
        if (r04 == false) goto L40;
        this.f16247c.a(r15, null);
        goto L41
    L27:
        if (this.f16250f != null) goto L29;
    L31:
        boolean r33 = false;
    L33:
        if (r15.g == true) goto L37;
        if (r33 == true) goto L37;
        r04 = false;
    L37:
        r04 = r03.f16193b;
        goto L38
    L29:
        if ((!r3.f16173f.f13416a.isEmpty()) == (!r15.f16173f.f13416a.isEmpty())) goto L31;
        r33 = true;
        goto L33
    L5:
        if (r15.g == true) goto L8;
        r02 = false;
        goto L9
    }

    public final void c(F r15) {
        D5.b.B(!this.f16248d, "Trying to raise initial event for second time", new Object[0]);
        u r52 = r15.f16168a;
        ArrayList r8 = new ArrayList();
        C1970i r6 = r15.f16169b;
        Iterator r02 = r6.f17074b.iterator();
    L3:
        C1369d r22 = (C1369d) r02;
        if (((Iterator) r22.f13415b).hasNext() == false) goto L6;
        r8.add(new C1830f(EnumC1829e.f16186b, (C1972k) r22.next()));
        goto L3
    L6:
        F r03 = new F(r52, r6, new C1970i(AbstractC1968g.f17069a, new C1370e(Collections.emptyList(), new D(new M(r52.c()), 1))), r8, r15.f16172e, r15.f16173f, true, r15.f16174h, r15.f16175i);
        this.f16248d = true;
        this.f16247c.a(r03, null);
    }

    public final boolean d(F r6, int r7) {
        D5.b.B(!this.f16248d, "Determining whether to raise first event but already had first event.", new Object[0]);
        if (r6.f16172e == true) goto L6;
        return true;
    L6:
        if (a() == true) goto L8;
        return true;
    L8:
        boolean r32 = AbstractC1756i.c(r7, 3);
        if (this.f16246b.f16194c == false) goto L14;
        if (r32 == true) goto L14;
        D5.b.B(r6.f16172e, "Waiting for sync, but snapshot is not from cache", new Object[0]);
        return false;
    L14:
        if (r6.f16169b.f17073a.isEmpty() == true) goto L16;
        return true;
    L16:
        if (r6.f16175i == false) goto L18;
        return true;
    L18:
        if (AbstractC1756i.c(r7, 3) == false) goto L21;
        return true;
    L21:
        return false;
    }
}
