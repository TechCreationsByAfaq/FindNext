package e5;

import c5.AbstractC0816d;
import java.util.Map;

/* renamed from: e5.p1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1070p1 extends c5.N {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f11756a = false;

    static {
        if (D5.b.E(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) == false) goto L5;
    L7:
        boolean r02 = false;
    L8:
        f11756a = r02;
        return;
    L5:
        if (Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) == false) goto L7;
        r02 = true;
        goto L8
    }

    public C1070p1() {
    }

    @Override // c5.N
    public final String a() {
        return "pick_first";
    }

    @Override // c5.N
    public final c5.M b(AbstractC0816d r22) {
        if (f11756a == false) goto L7;
        return new C1055k1(r22);
    L7:
        return new C1067o1(r22);
    }

    @Override // c5.N
    public final c5.c0 c(Map r32) {
        return new c5.c0(new C1061m1(AbstractC1089w0.b(r32, "shuffleAddressList")));
    L4:
        e = move-exception;
        return new c5.c0(c5.j0.f9992n.f(e).g("Failed parsing configuration for pick_first"));
    }
}
