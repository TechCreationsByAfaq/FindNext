package okhttp3.internal.connection;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.Address;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.platform.Platform;

/* loaded from: classes.dex */
public final class RealConnectionPool {

    /* renamed from: a, reason: collision with root package name */
    public final long f14488a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskQueue f14489b;

    /* renamed from: c, reason: collision with root package name */
    public final RealConnectionPool$cleanupTask$1 f14490c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f14491d;

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [okhttp3.internal.connection.RealConnectionPool$cleanupTask$1] */
    public RealConnectionPool(TaskRunner r32, TimeUnit r42) {
        l.g(r32, "taskRunner");
        this.f14488a = r42.toNanos(5);
        this.f14489b = r32.e();
        final String r33 = l.k(" ConnectionPool", Util.f14384f);
        this.f14490c = new RealConnectionPool$cleanupTask$1(this, r33);
        this.f14491d = new ConcurrentLinkedQueue();
    }

    public final boolean a(Address r6, RealCall r7, List r8, boolean r9) {
        l.g(r7, "call");
        Iterator r02 = this.f14491d.iterator();
    L3:
        boolean r22 = false;
        if (r02.hasNext() == false) goto L24;
        RealConnection r12 = (RealConnection) r02.next();
        l.f(r12, "connection");
        monitor-enter(r12);
        if (r9 == false) goto L15;
    L21:
        th = move-exception;
        throw th;
    L10:
        if (r12.g == null) goto L12;
        r22 = true;
    L12:
        if (r22 == true) goto L15;
    L16:
        monitor-exit(r12);
    L15:
        if (r12.i(r6, r8) == false) goto L16;
        r7.b(r12);     // Catch: Throwable -> L21
        monitor-exit(r12);
        return true;
    L24:
        return false;
    }

    public final int b(RealConnection r8, long r9) {
        byte[] r12 = Util.f14379a;
        ArrayList r13 = r8.f14480p;
        int r32 = 0;
    L4:
        if (r32 >= r13.size()) goto L13;
        Reference r42 = (Reference) r13.get(r32);
        if (r42.get() != null) goto L7;
        String r52 = "A connection to " + r8.f14468b.f14368a.f14146h + " was leaked. Did you forget to close a response body?";
        Platform.f14741a.getClass();
        Platform.f14742b.j(((RealCall.CallReference) r42).f14466a, r52);
        r13.remove(r32);
        r8.j = true;
        if (r13.isEmpty() == false) goto L4;
        r8.f14481q = r9 - this.f14488a;
        return 0;
    L7:
        r32 = r32 + 1;
        goto L4
    L13:
        return r13.size();
    }
}
