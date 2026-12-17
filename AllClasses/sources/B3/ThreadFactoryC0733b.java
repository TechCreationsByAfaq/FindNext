package b3;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: b3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC0733b implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ThreadFactory f9541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9542b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f9543c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f9544d;

    public ThreadFactoryC0733b(ThreadFactory r12, String r22, AtomicLong r32, Boolean r42) {
        this.f9541a = r12;
        this.f9542b = r22;
        this.f9543c = r32;
        this.f9544d = r42;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r52) {
        Thread r53 = this.f9541a.newThread(r52);
        Objects.requireNonNull(r53);
        String r02 = this.f9542b;
        if (r02 == null) goto L5;
        AtomicLong r12 = this.f9543c;
        Objects.requireNonNull(r12);
        r53.setName(String.format(Locale.ROOT, r02, new Object[]{Long.valueOf(r12.getAndIncrement())}));
    L5:
        Boolean r03 = this.f9544d;
        if (r03 == null) goto L8;
        r53.setDaemon(r03.booleanValue());
    L8:
        return r53;
    }
}
