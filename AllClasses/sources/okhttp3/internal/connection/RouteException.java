package okhttp3.internal.connection;

import java.io.IOException;

/* loaded from: classes.dex */
public final class RouteException extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final IOException f14494a;

    /* renamed from: b, reason: collision with root package name */
    public IOException f14495b;

    public RouteException(IOException r12) {
        super(r12);
        this.f14494a = r12;
        this.f14495b = r12;
    }
}
