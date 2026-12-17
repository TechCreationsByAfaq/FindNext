package Y3;

import com.google.android.gms.common.internal.I;
import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f7518b;

    public /* synthetic */ o(Runnable r12, int r22) {
        this.f7517a = r22;
        this.f7518b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f7517a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        Deque r02 = (Deque) h.f7503b.get();
        I.g(r02);
        Runnable r12 = this.f7518b;
        r02.add(r12);
        if (r02.size() > 1) goto L8;
    L6:
        r12.run();
        r02.removeFirst();
        r12 = (Runnable) r02.peekFirst();
        if (r12 != null) goto L6;
        return;
    L8:
        return;
    L9:
        h.f7503b.set(new ArrayDeque());
        this.f7518b.run();
    }
}
