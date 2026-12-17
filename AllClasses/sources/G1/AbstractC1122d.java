package g1;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: g1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1122d {
    public static Intent a(Context r6, BroadcastReceiver r7, IntentFilter r8, String r9, Handler r10, int r11) {
        if ((r11 & 4) == 0) goto L8;
        if (r9 != null) goto L8;
        return r6.registerReceiver(r7, r8, AbstractC1126h.obtainAndCheckReceiverPermission(r6), r10);
    L8:
        return r6.registerReceiver(r7, r8, r9, r10, r11 & 1);
    }

    public static ComponentName b(Context r02, Intent r12) {
        return r02.startForegroundService(r12);
    }
}
