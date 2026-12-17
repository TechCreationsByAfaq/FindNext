package f5;

import O5.K;
import e5.AbstractC1026b;
import java.io.IOException;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Y5.g f12104a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12105b;

    /* renamed from: c, reason: collision with root package name */
    public int f12106c;

    /* renamed from: d, reason: collision with root package name */
    public int f12107d;

    /* renamed from: e, reason: collision with root package name */
    public final v f12108e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12109f;
    public final /* synthetic */ K g;

    public w(K r12, int r22, int r32, v r42) {
        this.g = r12;
        this.f12104a = new Y5.g();
        this.f12109f = false;
        this.f12105b = r22;
        this.f12106c = r32;
        this.f12108e = r42;
    }

    public final int a(int r32) {
        if (r32 > 0) goto L4;
    L8:
        int r02 = this.f12106c + r32;
        this.f12106c = r02;
        return r02;
    L4:
        if ((com.google.android.gms.common.api.f.API_PRIORITY_OTHER - r32) >= this.f12106c) goto L8;
        throw new IllegalArgumentException("Window size overflow for stream: " + this.f12105b);
    }

    public final void b(int r9, Y5.g r10, boolean r11) {
    L2:
        int r02 = Math.min(r9, ((C1117d) this.g.f4659c).f11981b.f11964a.f12292d);
        int r22 = -r02;
        ((w) this.g.f4660d).a(r22);
        a(r22);
        boolean r23 = false;
        if (r10.f7555b != r02) goto L7;
        if (r11 == false) goto L7;
        boolean r12 = true;
    L8:
        ((C1117d) this.g.f4659c).b(r12, this.f12105b, r10, r02);     // Catch: IOException -> L31
        AbstractC1026b r13 = (AbstractC1026b) this.f12108e;
        Object r42 = r13.f11576b;
        monitor-enter(r42);
        v0.c.z("onStreamAllocated was not called, but it seems the stream is active", r13.f11580f);     // Catch: Throwable -> L28
        int r52 = r13.f11579e;     // Catch: Throwable -> L28
        if (r52 >= 32768) goto L14;
        boolean r7 = true;
    L15:
        int r53 = r52 - r02;     // Catch: Throwable -> L28
        r13.f11579e = r53;     // Catch: Throwable -> L28
        if (r53 >= 32768) goto L18;
        boolean r54 = true;
    L19:
        if (r7 == true) goto L22;
        if (r54 == false) goto L22;
        r23 = true;
    L22:
        monitor-exit(r42);     // Catch: Throwable -> L28
        if (r23 == false) goto L25;
        r13.f();
    L25:
        r9 = r9 - r02;
        if (r9 > 0) goto L2;
        return;
    L18:
        r54 = false;
        goto L19
    L14:
        r7 = false;
    L28:
        th = move-exception;
        throw th;
    L7:
        r12 = false;
    L31:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public final void c(int r10, K2.k r11) {
        int r02 = this.f12106c;
        K r12 = this.g;
        int r03 = Math.min(r10, Math.min(r02, ((w) r12.f4660d).f12106c));
        int r32 = 0;
    L3:
        Y5.g r42 = this.f12104a;
        long r52 = r42.f7555b;
        if (r52 <= 0) goto L11;
        if (r03 <= 0) goto L16;
        if (r03 < r52) goto L9;
        int r04 = (int) r52;
        r32 = r32 + r04;
        b(r04, r42, this.f12109f);
    L10:
        r11.f3472a++;
        r03 = Math.min(r10 - r32, Math.min(this.f12106c, ((w) r12.f4660d).f12106c));
        goto L3
    L9:
        r32 = r32 + r03;
        b(r03, r42, false);
        goto L10
    L16:
        return;
    }
}
