package h5;

import A.AbstractC0028w;
import Y5.s;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class i implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final s f12289a;

    /* renamed from: b, reason: collision with root package name */
    public final Y5.g f12290b;

    /* renamed from: c, reason: collision with root package name */
    public final C1147d f12291c;

    /* renamed from: d, reason: collision with root package name */
    public int f12292d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12293e;

    public i(s r22) {
        this.f12289a = r22;
        Y5.g r23 = new Y5.g();
        this.f12290b = r23;
        this.f12291c = new C1147d(r23);
        this.f12292d = 16384;
    }

    public final void b(int r32, int r42, byte r52, byte r6) {
        Logger r02 = j.f12294a;
        if (r02.isLoggable(Level.FINE) == false) goto L5;
        r02.fine(AbstractC1150g.a(false, r32, r42, r52, r6));
    L5:
        int r03 = this.f12292d;
        if (r42 <= r03) goto L8;
        Locale r53 = Locale.US;
        throw new IllegalArgumentException(AbstractC0028w.n("FRAME_SIZE_ERROR length > ", r03, r42, ": "));
    L8:
        if ((Integer.MIN_VALUE & r32) != 0) goto L11;
        s r12 = this.f12289a;
        r12.e((r42 >>> 16) & 255);
        r12.e((r42 >>> 8) & 255);
        r12.e(r42 & 255);
        r12.e(r52 & 255);
        r12.e(r6 & 255);
        r12.f(r32 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        return;
    L11:
        Locale r54 = Locale.US;
        throw new IllegalArgumentException(f5.f.q(r32, "reserved bit set: "));
    }

    public final void c(boolean r18, int r19, ArrayList r20) {
        if (this.f12293e == true) goto L63;
        C1147d r22 = this.f12291c;
        int r32 = r20.size();
        int r52 = 0;
    L6:
        if (r52 >= r32) goto L45;
        C1145b r8 = (C1145b) r20.get(r52);
        Y5.j r9 = r8.f12259a.j();
        Integer r10 = (Integer) AbstractC1148e.f12276c.get(r9);
        Y5.j r12 = r8.f12260b;
        if (r10 == null) goto L20;
        int r102 = r10.intValue();
        int r13 = r102 + 1;
        if (r13 >= 2) goto L12;
    L19:
        int r103 = r13;
        r13 = -1;
    L21:
        if (r13 != (-1)) goto L33;
        int r14 = r22.f12272d + 1;
    L23:
        C1145b[] r6 = r22.f12270b;
        if (r14 >= r6.length) goto L33;
        if (r6[r14].f12259a.equals(r9) == false) goto L32;
        if (r22.f12270b[r14].f12260b.equals(r12) == true) goto L29;
        if (r103 != (-1)) goto L32;
        r103 = (r14 - r22.f12272d) + AbstractC1148e.f12275b.length;
        goto L32
    L29:
        r13 = (r14 - r22.f12272d) + AbstractC1148e.f12275b.length;
    L32:
        r14 = r14 + 1;
    L33:
        if (r13 == (-1)) goto L36;
        r22.c(r13, 127, 128);
    L44:
        r52 = r52 + 1;
        goto L6
    L36:
        if (r103 != (-1)) goto L38;
        r22.f12269a.H(64);
        r22.b(r9);
        r22.b(r12);
        r22.a(r8);
        goto L44
    L38:
        Y5.j r11 = AbstractC1148e.f12274a;
        r9.getClass();
        l.g(r11, "prefix");
        if (r9.h(r11.c(), r11) == true) goto L41;
    L43:
        r22.c(r103, 63, 64);
        r22.b(r12);
        r22.a(r8);
        goto L44
    L41:
        if (C1145b.f12258h.equals(r9) == true) goto L43;
        r22.c(r103, 15, 0);
        r22.b(r12);
        goto L44
    L12:
        if (r13 > 7) goto L19;
        C1145b[] r142 = AbstractC1148e.f12275b;
        if (r142[r102].f12260b.equals(r12) == false) goto L17;
        r103 = r13;
        goto L21
    L17:
        if (r142[r13].f12260b.equals(r12) == false) goto L19;
        r13 = r102 + 2;
        r103 = r13;
        goto L21
    L20:
        r103 = -1;
        r13 = -1;
        goto L21
    L45:
        Y5.g r23 = this.f12290b;
        long r7 = r23.f7555b;
        int r33 = (int) Math.min(this.f12292d, r7);
        long r92 = r33;
        if (r7 != r92) goto L48;
        byte r122 = 4;
    L49:
        if (r18 == false) goto L51;
        r122 = (byte) (r122 | 1);
    L51:
        b(r19, r33, (byte) 1, r122);
        s r34 = this.f12289a;
        r34.i(r92, r23);
        if (r7 <= r92) goto L61;
        long r72 = r7 - r92;
    L55:
        if (r72 <= 0) goto L77;
        int r93 = (int) Math.min(this.f12292d, r72);
        long r123 = r93;
        r72 = r72 - r123;
        if (r72 != 0) goto L59;
        byte r53 = 4;
    L60:
        b(r19, r93, (byte) 9, r53);
        r34.i(r123, r23);
        goto L55
    L59:
        r53 = 0;
        goto L60
    L77:
        return;
    L61:
        return;
    L48:
        r122 = 0;
        goto L49
    L63:
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        monitor-enter(this);
        this.f12293e = true;     // Catch: Throwable -> L7
        this.f12289a.close();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
