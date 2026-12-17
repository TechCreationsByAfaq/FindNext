package D3;

import B3.G;
import android.content.Context;
import c3.C0794f;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;
import k3.r;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements k3.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f1568b;

    public /* synthetic */ b(r r12, int r22) {
        this.f1567a = r22;
        this.f1568b = r12;
    }

    @Override // k3.d
    public final Object e(G r8) {
        switch(this.f1567a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return RemoteConfigRegistrar.a(this.f1568b, r8);
    L7:
        return new e((Context) r8.b(Context.class), ((C0794f) r8.b(C0794f.class)).e(), r8.r(f.class), r8.h(L3.b.class), (Executor) r8.g(this.f1568b));
    }
}
