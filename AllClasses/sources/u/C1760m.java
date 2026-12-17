package u;

import S.C0464d;
import S.C0467e0;
import S.Q0;

/* renamed from: u.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1760m implements Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final m0 f15789a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f15790b;

    /* renamed from: c, reason: collision with root package name */
    public r f15791c;

    /* renamed from: d, reason: collision with root package name */
    public long f15792d;

    /* renamed from: e, reason: collision with root package name */
    public long f15793e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15794f;

    public /* synthetic */ C1760m(m0 r10, Object r11, r r12, int r13) {
        if ((r13 & 4) == 0) goto L5;
        r12 = null;
    L5:
        this(r10, r11, r12, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Object b() {
        return this.f15789a.f15796b.invoke(this.f15791c);
    }

    @Override // S.Q0
    public final Object getValue() {
        return this.f15790b.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f15790b.getValue() + ", velocity=" + b() + ", isRunning=" + this.f15794f + ", lastFrameTimeNanos=" + this.f15792d + ", finishedTimeNanos=" + this.f15793e + ')';
    }

    public C1760m(m0 r22, Object r32, r r42, long r52, long r7, boolean r9) {
        this.f15789a = r22;
        this.f15790b = C0464d.M(r32, S.Q.f6396f);
        if (r42 == null) goto L5;
        r r23 = AbstractC1751d.h(r42);
    L6:
        this.f15791c = r23;
        this.f15792d = r52;
        this.f15793e = r7;
        this.f15794f = r9;
        return;
    L5:
        r23 = (r) r22.f15795a.invoke(r32);
        r23.d();
        goto L6
    }
}
