package x0;

import A.F;
import java.util.ArrayList;
import k0.C1243c;
import p5.C1553s;

/* renamed from: x0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1927p {

    /* renamed from: a, reason: collision with root package name */
    public final long f16748a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16749b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16750c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16751d;

    /* renamed from: e, reason: collision with root package name */
    public final float f16752e;

    /* renamed from: f, reason: collision with root package name */
    public final long f16753f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f16754h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16755i;
    public final long j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f16756k;

    /* renamed from: l, reason: collision with root package name */
    public final long f16757l;

    /* renamed from: m, reason: collision with root package name */
    public F f16758m;

    public C1927p(long r52, long r7, long r9, boolean r11, float r12, long r13, long r15, boolean r17, boolean r18, int r19, long r20) {
        this.f16748a = r52;
        this.f16749b = r7;
        this.f16750c = r9;
        this.f16751d = r11;
        this.f16752e = r12;
        this.f16753f = r13;
        this.g = r15;
        this.f16754h = r17;
        this.f16755i = r19;
        this.j = r20;
        this.f16757l = 0;
        F r22 = new F();
        r22.f20a = r18;
        r22.f21b = r18;
        this.f16758m = r22;
    }

    public final void a() {
        F r02 = this.f16758m;
        r02.f21b = true;
        r02.f20a = true;
    }

    public final boolean b() {
        F r02 = this.f16758m;
        if (r02.f21b == false) goto L5;
    L8:
        return true;
    L5:
        if (r02.f20a == true) goto L8;
        return false;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("PointerInputChange(id=");
        r02.append(C1926o.b(this.f16748a));
        r02.append(", uptimeMillis=");
        r02.append(this.f16749b);
        r02.append(", position=");
        r02.append(C1243c.k(this.f16750c));
        r02.append(", pressed=");
        r02.append(this.f16751d);
        r02.append(", pressure=");
        r02.append(this.f16752e);
        r02.append(", previousUptimeMillis=");
        r02.append(this.f16753f);
        r02.append(", previousPosition=");
        r02.append(C1243c.k(this.g));
        r02.append(", previousPressed=");
        r02.append(this.f16754h);
        r02.append(", isConsumed=");
        r02.append(b());
        r02.append(", type=");
        int r22 = this.f16755i;
        if (r22 != 1) goto L5;
        String r12 = "Touch";
    L15:
        r02.append(r12);
        r02.append(", historical=");
        Object r13 = this.f16756k;
        if (r13 != null) goto L18;
        r13 = C1553s.f14914a;
    L18:
        r02.append(r13);
        r02.append(",scrollDelta=");
        r02.append(C1243c.k(this.j));
        r02.append(')');
        return r02.toString();
    L5:
        if (r22 != 2) goto L7;
        r12 = "Mouse";
        goto L15
    L7:
        if (r22 != 3) goto L9;
        r12 = "Stylus";
        goto L15
    L9:
        if (r22 == 4) goto L11;
        r12 = "Unknown";
        goto L15
    L11:
        r12 = "Eraser";
        goto L15
    }

    public C1927p(long r19, long r21, long r23, boolean r25, float r26, long r27, long r29, boolean r31, int r32, ArrayList r33, long r34, long r36) {
        this(r19, r21, r23, r25, r26, r27, r29, r31, false, r32, r34);
        this.f16756k = r33;
        this.f16757l = r36;
    }
}
