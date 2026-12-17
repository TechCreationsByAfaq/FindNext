package c5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f9906c = null;

    /* renamed from: d, reason: collision with root package name */
    public static T f9907d;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f9908a;

    /* renamed from: b, reason: collision with root package name */
    public List f9909b;

    static {
        f9906c = Logger.getLogger(T.class.getName());
    }

    public T() {
        this.f9908a = new LinkedHashSet();
        this.f9909b = Collections.emptyList();
    }

    public static List b() {
        Logger r02 = f9906c;
        ArrayList r12 = new ArrayList();
        r12.add(f5.i.class);     // Catch: ClassNotFoundException -> L5
    L17:
        r12.add(Class.forName("io.grpc.netty.NettyChannelProvider"));     // Catch: ClassNotFoundException -> L9
    L19:
        r12.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));     // Catch: ClassNotFoundException -> L13
    L16:
        return Collections.unmodifiableList(r12);
    L13:
        e = move-exception;
        r02.log(Level.FINE, "Unable to find UdsNettyChannelProvider", e);
    L9:
        e = move-exception;
        r02.log(Level.FINE, "Unable to find NettyChannelProvider", e);
    L5:
        e = move-exception;
        r02.log(Level.FINE, "Unable to find OkHttpChannelProvider", e);
        goto L17
    }

    public final synchronized void a(Q r22) {
        monitor-enter(this);
        r22.getClass();     // Catch: Throwable -> L6
        this.f9908a.add(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final Q c() {
        monitor-enter(this);
        List r02 = this.f9909b;     // Catch: Throwable -> L10
        monitor-exit(this);
        if (r02.isEmpty() == false) goto L9;
        return null;
    L9:
        return (Q) r02.get(0);
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void d() {
        monitor-enter(this);
        ArrayList r02 = new ArrayList(this.f9908a);     // Catch: Throwable -> L6
        Collections.sort(r02, Collections.reverseOrder(new S()));     // Catch: Throwable -> L6
        this.f9909b = Collections.unmodifiableList(r02);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
