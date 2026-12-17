package V2;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f7127a;

    public z(String r52) {
        this.f7127a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(r52);
    }

    public static String c(String r32, String r42, Object... r52) {
        if (r52.length <= 0) goto L9;
        r42 = String.format(Locale.US, r42, r52);     // Catch: IllegalFormatException -> L6
    L6:
        e = move-exception;
        Log.e("PlayCore", "Unable to format ".concat(r42), e);
        r42 = r42 + " [" + TextUtils.join(", ", r52) + "]";
    L9:
        return S0.r.r(r32, " : ", r42);
    }

    public final void a(RemoteException r32, String r42, Object... r52) {
        if (Log.isLoggable("PlayCore", 6) == false) goto L6;
        Log.e("PlayCore", c(this.f7127a, r42, r52), r32);
        return;
    }

    public final void b(String r32, Object... r42) {
        if (Log.isLoggable("PlayCore", 4) == false) goto L6;
        Log.i("PlayCore", c(this.f7127a, r32, r42));
        return;
    }
}
