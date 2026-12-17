package d2;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final long f11104a;

    public n(long r12) {
        this.f11104a = r12;
    }

    public static n a(BufferedReader r32) {
        JsonReader r02 = new JsonReader(r32);
        r02.beginObject();     // Catch: Throwable -> L13
    L5:
        if (r02.hasNext() == false) goto L20;
        if (r02.nextName().equals("nextRequestWaitMillis") == true) goto L9;
        r02.skipValue();     // Catch: Throwable -> L13
        goto L5
    L9:
        if (r02.peek() != JsonToken.STRING) goto L15;
        n r33 = new n(Long.parseLong(r02.nextString()));     // Catch: Throwable -> L13
        r02.close();
        return r33;
    L15:
        n r34 = new n(r02.nextLong());     // Catch: Throwable -> L13
        r02.close();
        return r34;
    L20:
        throw new IOException("Response is missing nextRequestWaitMillis field.");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r02.close();
        throw th;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof n) == false) goto L12;
        long r32 = ((n) r8).f11104a;
        if (this.f11104a != r32) goto L11;
        return true;
    L11:
        return false;
    L12:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f11104a;
        return ((int) ((r12 >>> 32) ^ r12)) ^ 1000003;
    }

    public final String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f11104a + "}";
    }
}
