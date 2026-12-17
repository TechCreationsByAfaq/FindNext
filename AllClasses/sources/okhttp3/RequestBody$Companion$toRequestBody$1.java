package okhttp3;

import Y5.h;
import Y5.j;
import Y5.s;

/* loaded from: classes.dex */
public final class RequestBody$Companion$toRequestBody$1 extends RequestBody {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaType f14335a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f14336b;

    public RequestBody$Companion$toRequestBody$1(MediaType r12, j r22) {
        this.f14335a = r12;
        this.f14336b = r22;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.f14336b.c();
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f14335a;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(h r22) {
        s r23 = (s) r22;
        r23.c(this.f14336b);
    }
}
