package g1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: g1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1125g {
    public static Intent a(Context r02, BroadcastReceiver r12, IntentFilter r22, String r32, Handler r42, int r52) {
        return r02.registerReceiver(r12, r22, r32, r42, r52);
    }
}
