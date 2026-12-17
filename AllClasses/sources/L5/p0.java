package L5;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class p0 implements InterfaceC0296g0 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3629b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3630c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3631d = null;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final x0 f3632a;

    static {
        f3629b = AtomicIntegerFieldUpdater.newUpdater(p0.class, "_isCompleting$volatile");
        f3630c = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_rootCause$volatile");
        f3631d = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "_exceptionsHolder$volatile");
    }

    public p0(x0 r12, Throwable r22) {
        this.f3632a = r12;
        this._isCompleting$volatile = 0;
        this._rootCause$volatile = r22;
    }

    public final void a(Throwable r52) {
        Throwable r02 = b();
        if (r02 != null) goto L6;
        f3630c.set(this, r52);
        return;
    L6:
        if (r52 != r02) goto L8;
        return;
    L8:
        AtomicReferenceFieldUpdater r03 = f3631d;
        Object r12 = r03.get(this);
        if (r12 != null) goto L12;
        r03.set(this, r52);
        return;
    L12:
        if ((r12 instanceof Throwable) == false) goto L17;
        if (r52 != r12) goto L15;
        return;
    L15:
        ArrayList r22 = new ArrayList(4);
        r22.add(r12);
        r22.add(r52);
        r03.set(this, r22);
        return;
    L17:
        if ((r12 instanceof ArrayList) == false) goto L21;
        ((ArrayList) r12).add(r52);
        return;
    L21:
        throw new IllegalStateException(("State is " + r12).toString());
    }

    public final Throwable b() {
        return (Throwable) f3630c.get(this);
    }

    @Override // L5.InterfaceC0296g0
    public final x0 c() {
        return this.f3632a;
    }

    public final boolean d() {
        if (b() == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final ArrayList e(Throwable r52) {
        AtomicReferenceFieldUpdater r02 = f3631d;
        Object r12 = r02.get(this);
        if (r12 != null) goto L6;
        ArrayList r13 = new ArrayList(4);
    L11:
        Throwable r22 = b();
        if (r22 == null) goto L14;
        r13.add(0, r22);
    L14:
        if (r52 != null) goto L16;
    L18:
        r02.set(this, F.f3547h);
        return r13;
    L16:
        if (r52.equals(r22) == true) goto L18;
        r13.add(r52);
        goto L18
    L6:
        if ((r12 instanceof Throwable) == false) goto L9;
        ArrayList r32 = new ArrayList(4);
        r32.add(r12);
        r13 = r32;
        goto L11
    L9:
        if ((r12 instanceof ArrayList) == false) goto L21;
        r13 = (ArrayList) r12;
        goto L11
    L21:
        throw new IllegalStateException(("State is " + r12).toString());
    }

    @Override // L5.InterfaceC0296g0
    public final boolean isActive() {
        if (b() != null) goto L5;
        return true;
    L5:
        return false;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Finishing[cancelling=");
        r02.append(d());
        r02.append(", completing=");
        boolean r22 = true;
        if (f3629b.get(this) == 1) goto L6;
        r22 = false;
    L6:
        r02.append(r22);
        r02.append(", rootCause=");
        r02.append(b());
        r02.append(", exceptions=");
        r02.append(f3631d.get(this));
        r02.append(", list=");
        r02.append(this.f3632a);
        r02.append(']');
        return r02.toString();
    }
}
