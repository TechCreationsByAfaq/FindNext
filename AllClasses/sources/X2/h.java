package x2;

import android.content.Context;
import com.google.android.gms.common.api.internal.C0849i;
import com.google.android.gms.common.api.p;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final A2.a f16848a = null;

    static {
        f16848a = new A2.a("GoogleSignInCommon", new String[0]);
    }

    public static void a(Context r12) {
        i.J(r12).K();
        Set r13 = p.f10312a;
        monitor-enter(r13);
        monitor-exit(r13);     // Catch: Throwable -> L11
        Iterator r14 = r13.iterator();
        if (r14.hasNext() == true) goto L9;
        C0849i.a();
        return;
    L9:
        ((p) r14.next()).getClass();
        throw new UnsupportedOperationException();
    L11:
        th = move-exception;
        throw th;
    }
}
