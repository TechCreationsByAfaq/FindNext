package B3;

import a2.C0642w0;
import c5.AbstractC0817e;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.geofencing.GeofencingError;
import com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback;
import com.mapbox.common.location.GoogleDeviceLocationProvider;
import com.mapbox.common.module.MapboxHttpClient;
import com.mapbox.maps.MapboxLogger;
import java.util.Set;

/* renamed from: B3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0098x implements OnSuccessListener, k3.d, GeofencingUtilsUserConsentResponseCallback, SuccessContinuation, OnCompleteListener, ObjectConstructor, OnFailureListener, Expected.Transformer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f676a;

    public /* synthetic */ C0098x(int r12) {
        this.f676a = r12;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch(this.f676a) {
            case 18: goto L21;
            case 19: goto L19;
            case 20: goto L17;
            case 21: goto L15;
            case 22: goto L13;
            case 23: goto L11;
            case 24: goto L9;
            case 25: goto L7;
            default: goto L5;
        };
    L5:
        return ConstructorConstructor.t();
    L7:
        return ConstructorConstructor.r();
    L9:
        return ConstructorConstructor.l();
    L11:
        return ConstructorConstructor.b();
    L13:
        return ConstructorConstructor.h();
    L15:
        return ConstructorConstructor.a();
    L17:
        return ConstructorConstructor.j();
    L19:
        return ConstructorConstructor.c();
    L21:
        return ConstructorConstructor.p();
    }

    @Override // k3.d
    public Object e(G r52) {
        switch(this.f676a) {
            case 2: goto L20;
            default: goto L4;
        };
    L4:
        Set r53 = r52.r(L3.a.class);
        L3.c r12 = L3.c.f3526c;
        if (r12 != null) goto L18;
        monitor-enter(L3.c.class);
        r12 = L3.c.f3526c;     // Catch: Throwable -> L11
        if (r12 != null) goto L13;
        r12 = new L3.c(0);     // Catch: Throwable -> L11
        L3.c.f3526c = r12;     // Catch: Throwable -> L11
    L13:
        monitor-exit(L3.c.class);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L18:
        return new L3.b(r53, r12);
    L20:
        return FirebaseInstallationsRegistrar.a(r52);
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public Object invoke(Object r12) {
        return MapboxHttpClient.f((String) r12);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task r42) {
        kotlin.jvm.internal.l.g(r42, "it");
        O5.S r02 = C0642w0.f8650d;
        Boolean r12 = Boolean.FALSE;
        r02.getClass();
        r02.h(null, r12);
        if (r42.isSuccessful() == true) goto L8;
        O5.S r43 = C0642w0.f8649c;
        if (r43.getValue() != null) goto L9;
        r43.h(null, "Stopped locally. The last live report expires within 2 minutes.");
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r22) {
        switch(this.f676a) {
            case 27: goto L6;
            default: goto L4;
        };
    L4:
        GoogleDeviceLocationProvider.f(r22);
        return;
    L6:
        GoogleDeviceLocationProvider.d(r22);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object r12) {
        ((AbstractC0817e) r12).b();
    }

    @Override // com.mapbox.common.geofencing.GeofencingUtilsUserConsentResponseCallback
    public void run(Expected r32) {
        kotlin.jvm.internal.l.g(r32, "result");
        GeofencingError r33 = (GeofencingError) r32.getError();
        if (r33 == null) goto L6;
        MapboxLogger.logW("GeofencingConsent", "Unable to set user consent: " + r33.getType());
        return;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object r12) {
        N3.j r13 = (N3.j) r12;
        return Tasks.forResult(null);
    }
}
