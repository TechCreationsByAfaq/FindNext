package W5;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7216a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7217b;

    public /* synthetic */ a(String r12, boolean r22) {
        this.f7216a = r12;
        this.f7217b = r22;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r32) {
        byte[] r02 = Util.f14379a;
        String r03 = this.f7216a;
        l.g(r03, "$name");
        Thread r12 = new Thread(r32, r03);
        r12.setDaemon(this.f7217b);
        return r12;
    }
}
