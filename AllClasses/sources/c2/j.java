package C2;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC0877l;
import com.google.android.gms.internal.base.zav;

/* loaded from: classes.dex */
public final class j extends AbstractC0877l {
    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final IInterface createServiceInterface(IBinder r42) {
        if (r42 != null) goto L4;
        return null;
    L4:
        IInterface r12 = r42.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        if ((r12 instanceof e) == false) goto L8;
        return (e) r12;
    L8:
        return new e(r42, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final com.google.android.gms.common.c[] getApiFeatures() {
        return zav.zab;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final String getStartServiceAction() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
