package androidx.lifecycle;

/* renamed from: androidx.lifecycle.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0709z {

    /* renamed from: a, reason: collision with root package name */
    public final B f9422a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9423b;

    /* renamed from: c, reason: collision with root package name */
    public int f9424c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f9425d;

    public AbstractC0709z(A r12, B r22) {
        this.f9425d = r12;
        this.f9424c = -1;
        this.f9422a = r22;
    }

    public final void a(boolean r6) {
        if (r6 != this.f9423b) goto L5;
        return;
    L5:
        this.f9423b = r6;
        if (r6 == false) goto L8;
        int r62 = 1;
    L9:
        A r12 = this.f9425d;
        int r22 = r12.f9311c;
        r12.f9311c = r62 + r22;
        if (r12.f9312d == true) goto L33;
        r12.f9312d = true;
    L38:
        int r32 = r12.f9311c;     // Catch: Throwable -> L26
        if (r22 == r32) goto L31;
        if (r22 != 0) goto L19;
        if (r32 <= 0) goto L19;
        boolean r42 = true;
    L20:
        if (r22 <= 0) goto L23;
        if (r32 != 0) goto L23;
        boolean r23 = true;
    L24:
        if (r42 == false) goto L28;
        r12.e();     // Catch: Throwable -> L26
    L30:
        r22 = r32;
        goto L38
    L28:
        if (r23 == false) goto L30;
        r12.f();     // Catch: Throwable -> L26
    L23:
        r23 = false;
    L19:
        r42 = false;
        goto L20
    L31:
        r12.f9312d = false;
    L26:
        th = move-exception;
        r12.f9312d = false;
        throw th;
    L33:
        if (this.f9423b == false) goto L44;
        r12.c(this);
        return;
    L44:
        return;
    L8:
        r62 = -1;
        goto L9
    }

    public void g() {
    }

    public boolean i(InterfaceC0703t r12) {
        return false;
    }

    public abstract boolean j();
}
