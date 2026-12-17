package androidx.credentials.playservices;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.jvm.internal.l;
import y1.BinderC1956a;

/* loaded from: classes.dex */
public final class CredentialProviderMetadataHolder extends Service {

    /* renamed from: a, reason: collision with root package name */
    public final BinderC1956a f9147a;

    public CredentialProviderMetadataHolder() {
        this.f9147a = new BinderC1956a();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent r22) {
        l.g(r22, "intent");
        return this.f9147a;
    }
}
