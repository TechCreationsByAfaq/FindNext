package U2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;

/* loaded from: classes.dex */
public final class a extends AbstractC0877l implements com.google.android.gms.common.api.g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7031a;

    /* renamed from: b, reason: collision with root package name */
    public final C0874i f7032b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f7033c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f7034d;

    public a(Context r8, Looper r9, C0874i r10, Bundle r11, n r12, o r13) {
        super(r8, r9, 44, r10, r12, r13);
        this.f7031a = true;
        this.f7032b = r10;
        this.f7033c = r11;
        this.f7034d = r10.g;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final IInterface createServiceInterface(IBinder r42) {
        if (r42 != null) goto L4;
        return null;
    L4:
        IInterface r12 = r42.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if ((r12 instanceof d) == false) goto L8;
        return (d) r12;
    L8:
        return new d(r42, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Bundle getGetServiceRequestExtraArgs() {
        C0874i r02 = this.f7032b;
        String r12 = r02.f10396d;
        boolean r13 = getContext().getPackageName().equals(r12);
        Bundle r22 = this.f7033c;
        if (r13 == true) goto L5;
        r22.putString("com.google.android.gms.signin.internal.realClientPackageName", r02.f10396d);
    L5:
        return r22;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final boolean requiresSignIn() {
        return this.f7031a;
    }
}
