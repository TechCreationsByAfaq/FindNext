package M3;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import k3.m;
import l0.AbstractC1295x;
import l3.ThreadFactoryC1299a;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements E3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4052a;

    public /* synthetic */ h(int r12) {
        this.f4052a = r12;
    }

    @Override // E3.b
    public final Object get() {
        switch(this.f4052a) {
            case 0: goto L17;
            case 1: goto L16;
            case 2: goto L19;
            case 3: goto L10;
            case 4: goto L8;
            case 5: goto L6;
            default: goto L4;
        };
    L4:
        m r22 = ExecutorsRegistrar.f10677a;
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC1299a("Firebase Scheduler", 0, null));
    L6:
        m r02 = ExecutorsRegistrar.f10677a;
        return new l3.g(Executors.newCachedThreadPool(new ThreadFactoryC1299a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f10680d.get());
    L8:
        m r12 = ExecutorsRegistrar.f10677a;
        return new l3.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ThreadFactoryC1299a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f10680d.get());
    L10:
        m r03 = ExecutorsRegistrar.f10677a;
        StrictMode.ThreadPolicy.Builder r04 = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int r13 = Build.VERSION.SDK_INT;
        r04.detectResourceMismatches();
        if (r13 < 26) goto L14;
        AbstractC1295x.g(r04);
    L14:
        return new l3.g(Executors.newFixedThreadPool(4, new ThreadFactoryC1299a("Firebase Background", 10, r04.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f10680d.get());
    L17:
        Random r05 = j.j;
        return null;
    L19:
        return null;
    L16:
        return Collections.emptySet();
    }
}
