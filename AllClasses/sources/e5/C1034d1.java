package e5;

import A.AbstractC0028w;
import c5.AbstractC0819g;
import c5.C0820h;
import c5.InterfaceC0821i;
import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.C0923q;
import com.google.protobuf.C0930u;
import j5.AbstractC1235c;
import j5.C1233a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Logger;

/* renamed from: e5.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1034d1 implements InterfaceC1024a0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1029c f11643a;

    /* renamed from: b, reason: collision with root package name */
    public int f11644b;

    /* renamed from: c, reason: collision with root package name */
    public f5.u f11645c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0821i f11646d;

    /* renamed from: e, reason: collision with root package name */
    public final D1.m0 f11647e;

    /* renamed from: f, reason: collision with root package name */
    public final ByteBuffer f11648f;
    public final D3.f g;

    /* renamed from: h, reason: collision with root package name */
    public final c2 f11649h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11650i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f11651k;

    /* renamed from: l, reason: collision with root package name */
    public long f11652l;

    public C1034d1(AbstractC1029c r32, D3.f r42, c2 r52) {
        this.f11644b = -1;
        this.f11646d = C0820h.f9959b;
        this.f11647e = new D1.m0(this);
        this.f11648f = ByteBuffer.allocate(5);
        this.f11651k = -1;
        this.f11643a = r32;
        this.g = r42;
        this.f11649h = r52;
    }

    public static int i(C1233a r8, OutputStream r9) {
        AbstractC0891a r02 = r8.f12800a;
        if (r02 == null) goto L11;
        int r03 = ((com.google.protobuf.D) r02).c(null);
        AbstractC0891a r22 = r8.f12800a;
        r22.getClass();
        int r32 = ((com.google.protobuf.D) r22).c(null);
        Logger r42 = com.google.protobuf.r.f10869d;
        if (r32 <= 4096) goto L7;
        r32 = 4096;
    L7:
        C0923q r43 = new C0923q(r9, r32);
        r22.e(r43);
        if (r43.f10864h <= 0) goto L10;
        r43.U0();
    L10:
        r8.f12800a = null;
        return r03;
    L11:
        ByteArrayInputStream r04 = r8.f12802c;
        if (r04 == null) goto L19;
        C0930u r33 = AbstractC1235c.f12807a;
        v0.c.t(r9, "outputStream cannot be null!");
        byte[] r34 = new byte[8192];
        long r44 = 0;
    L14:
        int r6 = r04.read(r34);
        if (r6 == (-1)) goto L16;
        r9.write(r34, 0, r6);
        r44 = r44 + r6;
        goto L14
    L16:
        int r05 = (int) r44;
        r8.f12802c = null;
        return r05;
    L19:
        return 0;
    }

    @Override // e5.InterfaceC1024a0
    public final InterfaceC1024a0 a(InterfaceC0821i r12) {
        this.f11646d = r12;
        return this;
    }

    @Override // e5.InterfaceC1024a0
    public final void b(int r32) {
        if (this.f11644b != (-1)) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("max size already set", r02);
        this.f11644b = r32;
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // e5.InterfaceC1024a0
    public final boolean c() {
        return this.f11650i;
    }

    @Override // e5.InterfaceC1024a0
    public final void close() {
        if (this.f11650i == true) goto L11;
        this.f11650i = true;
        f5.u r12 = this.f11645c;
        if (r12 != null) goto L7;
    L9:
        e(true, true);
        return;
    L7:
        if (r12.f12103c != 0) goto L9;
        this.f11645c = null;
        goto L9
    }

    @Override // e5.InterfaceC1024a0
    public final void d(C1233a r14) {
        if (this.f11650i == true) goto L44;
        boolean r22 = true;
        this.j++;
        int r12 = this.f11651k + 1;
        this.f11651k = r12;
        this.f11652l = 0;
        c2 r32 = this.f11649h;
        AbstractC0819g[] r42 = r32.f11625a;
        int r52 = r42.length;
        int r7 = 0;
    L5:
        if (r7 >= r52) goto L8;
        r42[r7].i(r12);
        r7 = r7 + 1;
        goto L5
    L8:
        if (this.f11646d != C0820h.f9959b) goto L45;
        r22 = false;
    L45:
        int r13 = r14.available();     // Catch: RuntimeException -> L15 c5.l0 -> L17 IOException -> L19
        if (r13 == 0) goto L21;
        if (r22 == false) goto L21;
        int r142 = g(r14);     // Catch: RuntimeException -> L15 c5.l0 -> L17 IOException -> L19
    L23:
        if (r13 == (-1)) goto L28;
        if (r142 == r13) goto L28;
        throw new c5.l0(c5.j0.f9991m.g(AbstractC0028w.n("Message length inaccurate ", r142, r13, " != ")));
    L28:
        long r72 = r142;
        AbstractC0819g[] r143 = r32.f11625a;
        int r02 = r143.length;
        int r15 = 0;
    L29:
        if (r15 >= r02) goto L31;
        r143[r15].k(r72);
        r15 = r15 + 1;
        goto L29
    L31:
        long r03 = this.f11652l;
        int r23 = r143.length;
        int r43 = 0;
    L32:
        if (r43 >= r23) goto L34;
        r143[r43].l(r03);
        r43 = r43 + 1;
        goto L32
    L34:
        int r144 = this.f11651k;
        long r9 = this.f11652l;
        AbstractC0819g[] r04 = r32.f11625a;
        int r11 = r04.length;
        int r122 = 0;
    L35:
        if (r122 >= r11) goto L37;
        r04[r122].j(r144, r9, r72);
        r122 = r122 + 1;
        goto L35
    L37:
        return;
    L21:
        r142 = j(r14, r13);     // Catch: RuntimeException -> L15 c5.l0 -> L17 IOException -> L19
    L17:
        e = move-exception;
        throw e;
    L19:
        e = move-exception;
        throw new c5.l0(c5.j0.f9991m.g("Failed to frame message").f(e));
    L15:
        e = move-exception;
        throw new c5.l0(c5.j0.f9991m.g("Failed to frame message").f(e));
    L44:
        throw new IllegalStateException("Framer already closed");
    }

    public final void e(boolean r42, boolean r52) {
        f5.u r02 = this.f11645c;
        this.f11645c = null;
        int r12 = this.j;
        this.f11643a.v(r02, r42, r52, r12);
        this.j = 0;
    }

    public final void f(C1031c1 r6, boolean r7) {
        ArrayList r62 = r6.f11622a;
        Iterator r02 = r62.iterator();
        int r22 = 0;
    L4:
        if (r02.hasNext() == false) goto L6;
        r22 = r22 + ((f5.u) r02.next()).f12103c;
        goto L4
    L6:
        int r03 = this.f11644b;
        if (r03 < 0) goto L12;
        if (r22 <= r03) goto L12;
        c5.j0 r63 = c5.j0.f9989k;
        Locale r72 = Locale.US;
        throw new c5.l0(r63.g("message too large " + r22 + " > " + r03));
    L12:
        ByteBuffer r04 = this.f11648f;
        r04.clear();
        r04.put(r7 ? 1 : 0).putInt(r22);
        this.g.getClass();
        f5.u r73 = D3.f.c(5);
        r73.a(r04.array(), 0, r04.position());
        if (r22 != 0) goto L16;
        this.f11645c = r73;
        return;
    L16:
        int r05 = this.j - 1;
        AbstractC1029c r42 = this.f11643a;
        r42.v(r73, false, false, r05);
        this.j = 1;
        int r74 = 0;
    L18:
        if (r74 >= (r62.size() - 1)) goto L20;
        r42.v((f5.u) r62.get(r74), false, false, 0);
        r74 = r74 + 1;
        goto L18
    L20:
        this.f11645c = (f5.u) r62.get(r62.size() - 1);
        this.f11652l = r22;
    }

    @Override // e5.InterfaceC1024a0
    public final void flush() {
        f5.u r02 = this.f11645c;
        if (r02 != null) goto L5;
        return;
    L5:
        if (r02.f12103c <= 0) goto L9;
        e(false, true);
        return;
    }

    public final int g(C1233a r52) {
        C1031c1 r02 = new C1031c1(this);
        OutputStream r12 = this.f11646d.b(r02);
        int r53 = i(r52, r12);     // Catch: Throwable -> L12
        r12.close();
        int r13 = this.f11644b;
        if (r13 < 0) goto L10;
        if (r53 <= r13) goto L10;
        c5.j0 r03 = c5.j0.f9989k;
        Locale r22 = Locale.US;
        throw new c5.l0(r03.g("message too large " + r53 + " > " + r13));
    L10:
        f(r02, true);
        return r53;
    L12:
        th = move-exception;
        r12.close();
        throw th;
    }

    public final void h(byte[] r32, int r42, int r52) {
    L2:
        if (r52 <= 0) goto L12;
        f5.u r02 = this.f11645c;
        if (r02 == null) goto L9;
        if (r02.f12102b != 0) goto L9;
        e(false, false);
    L9:
        if (this.f11645c != null) goto L11;
        this.g.getClass();
        this.f11645c = D3.f.c(r52);
    L11:
        int r03 = Math.min(r52, this.f11645c.f12102b);
        this.f11645c.a(r32, r42, r03);
        r42 = r42 + r03;
        r52 = r52 - r03;
        goto L2
    }

    public final int j(C1233a r52, int r6) {
        if (r6 == (-1)) goto L15;
        this.f11652l = r6;
        int r02 = this.f11644b;
        if (r02 < 0) goto L10;
        if (r6 <= r02) goto L10;
        c5.j0 r53 = c5.j0.f9989k;
        Locale r12 = Locale.US;
        throw new c5.l0(r53.g("message too large " + r6 + " > " + r02));
    L10:
        ByteBuffer r03 = this.f11648f;
        r03.clear();
        r03.put((byte) 0).putInt(r6);
        if (this.f11645c != null) goto L13;
        int r22 = r03.position() + r6;
        this.g.getClass();
        this.f11645c = D3.f.c(r22);
    L13:
        h(r03.array(), 0, r03.position());
        return i(r52, this.f11647e);
    L15:
        C1031c1 r62 = new C1031c1(this);
        int r54 = i(r52, r62);
        f(r62, false);
        return r54;
    }
}
