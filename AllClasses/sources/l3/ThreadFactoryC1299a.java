package l3;

import B3.RunnableC0081f;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: l3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC1299a implements ThreadFactory {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f13077e = null;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f13078a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13079b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13080c;

    /* renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f13081d;

    static {
        f13077e = Executors.defaultThreadFactory();
    }

    public ThreadFactoryC1299a(String r22, int r32, StrictMode.ThreadPolicy r42) {
        this.f13078a = new AtomicLong();
        this.f13079b = r22;
        this.f13080c = r32;
        this.f13081d = r42;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r52) {
        Thread r53 = f13077e.newThread(new RunnableC0081f(20, this, r52));
        Locale r02 = Locale.ROOT;
        r53.setName(this.f13079b + " Thread #" + this.f13078a.getAndIncrement());
        return r53;
    }
}
