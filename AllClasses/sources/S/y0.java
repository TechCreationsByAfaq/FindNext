package S;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import r.C1609r;

/* loaded from: classes.dex */
public final class y0 implements Iterable, C5.a {

    /* renamed from: a, reason: collision with root package name */
    public int[] f6610a;

    /* renamed from: b, reason: collision with root package name */
    public int f6611b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f6612c;

    /* renamed from: d, reason: collision with root package name */
    public int f6613d;

    /* renamed from: e, reason: collision with root package name */
    public int f6614e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6615f;

    /* renamed from: l, reason: collision with root package name */
    public int f6616l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f6617m;

    /* renamed from: n, reason: collision with root package name */
    public HashMap f6618n;

    /* renamed from: o, reason: collision with root package name */
    public C1609r f6619o;

    public y0() {
        this.f6610a = new int[0];
        this.f6612c = new Object[0];
        this.f6617m = new ArrayList();
    }

    public final int c(C0462c r32) {
        if (this.f6615f == false) goto L5;
        C0464d.x("Use active SlotWriter to determine anchor location instead");
        throw null;
    L5:
        if (r32.a() == true) goto L7;
        C0464d.U("Anchor refers to a group that was removed");
        throw null;
    L7:
        return r32.f6411a;
    }

    public final void e() {
        this.f6618n = new HashMap();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new I(this, 0, this.f6611b);
    }

    public final x0 k() {
        if (this.f6615f == true) goto L7;
        this.f6614e++;
        return new x0(this);
    L7:
        throw new IllegalStateException("Cannot read while a writer is pending");
    }

    public final A0 l() {
        if (this.f6615f == false) goto L5;
        C0464d.x("Cannot start a writer when another writer is pending");
        throw null;
    L5:
        if (this.f6614e > 0) goto L8;
        this.f6615f = true;
        this.f6616l++;
        return new A0(this);
    L8:
        C0464d.x("Cannot start a writer when a reader is pending");
        throw null;
    }
}
