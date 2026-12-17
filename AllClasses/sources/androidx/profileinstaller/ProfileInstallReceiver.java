package androidx.profileinstaller;

import B3.AbstractC0083h;
import U1.c;
import U1.e;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.io.File;
import x2.i;

/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    public ProfileInstallReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r6, Intent r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        String r02 = r7.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(r02) == false) goto L8;
        e.t(r6, new c(), new i(this, 10), true);
        return;
    L8:
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(r02) == false) goto L22;
        Bundle r72 = r7.getExtras();
        if (r72 == null) goto L51;
        String r73 = r72.getString("EXTRA_SKIP_FILE_OPERATION");
        if ("WRITE_SKIP_FILE".equals(r73) == false) goto L19;
        i r74 = new i(this, 10);
        String r03 = r6.getApplicationContext().getPackageName();
        PackageInfo r04 = r6.getPackageManager().getPackageInfo(r03, 0);     // Catch: PackageManager.NameNotFoundException -> L16
        e.e(r04, r6.getFilesDir());
        r74.c(10, null);
        return;
    L16:
        e = move-exception;
        r74.c(7, e);
        return;
    L19:
        if ("DELETE_SKIP_FILE".equals(r73) == false) goto L54;
        new File(r6.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
        Log.d("ProfileInstaller", "RESULT_DELETE_SKIP_FILE_SUCCESS");
        setResultCode(11);
        return;
    L54:
        return;
    L51:
        return;
    L22:
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(r02) == false) goto L28;
        i r62 = new i(this, 10);
        if (Build.VERSION.SDK_INT < 24) goto L26;
        Process.sendSignal(Process.myPid(), 10);
        r62.c(12, null);
        return;
    L26:
        r62.c(13, null);
        return;
    L28:
        if ("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(r02) == false) goto L58;
        Bundle r75 = r7.getExtras();
        if (r75 == null) goto L59;
        String r76 = r75.getString("EXTRA_BENCHMARK_OPERATION");
        i r05 = new i(this, 10);
        if ("DROP_SHADER_CACHE".equals(r76) == false) goto L46;
        int r77 = Build.VERSION.SDK_INT;
        if (r77 < 34) goto L36;
        File r63 = AbstractC0083h.e(r6).getCacheDir();
    L43:
        if (e.c(r63) == false) goto L45;
        r05.c(14, null);
        return;
    L45:
        r05.c(15, null);
        return;
    L36:
        if (r77 < 24) goto L39;
        r63 = AbstractC0083h.e(r6).getCodeCacheDir();
        goto L43
    L39:
        if (r77 != 23) goto L41;
        r63 = r6.getCodeCacheDir();
        goto L43
    L41:
        r63 = r6.getCacheDir();
        goto L43
    L46:
        r05.c(16, null);
        return;
    L59:
        return;
    }
}
