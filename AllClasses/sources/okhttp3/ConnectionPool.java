package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealConnectionPool;

/* loaded from: classes.dex */
public final class ConnectionPool {

    /* renamed from: a, reason: collision with root package name */
    public final RealConnectionPool f14191a;

    public ConnectionPool() {
        TimeUnit r02 = TimeUnit.MINUTES;
        l.g(r02, "timeUnit");
        this.f14191a = new RealConnectionPool(TaskRunner.f14406i, r02);
    }
}
