package S0;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Choreographer f6649a;

    public /* synthetic */ G(Choreographer r12) {
        this.f6649a = r12;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r32) {
        H r02 = new H(r32, 0);
        this.f6649a.postFrameCallback(r02);
    }
}
