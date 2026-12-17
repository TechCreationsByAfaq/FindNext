package okhttp3;

import W3.a;
import Y5.h;
import Y5.j;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.l;
import okhttp3.MediaType;

/* loaded from: classes.dex */
public final class MultipartBody extends RequestBody {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f14257a = 0;

    public static final class Builder {
        public Builder() {
            String r02 = UUID.randomUUID().toString();
            l.f(r02, "randomUUID().toString()");
            j r12 = j.f7556d;
            a.g(r02);
            int r03 = MultipartBody.f14257a;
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

    public static final class Part {

        public static final class Companion {
            public /* synthetic */ Companion(int r12) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
        }
    }

    static {
        new Companion(0);
        MediaType.f14252c.getClass();
        MediaType.Companion.a("multipart/mixed");
        MediaType.Companion.a("multipart/alternative");
        MediaType.Companion.a("multipart/digest");
        MediaType.Companion.a("multipart/parallel");
        MediaType.Companion.a("multipart/form-data");
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return null;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(h r12) {
        throw null;
    }
}
