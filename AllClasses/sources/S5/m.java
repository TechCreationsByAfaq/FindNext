package S5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6807b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6808c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6809d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6810e = null;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray f6811a;
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        f6807b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask$volatile");
        f6808c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex$volatile");
        f6809d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex$volatile");
        f6810e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer$volatile");
    }

    public m() {
        this.f6811a = new AtomicReferenceArray(128);
    }

    public final i a(i r52) {
        AtomicIntegerFieldUpdater r02 = f6808c;
        if ((r02.get(this) - f6809d.get(this)) != 127) goto L6;
        return r52;
    L6:
        if (r52.f6798b == false) goto L8;
        f6810e.incrementAndGet(this);
    L8:
        int r12 = r02.get(this) & 127;
    L9:
        AtomicReferenceArray r22 = this.f6811a;
        if (r22.get(r12) == null) goto L12;
        Thread.yield();
        goto L9
    L12:
        r22.lazySet(r12, r52);
        r02.incrementAndGet(this);
        return null;
    }

    public final i b() {
    L2:
        AtomicIntegerFieldUpdater r02 = f6809d;
        int r12 = r02.get(this);
        if ((r12 - f6808c.get(this)) == 0) goto L4;
        int r22 = r12 & 127;
        if (r02.compareAndSet(this, r12, r12 + 1) == false) goto L2;
        i r03 = (i) this.f6811a.getAndSet(r22, null);
        if (r03 == null) goto L2;
        if (r03.f6798b == false) goto L13;
        f6810e.decrementAndGet(this);
    L13:
        return r03;
    L4:
        return null;
    }

    public final i c(int r52, boolean r6) {
        int r53 = r52 & 127;
        AtomicReferenceArray r02 = this.f6811a;
        i r12 = (i) r02.get(r53);
        if (r12 != null) goto L5;
    L13:
        return null;
    L5:
        if (r12.f6798b != r6) goto L13;
    L7:
        if (r02.compareAndSet(r53, r12, null) == true) goto L8;
        if (r02.get(r53) == r12) goto L7;
    L8:
        if (r6 == false) goto L10;
        f6810e.decrementAndGet(this);
    L10:
        return r12;
    }
}
