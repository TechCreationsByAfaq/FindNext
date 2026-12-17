package A3;

import T3.C0536p;
import com.google.protobuf.C;
import com.google.protobuf.C0920o0;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class b extends D {
    private static final b DEFAULT_INSTANCE = null;
    public static final int DOCUMENT_FIELD_NUMBER = 2;
    public static final int HAS_COMMITTED_MUTATIONS_FIELD_NUMBER = 4;
    public static final int NO_DOCUMENT_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int UNKNOWN_DOCUMENT_FIELD_NUMBER = 3;
    private int documentTypeCase_;
    private Object documentType_;
    private boolean hasCommittedMutations_;

    static {
        b r02 = new b();
        DEFAULT_INSTANCE = r02;
        D.t(b.class, r02);
    }

    public b() {
        this.documentTypeCase_ = 0;
    }

    public static a E() {
        return (a) DEFAULT_INSTANCE.i();
    }

    public static b F(byte[] r12) {
        return (b) D.r(DEFAULT_INSTANCE, r12);
    }

    public static void v(b r02, boolean r12) {
        r02.hasCommittedMutations_ = r12;
    }

    public static void w(b r02, d r12) {
        r02.getClass();
        r02.documentType_ = r12;
        r02.documentTypeCase_ = 1;
    }

    public static void x(b r02, C0536p r12) {
        r02.getClass();
        r02.documentType_ = r12;
        r02.documentTypeCase_ = 2;
    }

    public static void y(b r02, i r12) {
        r02.getClass();
        r02.documentType_ = r12;
        r02.documentTypeCase_ = 3;
    }

    public final int A() {
        int r02 = this.documentTypeCase_;
        if (r02 != 0) goto L5;
        return 4;
    L5:
        if (r02 != 1) goto L7;
        return 1;
    L7:
        if (r02 != 2) goto L9;
        return 2;
    L9:
        if (r02 == 3) goto L15;
        return 0;
    L15:
        return 3;
    }

    public final boolean B() {
        return this.hasCommittedMutations_;
    }

    public final d C() {
        if (this.documentTypeCase_ != 1) goto L7;
        return (d) this.documentType_;
    L7:
        return d.x();
    }

    public final i D() {
        if (this.documentTypeCase_ != 3) goto L7;
        return (i) this.documentType_;
    L7:
        return i.x();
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
        monitor-enter(b.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(b.class);     // Catch: Throwable -> L13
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
        return new a(DEFAULT_INSTANCE);
    L25:
        return new b();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004\u0007", new Object[]{"documentType_", "documentTypeCase_", d.class, C0536p.class, i.class, "hasCommittedMutations_"});
    L31:
        return (byte) 1;
    }

    public final C0536p z() {
        if (this.documentTypeCase_ != 2) goto L7;
        return (C0536p) this.documentType_;
    L7:
        return C0536p.y();
    }
}
