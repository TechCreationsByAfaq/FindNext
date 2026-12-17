package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import p5.C1553s;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements W1.b {
    public ProcessLifecycleInitializer() {
    }

    @Override // W1.b
    public final Object create(Context r52) {
        kotlin.jvm.internal.l.g(r52, "context");
        W1.a r02 = W1.a.c(r52);
        kotlin.jvm.internal.l.f(r02, "getInstance(context)");
        if (r02.f7176b.contains(ProcessLifecycleInitializer.class) == false) goto L11;
        if (AbstractC0701q.f9407a.getAndSet(true) == true) goto L8;
        Context r03 = r52.getApplicationContext();
        kotlin.jvm.internal.l.e(r03, "null cannot be cast to non-null type android.app.Application");
        ((Application) r03).registerActivityLifecycleCallbacks(new C0700p());
    L8:
        F r04 = F.f9317n;
        r04.getClass();
        r04.f9322e = new Handler();
        r04.f9323f.d(EnumC0698n.ON_CREATE);
        Context r53 = r52.getApplicationContext();
        kotlin.jvm.internal.l.e(r53, "null cannot be cast to non-null type android.app.Application");
        ((Application) r53).registerActivityLifecycleCallbacks(new E(r04));
        return r04;
    L11:
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }

    @Override // W1.b
    public final List dependencies() {
        return C1553s.f14914a;
    }
}
