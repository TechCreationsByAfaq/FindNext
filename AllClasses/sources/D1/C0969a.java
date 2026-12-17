package d1;

import java.util.concurrent.CancellationException;

/* renamed from: d1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0969a {

    /* renamed from: c, reason: collision with root package name */
    public static final C0969a f11025c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0969a f11026d = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11027a;

    /* renamed from: b, reason: collision with root package name */
    public final CancellationException f11028b;

    static {
        if (AbstractFutureC0976h.f11039d == false) goto L5;
        f11026d = null;
        f11025c = null;
        return;
    L5:
        f11026d = new C0969a(false, null);
        f11025c = new C0969a(true, null);
    }

    public C0969a(boolean r12, CancellationException r22) {
        this.f11027a = r12;
        this.f11028b = r22;
    }
}
