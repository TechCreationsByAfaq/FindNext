package okhttp3.internal.http;

import Y5.i;
import Y5.t;
import okhttp3.ResponseBody;

/* loaded from: classes.dex */
public final class RealResponseBody extends ResponseBody {

    /* renamed from: b, reason: collision with root package name */
    public final long f14520b;

    /* renamed from: c, reason: collision with root package name */
    public final t f14521c;

    public RealResponseBody(long r12, t r32) {
        this.f14520b = r12;
        this.f14521c = r32;
    }

    @Override // okhttp3.ResponseBody
    public final long b() {
        return this.f14520b;
    }

    @Override // okhttp3.ResponseBody
    public final i c() {
        return this.f14521c;
    }
}
