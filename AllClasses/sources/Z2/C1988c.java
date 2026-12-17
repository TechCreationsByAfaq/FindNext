package z2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.common.internal.C0874i;
import com.google.android.gms.common.internal.C0889y;
import com.google.android.gms.internal.base.zaf;

/* renamed from: z2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1988c extends AbstractC0877l {

    /* renamed from: a, reason: collision with root package name */
    public final C0889y f17135a;

    public C1988c(Context r8, Looper r9, C0874i r10, C0889y r11, InterfaceC0848h r12, InterfaceC0858s r13) {
        super(r8, r9, 270, r10, r12, r13);
        this.f17135a = r11;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final IInterface createServiceInterface(IBinder r42) {
        if (r42 != null) goto L4;
        return null;
    L4:
        IInterface r12 = r42.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if ((r12 instanceof C1986a) == false) goto L8;
        return (C1986a) r12;
    L8:
        return new C1986a(r42, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final com.google.android.gms.common.c[] getApiFeatures() {
        return zaf.zab;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Bundle getGetServiceRequestExtraArgs() {
        C0889y r02 = this.f17135a;
        r02.getClass();
        Bundle r12 = new Bundle();
        String r03 = r02.f10450a;
        if (r03 == null) goto L5;
        r12.putString("api", r03);
    L5:
        return r12;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean getUseDynamicLookup() {
        return true;
    }
}
