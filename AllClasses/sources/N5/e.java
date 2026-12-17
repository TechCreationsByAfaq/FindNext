package N5;

import C.y;
import L5.InterfaceC0305l;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final k f4313a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final int f4314b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final int f4315c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final y f4316d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final y f4317e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final y f4318f = null;
    public static final y g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final y f4319h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final y f4320i = null;
    public static final y j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final y f4321k = null;

    /* renamed from: l, reason: collision with root package name */
    public static final y f4322l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final y f4323m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final y f4324n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final y f4325o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final y f4326p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final y f4327q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final y f4328r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final y f4329s = null;

    static {
        f4313a = new k(-1, null, null, 0);
        f4314b = Q5.a.l(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
        f4315c = Q5.a.l(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
        int r22 = 7;
        f4316d = new y("BUFFERED", r22);
        f4317e = new y("SHOULD_BUFFER", r22);
        f4318f = new y("S_RESUMING_BY_RCV", r22);
        g = new y("RESUMING_BY_EB", r22);
        f4319h = new y("POISONED", r22);
        f4320i = new y("DONE_RCV", r22);
        j = new y("INTERRUPTED_SEND", r22);
        f4321k = new y("INTERRUPTED_RCV", r22);
        f4322l = new y("CHANNEL_CLOSED", r22);
        f4323m = new y("SUSPEND", r22);
        f4324n = new y("SUSPEND_NO_WAITER", r22);
        f4325o = new y("FAILED", r22);
        f4326p = new y("NO_RECEIVE_RESULT", r22);
        f4327q = new y("CLOSE_HANDLER_CLOSED", r22);
        f4328r = new y("CLOSE_HANDLER_INVOKED", r22);
        f4329s = new y("NO_CLOSE_CAUSE", r22);
    }

    public static final boolean a(InterfaceC0305l r02, Object r12, B5.f r22) {
        y r13 = r02.m(r12, r22);
        if (r13 == null) goto L5;
        r02.o(r13);
        return true;
    L5:
        return false;
    }
}
