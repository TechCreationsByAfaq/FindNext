package l3;

import L5.C0;
import com.google.android.gms.common.internal.I;
import e2.RunnableC1016g;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class k implements Executor {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f13109f = null;

    /* renamed from: a, reason: collision with root package name */
    public final Executor f13110a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f13111b;

    /* renamed from: c, reason: collision with root package name */
    public int f13112c;

    /* renamed from: d, reason: collision with root package name */
    public long f13113d;

    /* renamed from: e, reason: collision with root package name */
    public final C0 f13114e;

    static {
        f13109f = Logger.getLogger(k.class.getName());
    }

    public k(Executor r32) {
        this.f13111b = new ArrayDeque();
        this.f13112c = 1;
        this.f13113d = 0;
        this.f13114e = new C0(this);
        I.g(r32);
        this.f13110a = r32;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r8) {
        I.g(r8);
        ArrayDeque r02 = this.f13111b;
        monitor-enter(r02);
        int r12 = this.f13112c;     // Catch: Throwable -> L50
        if (r12 != 4) goto L7;
    L52:
        this.f13111b.add(r8);     // Catch: Throwable -> L50
        monitor-exit(r02);     // Catch: Throwable -> L50
        return;
    L7:
        if (r12 == 3) goto L52;
        long r32 = this.f13113d;     // Catch: Throwable -> L50
        RunnableC1016g r13 = new RunnableC1016g(r8, 1);     // Catch: Throwable -> L50
        this.f13111b.add(r13);     // Catch: Throwable -> L50
        this.f13112c = 2;     // Catch: Throwable -> L50
        monitor-exit(r02);     // Catch: Throwable -> L50
        this.f13110a.execute(this.f13114e);     // Catch: Error -> L28 Throwable -> L30
        if (this.f13112c == 2) goto L15;
        return;
    L15:
        ArrayDeque r03 = this.f13111b;
        monitor-enter(r03);
    L22:
        th = move-exception;
        throw th;
    L18:
        if (this.f13113d == r32) goto L20;
    L24:
        monitor-exit(r03);     // Catch: Throwable -> L22
        return;
    L20:
        if (this.f13112c != 2) goto L24;
        this.f13112c = 3;     // Catch: Throwable -> L22
    L30:
        e = move-exception;
        ArrayDeque r22 = this.f13111b;
        monitor-enter(r22);
        int r33 = this.f13112c;     // Catch: Throwable -> L45
        boolean r42 = true;
        if (r33 == 1) goto L37;
        if (r33 == 2) goto L37;
    L39:
        r42 = false;
    L41:
        if ((e instanceof RejectedExecutionException) == false) goto L47;
        if (r42 == true) goto L47;
        monitor-exit(r22);     // Catch: Throwable -> L45
        return;
    L47:
        throw e;     // Catch: Throwable -> L45
    L37:
        if (this.f13111b.removeLastOccurrence(r13) == false) goto L39;
    L45:
        th = move-exception;
        throw th;
    L50:
        th = move-exception;
        throw th;
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f13110a + "}";
    }
}
