package Q5;

import C.y;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5984e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5985f = null;
    public static final y g = null;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f5986a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5987b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5988c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f5989d;

    static {
        f5984e = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next$volatile");
        f5985f = AtomicLongFieldUpdater.newUpdater(l.class, "_state$volatile");
        g = new y("REMOVE_FROZEN", 7);
    }

    public l(int r32, boolean r42) {
        this.f5986a = r32;
        this.f5987b = r42;
        int r43 = r32 - 1;
        this.f5988c = r43;
        this.f5989d = new AtomicReferenceArray(r32);
        if (r43 > 1073741823) goto L10;
        if ((r32 & r43) != 0) goto L8;
        return;
    L8:
        throw new IllegalStateException("Check failed.");
    L10:
        throw new IllegalStateException("Check failed.");
    }

    public final int a(Runnable r14) {
    L2:
        AtomicLongFieldUpdater r6 = f5985f;
        long r22 = r6.get(this);
        if ((3458764513820540928L & r22) != 0) goto L5;
        int r02 = (int) (1073741823 & r22);
        int r10 = (int) ((1152921503533105152L & r22) >> 30);
        int r11 = this.f5988c;
        if (((r10 + 2) & r11) == (r02 & r11)) goto L10;
        AtomicReferenceArray r12 = this.f5989d;
        if (this.f5987b == true) goto L21;
        if (r12.get(r10 & r11) == null) goto L21;
        int r32 = this.f5986a;
        if (r32 < 1024) goto L19;
        if (((r10 - r02) & 1073741823) <= (r32 >> 1)) goto L2;
    L19:
        return 1;
    L21:
        if (r6.compareAndSet(this, r22, ((-1152921503533105153L) & r22) | (((r10 + 1) & 1073741823) << 30)) == false) goto L2;
        r12.set(r10 & r11, r14);
        l r03 = this;
    L24:
        if ((r6.get(r03) & 1152921504606846976L) == 0) goto L32;
        r03 = r03.c();
        AtomicReferenceArray r13 = r03.f5989d;
        int r23 = r03.f5988c & r10;
        Object r33 = r13.get(r23);
        if ((r33 instanceof k) == true) goto L28;
    L30:
        r03 = null;
    L31:
        if (r03 != null) goto L24;
        return 0;
    L28:
        if (((k) r33).f5983a != r10) goto L30;
        r13.set(r23, r14);
        goto L31
    L32:
        return 0;
    L10:
        return 1;
    L5:
        if ((r22 & 2305843009213693952L) == 0) goto L50;
        return 2;
    L50:
        return 1;
    }

    public final boolean b() {
    L2:
        AtomicLongFieldUpdater r02 = f5985f;
        long r22 = r02.get(this);
        if ((r22 & 2305843009213693952L) != 0) goto L4;
        if ((1152921504606846976L & r22) != 0) goto L7;
        if (r02.compareAndSet(this, r22, 2305843009213693952L | r22) == false) goto L2;
        return true;
    L7:
        return false;
    L4:
        return true;
    }

    public final l c() {
    L2:
        AtomicLongFieldUpdater r6 = f5985f;
        long r22 = r6.get(this);
        if ((r22 & 1152921504606846976L) != 0) goto L8;
        long r7 = r22 | 1152921504606846976L;
        if (r6.compareAndSet(this, r22, r7) == false) goto L2;
        r22 = r7;
    L8:
        AtomicReferenceFieldUpdater r02 = f5984e;
        l r12 = (l) r02.get(this);
        if (r12 != null) goto L10;
        l r13 = new l(this.f5986a * 2, this.f5987b);
        int r42 = (int) (1073741823 & r22);
        int r52 = (int) ((1152921503533105152L & r22) >> 30);
    L12:
        int r72 = this.f5988c;
        int r8 = r42 & r72;
        if (r8 == (r72 & r52)) goto L18;
        Object r73 = this.f5989d.get(r8);
        if (r73 != null) goto L17;
        r73 = new k(r42);
    L17:
        r13.f5989d.set(r13.f5988c & r42, r73);
        r42 = r42 + 1;
        goto L12
    L18:
        r6.set(r13, (-1152921504606846977L) & r22);
    L20:
        if (r02.compareAndSet(this, null, r13) == true) goto L8;
        if (r02.get(this) == null) goto L20;
    L10:
        return r12;
    }

    public final Object d() {
    L3:
        AtomicLongFieldUpdater r02 = f5985f;
        long r22 = r02.get(this);
        if ((r22 & 1152921504606846976L) != 0) goto L6;
        int r12 = (int) (r22 & 1073741823);
        int r52 = this.f5988c;
        int r13 = r12 & r52;
        if ((((int) ((1152921503533105152L & r22) >> 30)) & r52) == r13) goto L9;
        AtomicReferenceArray r15 = this.f5989d;
        Object r42 = r15.get(r13);
        boolean r53 = this.f5987b;
        if (r42 == null) goto L12;
        if ((r42 instanceof k) == true) goto L16;
        long r9 = (r12 + 1) & 1073741823;
        if (r02.compareAndSet(this, r22, (r22 & (-1073741824)) | r9) == true) goto L19;
        if (r53 == false) goto L3;
        l r03 = this;
    L23:
        AtomicLongFieldUpdater r14 = f5985f;
        long r24 = r14.get(r03);
        int r23 = (int) (r24 & 1073741823);
        if ((r24 & 1152921504606846976L) != 0) goto L25;
        if (r14.compareAndSet(r03, r24, (r24 & (-1073741824)) | r9) == false) goto L23;
        r03.f5989d.set(r03.f5988c & r23, null);
        r03 = null;
    L29:
        if (r03 != null) goto L23;
        return r42;
    L25:
        r03 = r03.c();
        goto L29
    L19:
        r15.set(r13, null);
        return r42;
    L16:
        return null;
    L12:
        if (r53 == false) goto L3;
        return null;
    L9:
        return null;
    L6:
        return g;
    }
}
