package L5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: L5.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0318w {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3649b = null;
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f3650a;

    static {
        f3649b = AtomicIntegerFieldUpdater.newUpdater(C0318w.class, "_handled$volatile");
    }

    public C0318w(Throwable r12, boolean r22) {
        this.f3650a = r12;
        this._handled$volatile = r22 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f3650a + ']';
    }
}
