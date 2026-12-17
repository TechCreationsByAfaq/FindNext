package O5;

import L5.C0309n;
import L5.InterfaceC0302j0;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class S extends P5.b implements A, InterfaceC0382h, P5.q {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4677f = null;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: e, reason: collision with root package name */
    public int f4678e;

    static {
        f4677f = AtomicReferenceFieldUpdater.newUpdater(S.class, Object.class, "_state$volatile");
    }

    public S(Object r12) {
        this._state$volatile = r12;
    }

    @Override // O5.InterfaceC0383i
    public final Object b(Object r12, InterfaceC1690d r22) {
        g(r12);
        return C1514n.f14137a;
    }

    @Override // P5.b
    public final P5.d c() {
        return new T();
    }

    @Override // P5.b
    public final P5.d[] d() {
        return new T[2];
    }

    public final void g(Object r22) {
        if (r22 != null) goto L4;
        r22 = P5.c.f5608b;
    L4:
        h(null, r22);
    }

    @Override // O5.P
    public final Object getValue() {
        C.y r02 = P5.c.f5608b;
        Object r12 = f4677f.get(this);
        if (r12 != r02) goto L6;
        return null;
    L6:
        return r12;
    }

    public final boolean h(Object r10, Object r11) {
        monitor-enter(this);
        AtomicReferenceFieldUpdater r02 = f4677f;     // Catch: Throwable -> L9
        Object r12 = r02.get(this);     // Catch: Throwable -> L9
        if (r10 == null) goto L13;
        if (kotlin.jvm.internal.l.c(r12, r10) == true) goto L13;
        monitor-exit(this);
        return false;
    L13:
        if (kotlin.jvm.internal.l.c(r12, r11) == false) goto L16;
        monitor-exit(this);
        return true;
    L16:
        r02.set(this, r11);     // Catch: Throwable -> L9
        int r102 = this.f4678e;     // Catch: Throwable -> L9
        if ((r102 & 1) != 0) goto L62;
        int r103 = r102 + 1;     // Catch: Throwable -> L9
        this.f4678e = r103;     // Catch: Throwable -> L9
        P5.d[] r112 = this.f5603a;     // Catch: Throwable -> L9
        monitor-exit(this);
    L20:
        T[] r113 = (T[]) r112;
        if (r113 == null) goto L48;
        int r03 = r113.length;
        int r32 = 0;
    L23:
        if (r32 >= r03) goto L48;
        T r42 = r113[r32];
        if (r42 == null) goto L47;
        AtomicReference r43 = r42.f4679a;
    L27:
        Object r52 = r43.get();
        if (r52 == null) goto L47;
        C.y r6 = H.f4650c;
        if (r52 == r6) goto L47;
        C.y r7 = H.f4649b;
        if (r52 == r7) goto L36;
    L42:
        if (r43.compareAndSet(r52, r7) == true) goto L43;
        if (r43.get() == r52) goto L42;
    L43:
        ((C0309n) r52).resumeWith(C1514n.f14137a);
    L36:
        if (r43.compareAndSet(r52, r6) == true) goto L47;
        if (r43.get() == r52) goto L36;
    L47:
        r32 = r32 + 1;
    L48:
        monitor-enter(this);
        int r114 = this.f4678e;     // Catch: Throwable -> L54
        if (r114 == r103) goto L51;
        P5.d[] r104 = this.f5603a;     // Catch: Throwable -> L54
        monitor-exit(this);
        r112 = r104;
        r103 = r114;
        goto L20
    L51:
        this.f4678e = r103 + 1;     // Catch: Throwable -> L54
        monitor-exit(this);
        return true;
    L54:
        th = move-exception;
        throw th;
    L62:
        this.f4678e = r102 + 2;     // Catch: Throwable -> L9
        monitor-exit(this);
        return true;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // P5.q
    public final InterfaceC0382h j(InterfaceC1696j r22, int r32, N5.a r42) {
        if (r32 < 0) goto L7;
        if (r32 >= 2) goto L7;
    L9:
        if (r42 != N5.a.f4296b) goto L12;
        return this;
    L12:
        return H.m(this, r22, r32, r42);
    L7:
        if (r32 != (-2)) goto L12;
        goto L9
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00c3 -> B:28:0x007d). Please report as a decompilation issue!!! */
    @Override // O5.InterfaceC0382h
    public final Object k(InterfaceC0383i r17, InterfaceC1690d r18) {
        if ((r18 instanceof Q) == false) goto L7;
        Q r12 = (Q) r18;
        int r22 = r12.f4676m;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r12.f4676m = r22 - Integer.MIN_VALUE;
        S r23 = this;
    L8:
        Object r02 = r12.f4674f;
        EnumC1740a r32 = EnumC1740a.f15587a;
        int r42 = r12.f4676m;
        if (r42 == 0) goto L26;
        if (r42 == 1) goto L23;
        if (r42 == 2) goto L20;
        if (r42 != 3) goto L19;
        Object r43 = r12.f4673e;
        InterfaceC0302j0 r9 = r12.f4672d;
        T r10 = r12.f4671c;
        InterfaceC0383i r11 = r12.f4670b;
        S r122 = r12.f4669a;
        K2.h.R(r02);     // Catch: Throwable -> L16
        Object r03 = r43;
    L28:
        Object r44 = f4677f.get(r122);     // Catch: Throwable -> L16
        if (r9 != null) goto L31;
    L35:
        if (r03 == null) goto L39;
        if (r03.equals(r44) == false) goto L39;
    L46:
        AtomicReference r45 = r10.f4679a;     // Catch: Throwable -> L16
        C.y r13 = H.f4649b;     // Catch: Throwable -> L16
        Object r46 = r45.getAndSet(r13);     // Catch: Throwable -> L16
        kotlin.jvm.internal.l.d(r46);     // Catch: Throwable -> L16
        if (r46 == H.f4650c) goto L28;
        r12.f4669a = r122;     // Catch: Throwable -> L16
        r12.f4670b = r11;     // Catch: Throwable -> L16
        r12.f4671c = r10;     // Catch: Throwable -> L16
        r12.f4672d = r9;     // Catch: Throwable -> L16
        r12.f4673e = r03;     // Catch: Throwable -> L16
        r12.f4676m = 3;     // Catch: Throwable -> L16
        C0309n r47 = new C0309n(1, AbstractC1693g.H(r12));     // Catch: Throwable -> L16
        r47.s();     // Catch: Throwable -> L16
        AtomicReference r14 = r10.f4679a;     // Catch: Throwable -> L16
    L50:
        boolean r15 = r14.compareAndSet(r13, r47);     // Catch: Throwable -> L16
        C1514n r52 = C1514n.f14137a;     // Catch: Throwable -> L16
        if (r15 == true) goto L56;
        if (r14.get() == r13) goto L50;
        r47.resumeWith(r52);     // Catch: Throwable -> L16
    L56:
        Object r48 = r47.r();     // Catch: Throwable -> L16
        if (r48 != EnumC1740a.f15587a) goto L59;
        if (r52 != r32) goto L28;
        goto L28
    L59:
        if (r48 != r32) goto L28;
        return r32;
    L39:
        if (r44 != P5.c.f5608b) goto L41;
        Object r04 = null;
    L42:
        r12.f4669a = r122;     // Catch: Throwable -> L16
        r12.f4670b = r11;     // Catch: Throwable -> L16
        r12.f4671c = r10;     // Catch: Throwable -> L16
        r12.f4672d = r9;     // Catch: Throwable -> L16
        r12.f4673e = r44;     // Catch: Throwable -> L16
        r12.f4676m = 2;     // Catch: Throwable -> L16
        if (r11.b(r04, r12) != r32) goto L45;
        return r32;
    L45:
        r03 = r44;
        goto L46
    L41:
        r04 = r44;
        goto L42
    L31:
        if (r9.isActive() == true) goto L35;
        throw r9.getCancellationException();     // Catch: Throwable -> L16
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        r44 = r12.f4673e;
        r9 = r12.f4672d;
        r10 = r12.f4671c;
        r11 = r12.f4670b;
        r122 = r12.f4669a;
        K2.h.R(r02);     // Catch: Throwable -> L16
        goto L45
    L23:
        r10 = r12.f4671c;
        InterfaceC0383i r49 = r12.f4670b;
        r122 = r12.f4669a;
        K2.h.R(r02);     // Catch: Throwable -> L16
    L27:
        r9 = (InterfaceC0302j0) r12.getContext().get(L5.A.f3530b);     // Catch: Throwable -> L16
        r11 = r49;
        r03 = null;
        goto L28
    L26:
        K2.h.R(r02);
        r49 = r17;
        r10 = (T) a();
        r122 = r23;
    L16:
        th = move-exception;
        r122.e(r10);
        throw th;
    L7:
        r23 = this;
        r12 = new Q(r23, r18);
        goto L8
    }

    @Override // O5.z
    public final void l() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // O5.z
    public final boolean n(Object r22) {
        h(null, r22);
        return true;
    }
}
