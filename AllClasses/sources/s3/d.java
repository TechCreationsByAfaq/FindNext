package S3;

import com.google.protobuf.C;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import com.google.protobuf.J;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class d extends D {
    private static final d DEFAULT_INSTANCE = null;
    public static final int FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int QUERY_SCOPE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 4;
    private J fields_;
    private String name_;
    private int queryScope_;
    private int state_;

    static {
        d r02 = new d();
        DEFAULT_INSTANCE = r02;
        D.t(d.class, r02);
    }

    public d() {
        this.name_ = "";
        this.fields_ = C0918n0.f10849d;
    }

    public static d w(byte[] r12) {
        return (d) D.r(DEFAULT_INSTANCE, r12);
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
        monitor-enter(d.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(d.class);     // Catch: Throwable -> L13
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
        return new d();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0003\u001b\u0004\f", new Object[]{"name_", "queryScope_", "fields_", c.class, "state_"});
    L31:
        return (byte) 1;
    }

    public final J v() {
        return this.fields_;
    }
}
