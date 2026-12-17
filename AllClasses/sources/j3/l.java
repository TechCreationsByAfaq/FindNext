package j3;

import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final A2.a f12759a = null;

    static {
        f12759a = new A2.a("GetTokenResultFactory", new String[0]);
    }

    public static i3.m a(String r42) {
        Map r02 = k.b(r42);     // Catch: zzaao -> L4
    L6:
        i3.m r12 = new i3.m();
        r12.f12591a = r42;
        r12.f12592b = r02;
        return r12;
    L4:
        e = move-exception;
        A2.a r22 = f12759a;
        r22.b("Error parsing token claims", e, new Object[0]);
        r02 = new HashMap();
        goto L6
    }
}
