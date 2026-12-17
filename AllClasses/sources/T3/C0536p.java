package T3;

import com.google.protobuf.C0892a0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import java.util.Collections;
import java.util.Map;
import u.AbstractC1756i;

/* renamed from: T3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0536p extends com.google.protobuf.D {
    public static final int CREATE_TIME_FIELD_NUMBER = 3;
    private static final C0536p DEFAULT_INSTANCE = null;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private com.google.protobuf.A0 createTime_;
    private C0892a0 fields_;
    private String name_;
    private com.google.protobuf.A0 updateTime_;

    static {
        C0536p r02 = new C0536p();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0536p.class, r02);
    }

    public C0536p() {
        this.fields_ = C0892a0.f10787b;
        this.name_ = "";
    }

    public static C0534n C() {
        return (C0534n) DEFAULT_INSTANCE.i();
    }

    public static void v(C0536p r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.name_ = r12;
    }

    public static C0892a0 w(C0536p r22) {
        C0892a0 r02 = r22.fields_;
        if (r02.f10788a == true) goto L6;
        r22.fields_ = r02.g();
    L6:
        return r22.fields_;
    }

    public static void x(C0536p r02, com.google.protobuf.A0 r12) {
        r02.getClass();
        r02.updateTime_ = r12;
        r02.bitField0_ |= 2;
    }

    public static C0536p y() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.name_;
    }

    public final com.google.protobuf.A0 B() {
        com.google.protobuf.A0 r02 = this.updateTime_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return com.google.protobuf.A0.x();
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
        monitor-enter(C0536p.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0536p.class);     // Catch: Throwable -> L13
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
        return new C0534n(DEFAULT_INSTANCE);
    L25:
        return new C0536p();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u00022\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "name_", "fields_", AbstractC0535o.f6928a, "createTime_", "updateTime_"});
    L31:
        return (byte) 1;
    }

    public final Map z() {
        return Collections.unmodifiableMap(this.fields_);
    }
}
