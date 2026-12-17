package okhttp3.internal.http;

import java.util.ArrayList;
import kotlin.jvm.internal.l;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class RealInterceptorChain implements Interceptor.Chain {

    /* renamed from: a, reason: collision with root package name */
    public final RealCall f14512a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f14513b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14514c;

    /* renamed from: d, reason: collision with root package name */
    public final Exchange f14515d;

    /* renamed from: e, reason: collision with root package name */
    public final Request f14516e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14517f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14518h;

    /* renamed from: i, reason: collision with root package name */
    public int f14519i;

    public RealInterceptorChain(RealCall r22, ArrayList r32, int r42, Exchange r52, Request r6, int r7, int r8, int r9) {
        l.g(r22, "call");
        this.f14512a = r22;
        this.f14513b = r32;
        this.f14514c = r42;
        this.f14515d = r52;
        this.f14516e = r6;
        this.f14517f = r7;
        this.g = r8;
        this.f14518h = r9;
    }

    public static RealInterceptorChain a(RealInterceptorChain r9, int r10, Exchange r11, Request r12, int r13) {
        if ((r13 & 1) == 0) goto L5;
        r10 = r9.f14514c;
    L5:
        int r32 = r10;
        if ((r13 & 2) == 0) goto L8;
        r11 = r9.f14515d;
    L8:
        Exchange r42 = r11;
        if ((r13 & 4) == 0) goto L11;
        r12 = r9.f14516e;
    L11:
        Request r52 = r12;
        l.g(r52, "request");
        ArrayList r22 = r9.f14513b;
        return new RealInterceptorChain(r9.f14512a, r22, r32, r42, r52, r9.f14517f, r9.g, r9.f14518h);
    }

    public final Response b(Request r10) {
        l.g(r10, "request");
        ArrayList r02 = this.f14513b;
        int r12 = r02.size();
        int r22 = this.f14514c;
        if (r22 >= r12) goto L33;
        this.f14519i++;
        Exchange r42 = this.f14515d;
        if (r42 != null) goto L7;
    L15:
        int r6 = r22 + 1;
        RealInterceptorChain r102 = a(this, r6, null, r10, 58);
        Interceptor r23 = (Interceptor) r02.get(r22);
        Response r7 = r23.a(r102);
        if (r7 == null) goto L31;
        if (r42 == null) goto L26;
        if (r6 >= r02.size()) goto L26;
        if (r102.f14519i == 1) goto L26;
        throw new IllegalStateException(("network interceptor " + r23 + " must call proceed() exactly once").toString());
    L26:
        if (r7.f14347l == null) goto L29;
        return r7;
    L29:
        throw new IllegalStateException(("interceptor " + r23 + " returned a response with no body").toString());
    L31:
        throw new NullPointerException("interceptor " + r23 + " returned null");
    L7:
        if (r42.f14422c.b(r10.f14322a) == false) goto L14;
        if (this.f14519i == 1) goto L15;
        throw new IllegalStateException(("network interceptor " + r02.get(r22 - 1) + " must call proceed() exactly once").toString());
    L14:
        throw new IllegalStateException(("network interceptor " + r02.get(r22 - 1) + " must retain the same host and port").toString());
    L33:
        throw new IllegalStateException("Check failed.");
    }
}
