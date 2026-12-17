package T3;

import com.google.protobuf.C0892a0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import java.util.Collections;
import java.util.Map;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class H extends com.google.protobuf.D {
    private static final H DEFAULT_INSTANCE = null;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER;
    private C0892a0 fields_;

    static {
        H r02 = new H();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(H.class, r02);
    }

    public H() {
        this.fields_ = C0892a0.f10787b;
    }

    public static F B() {
        return (F) DEFAULT_INSTANCE.i();
    }

    public static C0892a0 v(H r22) {
        C0892a0 r02 = r22.fields_;
        if (r02.f10788a == true) goto L6;
        r22.fields_ = r02.g();
    L6:
        return r22.fields_;
    }

    public static H w() {
        return DEFAULT_INSTANCE;
    }

    public final t0 A(String r32) {
        r32.getClass();
        C0892a0 r02 = this.fields_;
        if (r02.containsKey(r32) == false) goto L7;
        return (t0) r02.get(r32);
    L7:
        throw new IllegalArgumentException();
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
        monitor-enter(H.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(H.class);     // Catch: Throwable -> L13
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
        return new F(DEFAULT_INSTANCE);
    L25:
        return new H();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", G.f6880a});
    L31:
        return (byte) 1;
    }

    public final int x() {
        return this.fields_.size();
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.fields_);
    }

    public final t0 z(String r32) {
        r32.getClass();
        C0892a0 r02 = this.fields_;
        if (r02.containsKey(r32) == true) goto L7;
        return null;
    L7:
        return (t0) r02.get(r32);
    }
}
