package x2;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0865z;
import com.google.android.gms.common.internal.I;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: x2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1931c implements Runnable {

    /* renamed from: c, reason: collision with root package name */
    public static final A2.a f16833c = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f16834a;

    /* renamed from: b, reason: collision with root package name */
    public final C0865z f16835b;

    static {
        f16833c = new A2.a("RevokeAccessOperation", new String[0]);
    }

    public RunnableC1931c(String r22) {
        I.e(r22);
        this.f16834a = r22;
        this.f16835b = new C0865z(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        A2.a r02 = f16833c;
        Status r32 = Status.f10160l;
        HttpURLConnection r22 = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f16834a).openConnection();     // Catch: Exception -> L9 IOException -> L11
        r22.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");     // Catch: Exception -> L9 IOException -> L11
        int r23 = r22.getResponseCode();     // Catch: Exception -> L9 IOException -> L11
        if (r23 != 200) goto L6;
        r32 = Status.f10158e;     // Catch: Exception -> L9 IOException -> L11
    L7:
        r02.a("Response Code: " + r23, new Object[0]);     // Catch: Exception -> L9 IOException -> L11
    L15:
        this.f16835b.setResult(r32);
        return;
    L6:
        r02.c("Unable to revoke access!", new Object[0]);     // Catch: Exception -> L9 IOException -> L11
    L11:
        e = move-exception;
        r02.c("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
    L9:
        e = move-exception;
        r02.c("Exception when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
        goto L15
    }
}
