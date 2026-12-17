package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import okhttp3.Route;

/* loaded from: classes.dex */
public final class RouteDatabase {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f14493a;

    public RouteDatabase() {
        this.f14493a = new LinkedHashSet();
    }

    public final synchronized void a(Route r22) {
        monitor-enter(this);
        l.g(r22, "route");     // Catch: Throwable -> L6
        this.f14493a.remove(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
