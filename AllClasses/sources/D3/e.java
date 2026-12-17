package D3;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class e implements g, h {

    /* renamed from: a, reason: collision with root package name */
    public final k3.m f1574a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f1575b;

    /* renamed from: c, reason: collision with root package name */
    public final E3.b f1576c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f1577d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f1578e;

    public e(Context r42, String r52, Set r6, E3.b r7, Executor r8) {
        this.f1574a = new k3.m(new c(0, r42, r52));
        this.f1577d = r6;
        this.f1578e = r8;
        this.f1576c = r7;
        this.f1575b = r42;
    }

    public final void a() {
        if (this.f1577d.size() > 0) goto L7;
        Tasks.forResult(null);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 24) goto L9;
        boolean r02 = n1.n.a(this.f1575b);
    L10:
        if (r02 == true) goto L13;
        Tasks.forResult(null);
        return;
    L13:
        d r03 = new d(this, 1);
        Tasks.call(this.f1578e, r03);
        return;
    L9:
        r02 = true;
        goto L10
    }
}
