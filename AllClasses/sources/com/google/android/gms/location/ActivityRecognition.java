package com.google.android.gms.location;

import Q2.InterfaceC0446a;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.i;
import com.google.android.gms.internal.location.zzaf;
import com.google.android.gms.internal.location.zzaj;

/* loaded from: classes.dex */
public class ActivityRecognition {

    @Deprecated
    public static final i API = null;

    @Deprecated
    public static final InterfaceC0446a ActivityRecognitionApi = null;

    static {
        API = zzaj.zzb;
        ActivityRecognitionApi = new zzaf();
    }

    private ActivityRecognition() {
    }

    public static ActivityRecognitionClient getClient(Activity r12) {
        return new zzaj(r12);
    }

    public static ActivityRecognitionClient getClient(Context r12) {
        return new zzaj(r12);
    }
}
