package Y3;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.internal.C0879n;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final C0879n f7495a = null;

    static {
        f7495a = new C0879n("CommonUtils", "");
    }

    public static String a(Context r32) {
        return String.valueOf(r32.getPackageManager().getPackageInfo(r32.getPackageName(), 0).versionCode);
    L4:
        e = move-exception;
        String r33 = "Exception thrown when trying to get app version ".concat(e.toString());
        C0879n r02 = f7495a;
        if (Log.isLoggable(r02.f10424a, 6) == false) goto L12;
        String r03 = r02.f10425b;
        if (r03 == null) goto L11;
        r33 = r03.concat(r33);
    L11:
        Log.e("CommonUtils", r33);
    L12:
        return "";
    }
}
