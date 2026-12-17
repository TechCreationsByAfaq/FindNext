package C;

import S.C0464d;
import c5.a0;
import c5.j0;
import c5.l0;
import com.google.android.gms.common.api.internal.C0842b;
import com.google.android.gms.common.api.internal.C0849i;
import com.google.android.gms.common.api.internal.k0;
import com.google.android.gms.common.internal.InterfaceC0869d;
import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.AbstractC0919o;
import com.google.protobuf.B0;
import com.google.protobuf.C0917n;
import com.google.protobuf.InterfaceC0912k0;
import d4.AbstractC0984a;
import j5.AbstractC1235c;
import j5.C1233a;
import j5.C1234b;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class G implements InterfaceC0869d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f721a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f722b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f723c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f724d;

    /* renamed from: e, reason: collision with root package name */
    public Object f725e;

    /* renamed from: f, reason: collision with root package name */
    public Object f726f;
    public final Object g;

    public G(C0849i r22, com.google.android.gms.common.api.g r32, C0842b r42) {
        this.f721a = 2;
        this.g = r22;
        this.f725e = null;
        this.f726f = null;
        this.f722b = false;
        this.f723c = r32;
        this.f724d = r42;
    }

    public static String b(String r22, String r32) {
        StringBuilder r02 = new StringBuilder();
        v0.c.t(r22, "fullServiceName");
        r02.append(r22);
        r02.append("/");
        v0.c.t(r32, "methodName");
        r02.append(r32);
        return r02.toString();
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0869d
    public void a(com.google.android.gms.common.a r42) {
        ((C0849i) this.g).f10274n.post(new k0(1, this, r42));
    }

    public AbstractC0891a c(InputStream r8) {
        C1234b r02 = (C1234b) this.g;
        r02.getClass();
        if ((r8 instanceof C1233a) == true) goto L5;
    L61:
    L24:
        e = move-exception;
        throw new RuntimeException(e);
    L12:
        if ((r8 instanceof c5.G) == false) goto L40;
        int r12 = r8.available();     // Catch: IOException -> L24
        if (r12 > 0) goto L16;
    L37:
        if (r12 != 0) goto L40;
        return r02.f12805b;
    L16:
        if (r12 > 4194304) goto L37;
        ThreadLocal r32 = C1234b.f12803d;     // Catch: IOException -> L24
        Reference r42 = (Reference) r32.get();     // Catch: IOException -> L24
        if (r42 == null) goto L26;
        byte[] r43 = (byte[]) r42.get();     // Catch: IOException -> L24
        if (r43 == null) goto L26;
        if (r43.length < r12) goto L26;
    L27:
        int r33 = r12;
    L28:
        if (r33 <= 0) goto L33;
        int r52 = r8.read(r43, r12 - r33, r33);     // Catch: IOException -> L24
        if (r52 == (-1)) goto L33;
        r33 = r33 - r52;     // Catch: IOException -> L24
    L33:
        if (r33 != 0) goto L36;
        AbstractC0919o r13 = AbstractC0919o.f(r43, 0, r12, false);     // Catch: IOException -> L24
    L41:
        if (r13 != null) goto L43;
        r13 = new C0917n(r8);
    L43:
        int r82 = r02.f12806c;
        if (r82 < 0) goto L62;
        if (r82 < 0) goto L48;
        r13.f10853b = r82;
        goto L62
    L48:
        throw new IllegalArgumentException(f5.f.q(r82, "Recursion limit cannot be negative: "));
    L62:
        InterfaceC0912k0 r83 = r02.f12804a;     // Catch: com.google.protobuf.M -> L55
        com.google.protobuf.D r84 = com.google.protobuf.D.s(((com.google.protobuf.C) r83).f10709a, r13, AbstractC1235c.f12807a);     // Catch: com.google.protobuf.M -> L55
        if (com.google.protobuf.D.m(r84, true) == false) goto L54;
        r13.a(0);     // Catch: com.google.protobuf.M -> L55
        return r84;
    L54:
        throw new com.google.protobuf.M(new B0().getMessage());     // Catch: com.google.protobuf.M -> L55
    L55:
        e = move-exception;
        throw new l0(j0.f9991m.g("Invalid protobuf byte sequence").f(e));
    L36:
        throw new RuntimeException("size inaccurate: " + r12 + " != " + (r12 - r33));     // Catch: IOException -> L24
    L26:
        r43 = new byte[r12];     // Catch: IOException -> L24
        r32.set(new WeakReference(r43));     // Catch: IOException -> L24
    L40:
        r13 = null;
        goto L41
    L5:
        if (((C1233a) r8).f12801b != r02.f12804a) goto L61;
        AbstractC0891a r14 = ((C1233a) r8).f12800a;     // Catch: IllegalStateException -> L60
        if (r14 == null) goto L10;
        return r14;
    L10:
        throw new IllegalStateException("message not available");     // Catch: IllegalStateException -> L60
        goto L61
    }

    public C1233a d(com.google.protobuf.D r32) {
        C1234b r02 = (C1234b) this.f726f;
        r02.getClass();
        return new C1233a(r32, r02.f12804a);
    }

    public void e(com.google.android.gms.common.a r32) {
        com.google.android.gms.common.api.internal.I r02 = (com.google.android.gms.common.api.internal.I) ((C0849i) this.g).j.get((C0842b) this.f724d);
        if (r02 == null) goto L6;
        r02.q(r32);
        return;
    }

    public String toString() {
        switch(this.f721a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        S.N r02 = AbstractC0984a.W(this);
        r02.a((String) this.f724d, "fullMethodName");
        r02.a((a0) this.f723c, "type");
        r02.c("idempotent", false);
        r02.c("safe", false);
        r02.c("sampledToLocalTracing", this.f722b);
        r02.a((C1234b) this.f726f, "requestMarshaller");
        r02.a((C1234b) this.g, "responseMarshaller");
        r02.a(null, "schemaDescriptor");
        r02.f6371b = true;
        return r02.toString();
    L5:
        return super.toString();
    }

    public G(int r22, float r32, N r42) {
        this.f721a = 0;
        this.f723c = r42;
        this.f724d = C0464d.L(r22);
        this.f725e = C0464d.K(r32);
        this.g = new B.v(r22);
    }

    public G(a0 r32, String r42, C1234b r52, C1234b r6, boolean r7) {
        this.f721a = 1;
        new AtomicReferenceArray(2);
        v0.c.t(r32, "type");
        this.f723c = r32;
        v0.c.t(r42, "fullMethodName");
        this.f724d = r42;
        int r33 = r42.lastIndexOf(47);
        if (r33 != (-1)) goto L5;
        String r34 = null;
    L6:
        this.f725e = r34;
        v0.c.t(r52, "requestMarshaller");
        this.f726f = r52;
        v0.c.t(r6, "responseMarshaller");
        this.g = r6;
        this.f722b = r7;
        return;
    L5:
        r34 = r42.substring(0, r33);
        goto L6
    }
}
