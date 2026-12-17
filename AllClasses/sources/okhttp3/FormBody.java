package okhttp3;

import Y5.h;
import java.util.ArrayList;
import okhttp3.MediaType;

/* loaded from: classes.dex */
public final class FormBody extends RequestBody {

    /* renamed from: a, reason: collision with root package name */
    public static final MediaType f14224a = null;

    public static final class Builder {
        public Builder() {
            new ArrayList();
            new ArrayList();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        MediaType.f14252c.getClass();
        f14224a = MediaType.Companion.a("application/x-www-form-urlencoded");
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return f14224a;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(h r12) {
        throw null;
    }
}
