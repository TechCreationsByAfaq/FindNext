package I1;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2934a;

    public /* synthetic */ a(String r12) {
        this.f2934a = r12;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r32) {
        Thread r02 = new Thread(r32, this.f2934a);
        r02.setPriority(10);
        return r02;
    }
}
