package T3;

import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class w0 extends com.google.protobuf.D {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final w0 DEFAULT_INSTANCE = null;
    public static final int DELETE_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int TRANSFORM_FIELD_NUMBER = 6;
    public static final int UPDATE_FIELD_NUMBER = 1;
    public static final int UPDATE_MASK_FIELD_NUMBER = 3;
    public static final int UPDATE_TRANSFORMS_FIELD_NUMBER = 7;
    public static final int VERIFY_FIELD_NUMBER = 5;
    private int bitField0_;
    private J currentDocument_;
    private int operationCase_;
    private Object operation_;
    private C0539t updateMask_;
    private com.google.protobuf.J updateTransforms_;

    static {
        w0 r02 = new w0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(w0.class, r02);
    }

    public w0() {
        this.operationCase_ = 0;
        this.updateTransforms_ = C0918n0.f10849d;
    }

    public static void A(w0 r12, String r22) {
        r12.getClass();
        r22.getClass();
        r12.operationCase_ = 5;
        r12.operation_ = r22;
    }

    public static u0 N() {
        return (u0) DEFAULT_INSTANCE.i();
    }

    public static u0 O(w0 r22) {
        com.google.protobuf.B r02 = DEFAULT_INSTANCE.i();
        if (r02.f10707a.equals(r22) == true) goto L7;
        r02.f();
        com.google.protobuf.B.g(r02.f10708b, r22);
    L7:
        return (u0) r02;
    }

    public static w0 P(byte[] r12) {
        return (w0) com.google.protobuf.D.r(DEFAULT_INSTANCE, r12);
    }

    public static void v(w0 r02, C0539t r12) {
        r02.getClass();
        r02.updateMask_ = r12;
        r02.bitField0_ |= 1;
    }

    public static void w(w0 r22, C0543x r32) {
        r22.getClass();
        r32.getClass();
        com.google.protobuf.J r02 = r22.updateTransforms_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.updateTransforms_ = com.google.protobuf.D.p(r02);
    L5:
        r22.updateTransforms_.add(r32);
    }

    public static void x(w0 r02, C0536p r12) {
        r02.getClass();
        r02.operation_ = r12;
        r02.operationCase_ = 1;
    }

    public static void y(w0 r02, J r12) {
        r02.getClass();
        r02.currentDocument_ = r12;
        r02.bitField0_ |= 2;
    }

    public static void z(w0 r12, String r22) {
        r12.getClass();
        r22.getClass();
        r12.operationCase_ = 2;
        r12.operation_ = r22;
    }

    public final J B() {
        J r02 = this.currentDocument_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return J.y();
    }

    public final String C() {
        if (this.operationCase_ == 2) goto L7;
        return "";
    L7:
        return (String) this.operation_;
    }

    public final v0 D() {
        int r02 = this.operationCase_;
        if (r02 == 0) goto L18;
        if (r02 == 1) goto L23;
        if (r02 == 2) goto L22;
        if (r02 == 5) goto L21;
        if (r02 == 6) goto L20;
        return null;
    L20:
        return v0.f6932d;
    L21:
        return v0.f6931c;
    L22:
        return v0.f6930b;
    L23:
        return v0.f6929a;
    L18:
        return v0.f6933e;
    }

    public final C0544y E() {
        if (this.operationCase_ != 6) goto L7;
        return (C0544y) this.operation_;
    L7:
        return C0544y.v();
    }

    public final C0536p F() {
        if (this.operationCase_ != 1) goto L7;
        return (C0536p) this.operation_;
    L7:
        return C0536p.y();
    }

    public final C0539t G() {
        C0539t r02 = this.updateMask_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C0539t.w();
    }

    public final com.google.protobuf.J H() {
        return this.updateTransforms_;
    }

    public final String I() {
        if (this.operationCase_ == 5) goto L7;
        return "";
    L7:
        return (String) this.operation_;
    }

    public final boolean J() {
        if ((this.bitField0_ & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean K() {
        if (this.operationCase_ != 6) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean L() {
        if (this.operationCase_ == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public final boolean M() {
        if ((this.bitField0_ & 1) != 0) goto L7;
        return false;
    L7:
        return true;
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
        monitor-enter(w0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(w0.class);     // Catch: Throwable -> L13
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
        return new u0(DEFAULT_INSTANCE);
    L25:
        return new w0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ȼ\u0000\u0006<\u0000\u0007\u001b", new Object[]{"operation_", "operationCase_", "bitField0_", C0536p.class, "updateMask_", "currentDocument_", C0544y.class, "updateTransforms_", C0543x.class});
    L31:
        return (byte) 1;
    }
}
