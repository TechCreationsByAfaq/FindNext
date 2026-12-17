package T3;

import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import java.util.List;
import u.AbstractC1756i;

/* renamed from: T3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0533m extends com.google.protobuf.D {
    public static final int BEFORE_FIELD_NUMBER = 2;
    private static final C0533m DEFAULT_INSTANCE = null;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private boolean before_;
    private com.google.protobuf.J values_;

    static {
        C0533m r02 = new C0533m();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0533m.class, r02);
    }

    public C0533m() {
        this.values_ = C0918n0.f10849d;
    }

    public static void v(C0533m r22, Iterable r32) {
        com.google.protobuf.J r02 = r22.values_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.values_ = com.google.protobuf.D.p(r02);
    L5:
        List r33 = (List) r32;
        AbstractC0891a.b(r33, r22.values_);
    }

    public static void w(C0533m r02, boolean r12) {
        r02.before_ = r12;
    }

    public static C0533m y() {
        return DEFAULT_INSTANCE;
    }

    public static C0532l z() {
        return (C0532l) DEFAULT_INSTANCE.i();
    }

    public final List a() {
        return this.values_;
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
        monitor-enter(C0533m.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0533m.class);     // Catch: Throwable -> L13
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
        return new C0532l(DEFAULT_INSTANCE);
    L25:
        return new C0533m();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"values_", t0.class, "before_"});
    L31:
        return (byte) 1;
    }

    public final boolean x() {
        return this.before_;
    }
}
