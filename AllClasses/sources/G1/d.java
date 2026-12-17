package G1;

import K.C0272m;
import androidx.datastore.preferences.protobuf.AbstractC0678t;
import androidx.datastore.preferences.protobuf.AbstractC0680v;
import androidx.datastore.preferences.protobuf.C0668i;
import androidx.datastore.preferences.protobuf.C0673n;
import androidx.datastore.preferences.protobuf.C0679u;
import androidx.datastore.preferences.protobuf.C0684z;
import androidx.datastore.preferences.protobuf.I;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.d0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class d extends AbstractC0680v {
    private static final d DEFAULT_INSTANCE = null;
    private static volatile S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private I preferences_;

    static {
        d r02 = new d();
        DEFAULT_INSTANCE = r02;
        AbstractC0680v.l(d.class, r02);
    }

    public d() {
        this.preferences_ = I.f9172b;
    }

    public static I n(d r22) {
        I r02 = r22.preferences_;
        if (r02.f9173a == true) goto L6;
        r22.preferences_ = r02.f();
    L6:
        return r22.preferences_;
    }

    public static b p() {
        return (b) ((AbstractC0678t) DEFAULT_INSTANCE.e(5));
    }

    public static d q(FileInputStream r42) {
        d r02 = DEFAULT_INSTANCE;
        C0668i r12 = new C0668i(r42);
        C0673n r43 = C0673n.a();
        AbstractC0680v r03 = r02.k();
        U r22 = U.f9195c;     // Catch: RuntimeException -> L14 IOException -> L16 d0 -> L18 C0684z -> L20
        r22.getClass();     // Catch: RuntimeException -> L14 IOException -> L16 d0 -> L18 C0684z -> L20
        X r23 = r22.a(r03.getClass());     // Catch: RuntimeException -> L14 IOException -> L16 d0 -> L18 C0684z -> L20
        C0272m r32 = r12.f9257b;     // Catch: RuntimeException -> L14 IOException -> L16 d0 -> L18 C0684z -> L20
        if (r32 != null) goto L7;
        r32 = new C0272m(r12);     // Catch: RuntimeException -> L14 IOException -> L16 d0 -> L18 C0684z -> L20
    L7:
        r23.h(r03, r32, r43);     // Catch: RuntimeException -> L14 IOException -> L16 d0 -> L18 C0684z -> L20
        r23.b(r03);     // Catch: RuntimeException -> L14 IOException -> L16 d0 -> L18 C0684z -> L20
    L9:
        if (AbstractC0680v.h(r03, true) == false) goto L13;
        return (d) r03;
    L13:
        throw new C0684z(new d0().getMessage());
    L18:
        e = move-exception;
        throw new C0684z(e.getMessage());
    L20:
        e = move-exception;
        if (e.f9307a == true) goto L38;
        throw e;
    L38:
        throw new C0684z(e.getMessage(), e);
    L16:
        e = move-exception;
        if ((e.getCause() instanceof C0684z) == false) goto L32;
        throw ((C0684z) e.getCause());
    L32:
        throw new C0684z(e.getMessage(), e);
    L14:
        e = move-exception;
        if ((e.getCause() instanceof C0684z) == true) goto L25;
        throw e;
    L25:
        throw ((C0684z) e.getCause());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0680v
    public final Object e(int r42) {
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
        S r43 = PARSER;
        if (r43 == null) goto L9;
    L19:
        return r43;
    L9:
        monitor-enter(d.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C0679u();     // Catch: Throwable -> L13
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
        return new b(DEFAULT_INSTANCE);
    L25:
        return new d();
    L27:
        return new W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", c.f2702a});
    L31:
        return (byte) 1;
    }

    public final Map o() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
