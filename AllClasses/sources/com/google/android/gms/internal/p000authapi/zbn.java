package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.internal.I;
import q2.C1570a;

/* loaded from: classes.dex */
public final class zbn {
    public static PendingIntent zba(Context r22, C1570a r32, HintRequest r42, String r52) {
        I.h(r22, "context must not be null");
        I.h(r42, "request must not be null");
        if (TextUtils.isEmpty(r52) == false) goto L5;
        r52 = zbbj.zba();
    L6:
        Intent r33 = new Intent("com.google.android.gms.auth.api.credentials.PICKER").setPackage("com.google.android.gms").putExtra("claimedCallingPackage", null).putExtra("logSessionId", r52);
        Parcel r53 = Parcel.obtain();
        r42.writeToParcel(r53, 0);
        byte[] r43 = r53.marshall();
        r53.recycle();
        r33.putExtra("com.google.android.gms.credentials.HintRequest", r43);
        return PendingIntent.getActivity(r22, 2000, r33, zbbk.zba | 134217728);
    L5:
        I.g(r52);
        goto L6
    }
}
