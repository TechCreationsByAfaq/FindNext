package Q2;

import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f5809a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5810b;

    /* renamed from: c, reason: collision with root package name */
    public long f5811c;

    /* renamed from: d, reason: collision with root package name */
    public long f5812d;

    /* renamed from: e, reason: collision with root package name */
    public long f5813e;

    /* renamed from: f, reason: collision with root package name */
    public int f5814f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5815h;

    /* renamed from: i, reason: collision with root package name */
    public long f5816i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f5817k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f5818l;

    /* renamed from: m, reason: collision with root package name */
    public WorkSource f5819m;

    public q(int r7, long r8) {
        this.f5809a = 102;
        this.f5811c = -1;
        this.f5812d = 0;
        this.f5813e = Long.MAX_VALUE;
        this.f5814f = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.g = 0.0f;
        boolean r42 = true;
        this.f5815h = true;
        this.f5816i = -1;
        this.j = 0;
        this.f5817k = 0;
        this.f5818l = false;
        this.f5819m = null;
        if (r8 >= 0) goto L6;
        r42 = false;
    L6:
        com.google.android.gms.common.internal.I.a("intervalMillis must be greater than or equal to 0", r42);
        this.f5810b = r8;
        C.b(r7);
        this.f5809a = r7;
    }

    public final LocationRequest a() {
        int r22 = this.f5809a;
        long r32 = this.f5810b;
        long r52 = this.f5811c;
        if (r52 != (-1)) goto L6;
        r52 = r32;
    L9:
        long r11 = Math.max(this.f5812d, this.f5810b);
        long r13 = this.f5813e;
        int r15 = this.f5814f;
        float r12 = this.g;
        boolean r9 = this.f5815h;
        long r92 = this.f5816i;
        if (r92 != (-1)) goto L12;
        long r24 = this.f5810b;
    L13:
        long r16 = r24;
        return new LocationRequest(r22, r32, r52, r11, Long.MAX_VALUE, r13, r15, r12, r9, r16, this.j, this.f5817k, this.f5818l, new WorkSource(this.f5819m), null);
    L12:
        r24 = r92;
        goto L13
    L6:
        if (r22 == 105) goto L9;
        r52 = Math.min(r52, r32);
        goto L9
    }

    public final void b(int r52) {
        if (r52 == 0) goto L9;
        if (r52 == 1) goto L9;
        int r22 = 2;
        if (r52 != 2) goto L8;
    L7:
        boolean r32 = true;
    L10:
        com.google.android.gms.common.internal.I.c(r32, "granularity %d must be a Granularity.GRANULARITY_* constant", new Object[]{Integer.valueOf(r22)});
        this.j = r52;
        return;
    L8:
        r22 = r52;
        r32 = false;
    L9:
        r22 = r52;
        goto L7
    }

    public final void c(long r52) {
        boolean r12 = true;
        if (r52 != (-1)) goto L5;
    L8:
        com.google.android.gms.common.internal.I.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", r12);
        this.f5816i = r52;
        return;
    L5:
        if (r52 >= 0) goto L8;
        r12 = false;
        goto L8
    }
}
