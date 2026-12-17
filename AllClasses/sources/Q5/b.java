package Q5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5961a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5962b = null;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        f5961a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_next$volatile");
        f5962b = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_prev$volatile");
    }

    public b(r r12) {
        this._prev$volatile = r12;
    }

    public final void b() {
        f5962b.set(this, null);
    }

    public final b c() {
        Object r02 = f5961a.get(this);
        if (r02 != a.f5955a) goto L7;
        return null;
    L7:
        return (b) r02;
    }

    public abstract boolean d();

    public final void e() {
        if (c() != null) goto L5;
        return;
    L5:
        AtomicReferenceFieldUpdater r02 = f5962b;
        b r12 = (b) r02.get(this);
    L6:
        if (r12 == null) goto L10;
        if (r12.d() == false) goto L10;
        r12 = (b) r02.get(r12);
    L10:
        b r22 = c();
        kotlin.jvm.internal.l.d(r22);
    L12:
        if (r22.d() == false) goto L17;
        b r32 = r22.c();
        if (r32 == null) goto L17;
        r22 = r32;
    L17:
        Object r33 = r02.get(r22);
        if (((b) r33) != null) goto L20;
        b r42 = null;
    L22:
        if (r02.compareAndSet(r22, r33, r42) == true) goto L23;
        if (r02.get(r22) == r33) goto L22;
    L23:
        if (r12 == null) goto L26;
        f5961a.set(r12, r22);
    L26:
        if (r22.d() == false) goto L29;
        if (r22.c() != null) goto L5;
    L29:
        if (r12 == null) goto L32;
        if (r12.d() == true) goto L5;
        return;
    L32:
        return;
    L20:
        r42 = r12;
        goto L22
    }
}
