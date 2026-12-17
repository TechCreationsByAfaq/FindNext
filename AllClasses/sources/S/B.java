package S;

import c0.AbstractC0771A;
import c0.AbstractC0782g;
import r.AbstractC1586D;

/* loaded from: classes.dex */
public final class B extends AbstractC0771A {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f6316h = null;

    /* renamed from: c, reason: collision with root package name */
    public int f6317c;

    /* renamed from: d, reason: collision with root package name */
    public int f6318d;

    /* renamed from: e, reason: collision with root package name */
    public r.w f6319e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6320f;
    public int g;

    static {
        f6316h = new Object();
    }

    public B() {
        r.w r02 = AbstractC1586D.f15001a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f6319e = r02;
        this.f6320f = f6316h;
    }

    @Override // c0.AbstractC0771A
    public final void a(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        B r23 = (B) r22;
        this.f6319e = r23.f6319e;
        this.f6320f = r23.f6320f;
        this.g = r23.g;
    }

    @Override // c0.AbstractC0771A
    public final AbstractC0771A b() {
        return new B();
    }

    public final boolean c(C r7, AbstractC0782g r8) {
        Object r02 = c0.m.f9689b;
        monitor-enter(r02);
        boolean r32 = true;
        if (this.f6317c != r8.d()) goto L12;
        if (this.f6318d != r8.h()) goto L12;
        boolean r12 = false;
    L13:
        monitor-exit(r02);
        if (this.f6320f == f6316h) goto L20;
        if (r12 == true) goto L18;
    L21:
        if (r32 == false) goto L30;
        if (r12 == false) goto L30;
        monitor-enter(r02);
        this.f6317c = r8.d();     // Catch: Throwable -> L27
        this.f6318d = r8.h();     // Catch: Throwable -> L27
        monitor-exit(r02);
    L27:
        th = move-exception;
        throw th;
    L30:
        return r32;
    L18:
        if (this.g == d(r7, r8)) goto L21;
    L20:
        r32 = false;
    L12:
        r12 = true;
    L10:
        th = move-exception;
        throw th;
    }

    public final int d(C r21, AbstractC0782g r22) {
        Object r12 = c0.m.f9689b;
        monitor-enter(r12);
        r.w r32 = this.f6319e;     // Catch: Throwable -> L64
        monitor-exit(r12);
        char r42 = 7;
        if (r32.f15081e == 0) goto L62;
        U.d r13 = C0464d.D();
        int r52 = r13.f6956c;
        int r6 = 1;
        if (r52 <= 0) goto L72;
        Object[] r8 = r13.f6954a;
        int r9 = 0;
    L12:
        ((C0486o) r8[r9]).b();
        r9 = r9 + 1;
        if (r9 < r52) goto L12;
    L72:
        Object[] r53 = r32.f15078b;     // Catch: Throwable -> L31
        int[] r82 = r32.f15079c;     // Catch: Throwable -> L31
        long[] r33 = r32.f15077a;     // Catch: Throwable -> L31
        int r92 = r33.length - 2;
        if (r92 < 0) goto L48;
        int r11 = 7;
        int r10 = 0;
    L17:
        long r122 = r33[r10];     // Catch: Throwable -> L31
        if (((((~r122) << r42) & r122) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L45;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r92)) >>> 31);     // Catch: Throwable -> L31
        int r43 = 0;
    L20:
        if (r43 >= r14) goto L41;
        if ((r122 & 255) >= 128) goto L39;
        int r16 = (r10 << 3) + r43;     // Catch: Throwable -> L31
        c0.y r7 = (c0.y) r53[r16];     // Catch: Throwable -> L31
        if (r82[r16] == r6) goto L27;
    L36:
        int r62 = 8;
    L40:
        r122 = r122 >> r62;
        r43 = r43 + 1;
        r15 = r62;
        r6 = 1;
        goto L20
    L27:
        if ((r7 instanceof C) == false) goto L33;
        C r72 = (C) r7;     // Catch: Throwable -> L31
        int r23 = 0;
        AbstractC0771A r63 = r72.f((B) c0.m.j(r72.f6324d, r22), r22, false, r72.f6322b);     // Catch: Throwable -> L37
    L34:
        r11 = (((r11 * 31) + System.identityHashCode(r63)) * 31) + r63.f9634a;
    L37:
        th = th;
    L55:
        int r34 = r13.f6956c;
        if (r34 <= 0) goto L61;
        Object[] r17 = r13.f6954a;
        int r73 = r23;
    L58:
        ((C0486o) r17[r73]).a();
        r73 = r73 + 1;
        if (r73 < r34) goto L58;
    L61:
        throw th;
    L33:
        r23 = 0;
        r63 = c0.m.j(r7.c(), r22);     // Catch: Throwable -> L37
        goto L34
    L39:
        r62 = r15;
        goto L40
    L41:
        int r24 = 0;
        if (r14 != r15) goto L44;
    L46:
        if (r10 == r92) goto L44;
        r10 = r10 + 1;
        r42 = 7;
        r6 = 1;
    L44:
        int r44 = r11;
    L49:
        int r02 = r13.f6956c;
        if (r02 <= 0) goto L84;
        Object[] r18 = r13.f6954a;
        int r74 = r24;
    L52:
        ((C0486o) r18[r74]).a();
        r74 = r74 + 1;
        if (r74 < r02) goto L52;
        return r44;
    L84:
        return r44;
    L45:
        r24 = 0;
        goto L46
    L48:
        r24 = 0;
        r44 = 7;
    L31:
        th = th;
        r23 = 0;
        goto L55
    L62:
        return 7;
    L64:
        th = move-exception;
        throw th;
    }
}
