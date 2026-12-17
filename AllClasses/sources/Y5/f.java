package Y5;

import java.io.Closeable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class f implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public g f7547a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7548b;

    /* renamed from: c, reason: collision with root package name */
    public u f7549c;

    /* renamed from: d, reason: collision with root package name */
    public long f7550d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f7551e;

    /* renamed from: f, reason: collision with root package name */
    public int f7552f;

    /* renamed from: l, reason: collision with root package name */
    public int f7553l;

    public f() {
        this.f7550d = -1;
        this.f7552f = -1;
        this.f7553l = -1;
    }

    public final void b(long r16) {
        g r32 = this.f7547a;
        if (r32 == null) goto L33;
        if (this.f7548b == false) goto L31;
        long r42 = r32.f7555b;
        long r7 = 0;
        if (r16 <= r42) goto L9;
        if (r16 <= r42) goto L28;
        long r9 = r16 - r42;
        int r6 = 1;
        boolean r11 = true;
    L23:
        if (r9 <= r7) goto L28;
        u r12 = r32.D(r6);
        int r13 = (int) Math.min(r9, 8192 - r12.f7585c);
        int r14 = r12.f7585c + r13;
        r12.f7585c = r14;
        r9 = r9 - r13;
        if (r11 == false) goto L27;
        this.f7549c = r12;
        this.f7550d = r42;
        this.f7551e = r12.f7583a;
        this.f7552f = r14 - r13;
        this.f7553l = r14;
        r11 = false;
    L27:
        r6 = 1;
        r7 = 0;
    L28:
        r32.f7555b = r16;
        return;
    L9:
        if (r16 < 0) goto L19;
        long r43 = r42 - r16;
    L12:
        if (r43 <= 0) goto L17;
        u r62 = r32.f7554a;
        kotlin.jvm.internal.l.d(r62);
        u r63 = r62.g;
        kotlin.jvm.internal.l.d(r63);
        int r92 = r63.f7585c;
        long r10 = r92 - r63.f7584b;
        if (r10 > r43) goto L16;
        r32.f7554a = r63.a();
        v.a(r63);
        r43 = r43 - r10;
        goto L12
    L16:
        r63.f7585c = r92 - ((int) r43);
    L17:
        this.f7549c = null;
        this.f7550d = r16;
        this.f7551e = null;
        this.f7552f = -1;
        this.f7553l = -1;
        goto L28
    L19:
        throw new IllegalArgumentException(S0.r.p("newSize < 0: ", r16).toString());
    L31:
        throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
    L33:
        throw new IllegalStateException("not attached to a buffer");
    }

    public final int c(long r18) {
        g r32 = this.f7547a;
        if (r32 == null) goto L41;
        if (r18 < (-1)) goto L39;
        long r52 = r32.f7555b;
        if (r18 > r52) goto L39;
        if (r18 == (-1)) goto L36;
        if (r18 == r52) goto L36;
        u r42 = r32.f7554a;
        u r7 = this.f7549c;
        long r8 = 0;
        if (r7 == null) goto L17;
        long r10 = this.f7550d - (this.f7552f - r7.f7584b);
        if (r10 <= r18) goto L16;
        r52 = r10;
        r7 = r42;
        r42 = r7;
    L19:
        if ((r52 - r18) <= (r18 - r8)) goto L24;
    L20:
        kotlin.jvm.internal.l.d(r7);
        long r43 = (r7.f7585c - r7.f7584b) + r8;
        if (r18 < r43) goto L28;
        r7 = r7.f7588f;
        r8 = r43;
    L28:
        if (this.f7548b == false) goto L35;
        kotlin.jvm.internal.l.d(r7);
        if (r7.f7586d == false) goto L35;
        byte[] r53 = r7.f7583a;
        byte[] r11 = Arrays.copyOf(r53, r53.length);
        kotlin.jvm.internal.l.f(r11, "copyOf(this, size)");
        u r44 = new u(r11, r7.f7584b, r7.f7585c, false, true);
        if (r32.f7554a != r7) goto L34;
        r32.f7554a = r44;
    L34:
        r7.b(r44);
        u r33 = r44.g;
        kotlin.jvm.internal.l.d(r33);
        r33.a();
        r7 = r44;
    L35:
        this.f7549c = r7;
        this.f7550d = r18;
        kotlin.jvm.internal.l.d(r7);
        this.f7551e = r7.f7583a;
        int r34 = r7.f7584b + ((int) (r18 - r8));
        this.f7552f = r34;
        int r12 = r7.f7585c;
        this.f7553l = r12;
        return r12 - r34;
    L24:
        if (r52 <= r18) goto L26;
        kotlin.jvm.internal.l.d(r42);
        r42 = r42.g;
        kotlin.jvm.internal.l.d(r42);
        r52 = r52 - (r42.f7585c - r42.f7584b);
        goto L24
    L26:
        r7 = r42;
        r8 = r52;
        goto L28
    L16:
        r8 = r10;
        goto L19
    L17:
        r7 = r42;
    L36:
        this.f7549c = null;
        this.f7550d = r18;
        this.f7551e = null;
        this.f7552f = -1;
        this.f7553l = -1;
        return -1;
    L39:
        throw new ArrayIndexOutOfBoundsException("offset=" + r18 + " > size=" + r32.f7555b);
    L41:
        throw new IllegalStateException("not attached to a buffer");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f7547a == null) goto L7;
        this.f7547a = null;
        this.f7549c = null;
        this.f7550d = -1;
        this.f7551e = null;
        this.f7552f = -1;
        this.f7553l = -1;
        return;
    L7:
        throw new IllegalStateException("not attached to a buffer");
    }
}
