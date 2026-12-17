package L5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: L5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0291e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3591b = null;

    /* renamed from: a, reason: collision with root package name */
    public final I[] f3592a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    static {
        f3591b = AtomicIntegerFieldUpdater.newUpdater(C0291e.class, "notCompletedCount$volatile");
    }

    public C0291e(I[] r12) {
        this.f3592a = r12;
        this.notCompletedCount$volatile = r12.length;
    }
}
