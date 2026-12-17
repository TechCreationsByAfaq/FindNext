package okhttp3;

import Y5.B;
import Y5.d;
import Y5.h;
import Y5.q;
import Y5.s;
import java.io.File;
import java.io.FileInputStream;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import u4.c;

/* loaded from: classes.dex */
public final class RequestBody$Companion$asRequestBody$1 extends RequestBody {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaType f14333a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f14334b;

    public RequestBody$Companion$asRequestBody$1(MediaType r12, File r22) {
        this.f14333a = r12;
        this.f14334b = r22;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.f14334b.length();
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return this.f14333a;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(h r52) {
        Logger r02 = q.f7575a;
        File r12 = this.f14334b;
        l.g(r12, "<this>");
        int r32 = 1;
        d r03 = new d(r32, new FileInputStream(r12), B.f7529d);
        ((s) r52).j(r03);     // Catch: Throwable -> L6
        c.b(r03, null);
        return;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        c.b(r03, th);
        throw th;
    }
}
