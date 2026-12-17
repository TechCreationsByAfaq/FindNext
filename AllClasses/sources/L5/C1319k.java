package l5;

import c5.C0824l;
import c5.p0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: l5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1319k {

    /* renamed from: a, reason: collision with root package name */
    public C1323o f13211a;

    /* renamed from: b, reason: collision with root package name */
    public volatile p0 f13212b;

    /* renamed from: c, reason: collision with root package name */
    public p0 f13213c;

    /* renamed from: d, reason: collision with root package name */
    public Long f13214d;

    /* renamed from: e, reason: collision with root package name */
    public int f13215e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f13216f;

    public C1319k(C1323o r32) {
        this.f13212b = new p0(18);
        this.f13213c = new p0(18);
        this.f13216f = new HashSet();
        this.f13211a = r32;
    }

    public final void a(C1327s r52) {
        if (d() == false) goto L8;
        if (r52.f13238c == true) goto L8;
        r52.r();
    L14:
        r52.f13237b = this;
        this.f13216f.add(r52);
        return;
    L8:
        if (d() == true) goto L14;
        if (r52.f13238c == false) goto L14;
        r52.f13238c = false;
        C0824l r12 = r52.f13239d;
        if (r12 == null) goto L14;
        r52.f13240e.a(r12);
        r52.f13241f.n(2, "Subchannel unejected: {0}", new Object[]{r52});
        goto L14
    }

    public final void b(long r12) {
        this.f13214d = Long.valueOf(r12);
        this.f13215e++;
        Iterator r13 = this.f13216f.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        ((C1327s) r13.next()).r();
        goto L4
    }

    public final long c() {
        long r02 = ((AtomicLong) this.f13213c.f10032b).get();
        return ((AtomicLong) this.f13213c.f10033c).get() + r02;
    }

    public final boolean d() {
        if (this.f13214d == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void e() {
        if (this.f13214d == null) goto L5;
        boolean r12 = true;
    L6:
        v0.c.z("not currently ejected", r12);
        this.f13214d = null;
        Iterator r13 = this.f13216f.iterator();
    L8:
        if (r13.hasNext() == false) goto L12;
        C1327s r32 = (C1327s) r13.next();
        r32.f13238c = false;
        C0824l r42 = r32.f13239d;
        if (r42 == null) goto L8;
        r32.f13240e.a(r42);
        r32.f13241f.n(2, "Subchannel unejected: {0}", new Object[]{r32});
        goto L8
    L12:
        return;
    L5:
        r12 = false;
        goto L6
    }

    public final String toString() {
        return "AddressTracker{subchannels=" + this.f13216f + '}';
    }
}
