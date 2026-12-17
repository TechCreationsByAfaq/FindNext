package e5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class I1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11300a;

    /* renamed from: b, reason: collision with root package name */
    public final List f11301b;

    /* renamed from: c, reason: collision with root package name */
    public final Collection f11302c;

    /* renamed from: d, reason: collision with root package name */
    public final Collection f11303d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11304e;

    /* renamed from: f, reason: collision with root package name */
    public final L1 f11305f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f11306h;

    public I1(List r22, Collection r32, Collection r42, L1 r52, boolean r6, boolean r7, boolean r8, int r9) {
        this.f11301b = r22;
        v0.c.t(r32, "drainedSubstreams");
        this.f11302c = r32;
        this.f11305f = r52;
        this.f11303d = r42;
        this.g = r6;
        this.f11300a = r7;
        this.f11306h = r8;
        this.f11304e = r9;
        boolean r43 = false;
        if (r7 == false) goto L7;
        if (r22 == null) goto L7;
        boolean r23 = false;
    L8:
        v0.c.z("passThrough should imply buffer is null", r23);
        if (r7 == false) goto L13;
        if (r52 != null) goto L13;
        boolean r24 = false;
    L14:
        v0.c.z("passThrough should imply winningSubstream != null", r24);
        if (r7 == true) goto L17;
    L26:
        boolean r25 = true;
    L27:
        v0.c.z("passThrough should imply winningSubstream is drained", r25);
        if (r6 == false) goto L30;
        if (r52 != null) goto L30;
    L31:
        v0.c.z("cancelled should imply committed", r43);
        return;
    L30:
        r43 = true;
        goto L31
    L17:
        if (r32.size() != 1) goto L21;
        if (r32.contains(r52) == true) goto L26;
    L21:
        if (r32.size() == 0) goto L23;
    L25:
        r25 = false;
        goto L27
    L23:
        if (r52.f11335b == false) goto L25;
    L13:
        r24 = true;
    L7:
        r23 = true;
        goto L8
    }

    public final I1 a(L1 r12) {
        v0.c.z("hedging frozen", !this.f11306h);
        if (this.f11305f != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("already committed", r02);
        Collection r03 = this.f11303d;
        if (r03 != null) goto L10;
        Collection r122 = Collections.singleton(r12);
    L9:
        Collection r52 = r122;
        int r10 = this.f11304e + 1;
        return new I1(this.f11301b, this.f11302c, r52, this.f11305f, this.g, this.f11300a, this.f11306h, r10);
    L10:
        ArrayList r22 = new ArrayList(r03);
        r22.add(r12);
        r122 = Collections.unmodifiableCollection(r22);
        goto L9
    L5:
        r02 = false;
        goto L6
    }

    public final I1 b(L1 r12) {
        ArrayList r02 = new ArrayList(this.f11303d);
        r02.remove(r12);
        Collection r52 = Collections.unmodifiableCollection(r02);
        boolean r7 = this.g;
        boolean r8 = this.f11300a;
        return new I1(this.f11301b, this.f11302c, r52, this.f11305f, r7, r8, this.f11306h, this.f11304e);
    }

    public final I1 c(L1 r12, L1 r13) {
        ArrayList r02 = new ArrayList(this.f11303d);
        r02.remove(r12);
        r02.add(r13);
        Collection r52 = Collections.unmodifiableCollection(r02);
        boolean r7 = this.g;
        boolean r8 = this.f11300a;
        return new I1(this.f11301b, this.f11302c, r52, this.f11305f, r7, r8, this.f11306h, this.f11304e);
    }

    public final I1 d(L1 r12) {
        r12.f11335b = true;
        Collection r02 = this.f11302c;
        if (r02.contains(r12) == false) goto L6;
        ArrayList r13 = new ArrayList(r02);
        r13.remove(r12);
        Collection r42 = Collections.unmodifiableCollection(r13);
        boolean r7 = this.g;
        boolean r8 = this.f11300a;
        return new I1(this.f11301b, r42, this.f11303d, this.f11305f, r7, r8, this.f11306h, this.f11304e);
    L6:
        return this;
    }

    public final I1 e(L1 r13) {
        boolean r12 = true;
        v0.c.z("Already passThrough", !this.f11300a);
        boolean r02 = r13.f11335b;
        Collection r22 = this.f11302c;
        if (r02 == false) goto L6;
    L4:
        Collection r52 = r22;
        L1 r23 = this.f11305f;
        if (r23 == null) goto L12;
        boolean r9 = true;
    L13:
        if (r9 == false) goto L19;
        if (r23 == r13) goto L17;
        r12 = false;
    L17:
        v0.c.z("Another RPC attempt has already committed", r12);
        List r132 = null;
    L21:
        return new I1(r132, r52, this.f11303d, this.f11305f, this.g, r9, this.f11306h, this.f11304e);
    L19:
        r132 = this.f11301b;
        goto L21
    L12:
        r9 = false;
        goto L13
    L6:
        if (r22.isEmpty() == false) goto L8;
        r22 = Collections.singletonList(r13);
        goto L4
    L8:
        ArrayList r03 = new ArrayList(r22);
        r03.add(r13);
        r22 = Collections.unmodifiableCollection(r03);
        goto L4
    }
}
