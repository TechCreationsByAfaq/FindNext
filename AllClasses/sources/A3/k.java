package A3;

import T3.w0;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.AbstractC0919o;
import com.google.protobuf.C;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.C0930u;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import com.google.protobuf.J;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class k extends D {
    public static final int BASE_WRITES_FIELD_NUMBER = 4;
    public static final int BATCH_ID_FIELD_NUMBER = 1;
    private static final k DEFAULT_INSTANCE = null;
    public static final int LOCAL_WRITE_TIME_FIELD_NUMBER = 3;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int WRITES_FIELD_NUMBER = 2;
    private J baseWrites_;
    private int batchId_;
    private int bitField0_;
    private A0 localWriteTime_;
    private J writes_;

    static {
        k r02 = new k();
        DEFAULT_INSTANCE = r02;
        D.t(k.class, r02);
    }

    public k() {
        C0918n0 r02 = C0918n0.f10849d;
        this.writes_ = r02;
        this.baseWrites_ = r02;
    }

    public static j F() {
        return (j) DEFAULT_INSTANCE.i();
    }

    public static k G(AbstractC0911k r22) {
        k r02 = DEFAULT_INSTANCE;
        C0930u r12 = C0930u.a();
        AbstractC0919o r23 = r22.q();
        D r03 = D.s(r02, r23, r12);
        r23.a(0);
        D.f(r03);
        D.f(r03);
        return (k) r03;
    }

    public static k H(byte[] r12) {
        return (k) D.r(DEFAULT_INSTANCE, r12);
    }

    public static void v(k r02, int r12) {
        r02.batchId_ = r12;
    }

    public static void w(k r22, w0 r32) {
        r22.getClass();
        J r02 = r22.baseWrites_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.baseWrites_ = D.p(r02);
    L5:
        r22.baseWrites_.add(r32);
    }

    public static void x(k r22, w0 r32) {
        r22.getClass();
        J r02 = r22.writes_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.writes_ = D.p(r02);
    L5:
        r22.writes_.add(r32);
    }

    public static void y(k r02, A0 r12) {
        r02.getClass();
        r02.localWriteTime_ = r12;
        r02.bitField0_ |= 1;
    }

    public final int A() {
        return this.baseWrites_.size();
    }

    public final int B() {
        return this.batchId_;
    }

    public final A0 C() {
        A0 r02 = this.localWriteTime_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return A0.x();
    }

    public final w0 D(int r22) {
        return (w0) this.writes_.get(r22);
    }

    public final int E() {
        return this.writes_.size();
    }

    @Override // com.google.protobuf.D
    public final Object j(int r42) {
        switch(AbstractC1756i.e(r42)) {
            case 0: goto L31;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L21;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        InterfaceC0912k0 r43 = PARSER;
        if (r43 == null) goto L9;
    L19:
        return r43;
    L9:
        monitor-enter(k.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(k.class);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L28:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L21:
        return DEFAULT_INSTANCE;
    L23:
        return new j(DEFAULT_INSTANCE);
    L25:
        return new k();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003ဉ\u0000\u0004\u001b", new Object[]{"bitField0_", "batchId_", "writes_", w0.class, "localWriteTime_", "baseWrites_", w0.class});
    L31:
        return (byte) 1;
    }

    public final w0 z(int r22) {
        return (w0) this.baseWrites_.get(r22);
    }
}
