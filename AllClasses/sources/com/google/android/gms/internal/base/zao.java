package com.google.android.gms.internal.base;

import D3.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import g1.AbstractC1126h;

/* loaded from: classes.dex */
public final class zao extends AbstractC1126h {
    @ResultIgnorabilityUnspecified
    @Deprecated
    public static Intent zaa(Context r22, BroadcastReceiver r32, IntentFilter r42) {
        if (zan.zaa() == false) goto L11;
        if (true == zan.zaa()) goto L7;
        int r02 = 0;
    L9:
        return i.f(r22, r32, r42, r02);
    L7:
        r02 = 2;
        goto L9
    L11:
        return r22.registerReceiver(r32, r42);
    }
}
