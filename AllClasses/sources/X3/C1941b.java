package x3;

import B3.C0091p;
import c5.p0;
import java.util.concurrent.TimeUnit;

/* renamed from: x3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1941b {

    /* renamed from: f, reason: collision with root package name */
    public static final long f16885f = 0;
    public static final long g = 0;

    /* renamed from: a, reason: collision with root package name */
    public final p0 f16886a;

    /* renamed from: b, reason: collision with root package name */
    public final y f16887b;

    /* renamed from: c, reason: collision with root package name */
    public final C0091p f16888c;

    /* renamed from: d, reason: collision with root package name */
    public final C0091p f16889d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16890e;

    static {
        f16885f = TimeUnit.SECONDS.toMillis(15);
        g = TimeUnit.MINUTES.toMillis(1);
    }

    public C1941b(y r42, C3.g r52, C1944e r6) {
        C0091p r02 = new C0091p(r6, 26);
        C0091p r12 = new C0091p(r6, 26);
        this.f16890e = 50;
        this.f16887b = r42;
        this.f16886a = new p0(26, this, r52, false);
        this.f16888c = r02;
        this.f16889d = r12;
    }
}
