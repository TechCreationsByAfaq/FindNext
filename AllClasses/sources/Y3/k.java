package Y3;

import android.content.Context;
import java.util.UUID;
import k3.C1266a;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final k3.b f7510b = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f7511a;

    static {
        C1266a r02 = k3.b.a(k.class);
        r02.a(k3.i.b(g.class));
        r02.a(k3.i.b(Context.class));
        r02.f12920f = d.f7496a;
        f7510b = r02.b();
    }

    public k(Context r12) {
        this.f7511a = r12;
    }

    public final synchronized String a() {
        monitor-enter(this);
        String r02 = this.f7511a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);     // Catch: Throwable -> L10
        if (r02 == null) goto L7;
        monitor-exit(this);
        return r02;
    L7:
        String r03 = UUID.randomUUID().toString();     // Catch: Throwable -> L10
        this.f7511a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", r03).apply();     // Catch: Throwable -> L10
        monitor-exit(this);
        return r03;
    L10:
        th = move-exception;
        throw th;
    }
}
