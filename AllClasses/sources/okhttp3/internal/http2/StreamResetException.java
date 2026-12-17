package okhttp3.internal.http2;

import java.io.IOException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class StreamResetException extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final ErrorCode f14712a;

    public StreamResetException(ErrorCode r22) {
        l.g(r22, "errorCode");
        super(l.k(r22, "stream was reset: "));
        this.f14712a = r22;
    }
}
