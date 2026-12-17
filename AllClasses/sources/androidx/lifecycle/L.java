package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.N;

/* loaded from: classes.dex */
public abstract class L {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity r12, EnumC0698n r22) {
        kotlin.jvm.internal.l.g(r22, "event");
        if ((r12 instanceof InterfaceC0703t) == false) goto L8;
        C0705v r13 = ((InterfaceC0703t) r12).h();
        if ((r13 instanceof C0705v) == false) goto L9;
        r13.d(r22);
        return;
    L9:
        return;
    }

    public static void b(Activity r32) {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        N.a.Companion.getClass();
        X5.a.d(r32, new N.a());
    L5:
        FragmentManager r33 = r32.getFragmentManager();
        if (r33.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") != null) goto L9;
        r33.beginTransaction().add(new N(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
        r33.executePendingTransactions();
        return;
    }
}
