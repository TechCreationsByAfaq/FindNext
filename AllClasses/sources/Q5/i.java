package Q5;

import C.C0108j;
import L5.F;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5979a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5980b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5981c = null;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        f5979a = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_next$volatile");
        f5980b = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_prev$volatile");
        f5981c = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_removedRef$volatile");
    }

    public i() {
        this._next$volatile = this;
        this._prev$volatile = this;
    }

    public final boolean d(i r52, int r6) {
    L2:
        i r02 = e();
        AtomicReferenceFieldUpdater r12 = f5980b;
        if (r02 != null) goto L10;
        Object r03 = r12.get(this);
    L5:
        r02 = (i) r03;
        if (r02.h() == false) goto L10;
        r03 = r12.get(r02);
    L10:
        if ((r02 instanceof h) == true) goto L12;
        r12.set(r52, r02);
        AtomicReferenceFieldUpdater r13 = f5979a;
        r13.set(r52, this);
    L19:
        if (r13.compareAndSet(r02, this, r52) == true) goto L20;
        if (r13.get(r02) == this) goto L19;
    L20:
        r52.f(this);
        return true;
    L12:
        if ((((h) r02).f5978d & r6) == 0) goto L14;
    L16:
        return false;
    L14:
        if (r02.d(r52, r6) == false) goto L16;
        return true;
    }

    public final i e() {
    L2:
        AtomicReferenceFieldUpdater r02 = f5980b;
        i r12 = (i) r02.get(this);
        i r32 = r12;
    L3:
        i r42 = null;
    L4:
        AtomicReferenceFieldUpdater r52 = f5979a;
        Object r6 = r52.get(r32);
        if (r6 == this) goto L6;
        if (h() == true) goto L16;
        if ((r6 instanceof o) == true) goto L19;
        kotlin.jvm.internal.l.e(r6, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        r42 = r32;
        r32 = (i) r6;
        goto L4
    L19:
        if (r42 != null) goto L20;
        r32 = (i) r02.get(r32);
        goto L4
    L20:
        i r62 = ((o) r6).f5994a;
    L22:
        if (r52.compareAndSet(r42, r32, r62) == true) goto L23;
        if (r52.get(r42) == r32) goto L22;
    L23:
        r32 = r42;
        goto L3
    L16:
        return null;
    L6:
        if (r12 == r32) goto L7;
    L9:
        if (r02.compareAndSet(this, r12, r32) == true) goto L10;
        if (r02.get(this) == r12) goto L9;
    L10:
        return r32;
    L7:
        return r32;
    }

    public final void f(i r42) {
    L2:
        AtomicReferenceFieldUpdater r02 = f5980b;
        i r12 = (i) r02.get(r42);
        if (f5979a.get(this) != r42) goto L4;
    L6:
        if (r02.compareAndSet(r42, r12, this) == true) goto L8;
        if (r02.get(r42) == r12) goto L6;
    L8:
        if (h() == false) goto L18;
        r42.e();
        return;
    L18:
        return;
    }

    public final i g() {
        Object r02 = f5979a.get(this);
        if ((r02 instanceof o) == false) goto L5;
        o r12 = (o) r02;
    L6:
        if (r12 == null) goto L9;
        i r13 = r12.f5994a;
        if (r13 == null) goto L9;
        return r13;
    L9:
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (i) r02;
    L5:
        r12 = null;
        goto L6
    }

    public boolean h() {
        return f5979a.get(this) instanceof o;
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder();
        int r22 = 1;
        Class<F> r42 = F.class;
        String r6 = "classSimpleName";
        int r32 = 2;
        r02.append(new C0108j(r22, r32, r42, this, r6, "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"));
        r02.append('@');
        r02.append(F.n(this));
        return r02.toString();
    }
}
