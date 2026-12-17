package I1;

import android.os.Trace;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2956a;

    public /* synthetic */ m() {
        this.f2956a = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f2956a) {
            case 0: goto L15;
            default: goto L4;
        };
    L4:
        return;
    L15:
        int r12 = n1.m.f13615a;     // Catch: Throwable -> L9
        Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");     // Catch: Throwable -> L9
        if (j.c() == false) goto L11;
        j.a().d();     // Catch: Throwable -> L9
    L11:
        Trace.endSection();
        return;
    L9:
        th = move-exception;
        int r13 = n1.m.f13615a;
        Trace.endSection();
        throw th;
    }

    public m(C2.f r12, int r22) {
        this.f2956a = 1;
    }

    private final void a() {
    }
}
