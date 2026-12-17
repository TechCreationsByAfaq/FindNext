package okhttp3.internal.concurrent;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class Task {

    /* renamed from: a, reason: collision with root package name */
    public final String f14393a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14394b;

    /* renamed from: c, reason: collision with root package name */
    public TaskQueue f14395c;

    /* renamed from: d, reason: collision with root package name */
    public long f14396d;

    public Task(String r22, boolean r32) {
        l.g(r22, "name");
        this.f14393a = r22;
        this.f14394b = r32;
        this.f14396d = -1;
    }

    public abstract long a();

    public final String toString() {
        return this.f14393a;
    }
}
