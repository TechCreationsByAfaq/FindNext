package j3;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public static final v f12773a = null;

    /* renamed from: b, reason: collision with root package name */
    public static v f12774b;

    static {
        f12773a = new v();
    }

    public static SharedPreferences a(Context r22, String r32) {
        return r22.getSharedPreferences("com.google.firebase.auth.internal.browserSignInSessionStore." + r32, 0);
    }

    public static void b(SharedPreferences r22) {
        SharedPreferences.Editor r02 = r22.edit();
        Iterator<String> r23 = r22.getAll().keySet().iterator();
    L4:
        if (r23.hasNext() == false) goto L6;
        r02.remove(r23.next());
        goto L4
    L6:
        r02.apply();
    }
}
