package c5;

import java.util.concurrent.ScheduledExecutorService;

/* renamed from: c5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0816d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0813a f9944a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C0813a f9945b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C0813a f9946c = null;

    static {
        f9944a = new C0813a("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR");
        f9945b = new C0813a("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR");
        f9946c = new C0813a("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION");
    }

    public abstract P g();

    public abstract AbstractC0834w h(H r12);

    public abstract AbstractC0816d i();

    public abstract ScheduledExecutorService j();

    public abstract String k();

    public abstract q0 l();

    public abstract void m(int r12, String r22);

    public abstract void n(int r12, String r22, Object... r32);

    public abstract AbstractC0817e o(C.G r12, C0815c r22);

    public abstract void p();

    public abstract void q();

    public abstract void r();

    public abstract void s(AbstractC0834w r12);

    public abstract void t(EnumC0823k r12, K r22);
}
