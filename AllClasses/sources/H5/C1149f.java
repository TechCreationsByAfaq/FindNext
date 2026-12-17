package h5;

import Y5.B;
import Y5.t;
import Y5.z;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: h5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1149f implements z {

    /* renamed from: a, reason: collision with root package name */
    public final t f12277a;

    /* renamed from: b, reason: collision with root package name */
    public int f12278b;

    /* renamed from: c, reason: collision with root package name */
    public byte f12279c;

    /* renamed from: d, reason: collision with root package name */
    public int f12280d;

    /* renamed from: e, reason: collision with root package name */
    public int f12281e;

    /* renamed from: f, reason: collision with root package name */
    public short f12282f;

    public C1149f(t r12) {
        this.f12277a = r12;
    }

    @Override // Y5.z
    public final B a() {
        return this.f12277a.f7580a.a();
    }

    @Override // Y5.z
    public final long g(long r10, Y5.g r12) {
    L3:
        int r22 = this.f12281e;
        t r32 = this.f12277a;
        if (r22 != 0) goto L19;
        r32.r(this.f12282f);
        this.f12282f = 0;
        if ((this.f12279c & 4) != 0) goto L7;
        int r23 = this.f12280d;
        int r42 = j.a(r32);
        this.f12281e = r42;
        this.f12278b = r42;
        byte r43 = (byte) (r32.d() & 255);
        this.f12279c = (byte) (r32.d() & 255);
        Logger r52 = j.f12294a;
        if (r52.isLoggable(Level.FINE) == false) goto L11;
        r52.fine(AbstractC1150g.a(true, this.f12280d, this.f12278b, r43, this.f12279c));
    L11:
        int r33 = r32.k() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        this.f12280d = r33;
        if (r43 != 9) goto L17;
        if (r33 == r23) goto L3;
        j.c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    L17:
        j.c("%s != TYPE_CONTINUATION", new Object[]{Byte.valueOf(r43)});
        throw null;
    L7:
        return -1;
    L19:
        long r102 = r32.g(Math.min(r10, r22), r12);
        if (r102 != (-1)) goto L22;
        return -1;
    L22:
        this.f12281e -= (int) r102;
        return r102;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
