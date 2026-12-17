package com.google.android.play.core.integrity;

import T3.A;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class aj {

    /* renamed from: a, reason: collision with root package name */
    final V2.e f10540a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.z f10541b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10542c;

    /* renamed from: d, reason: collision with root package name */
    private final at f10543d;

    /* renamed from: e, reason: collision with root package name */
    private final k f10544e;

    public aj(Context r7, V2.z r8, at r9, k r10) {
        this.f10542c = r7.getPackageName();
        this.f10541b = r8;
        this.f10543d = r9;
        this.f10544e = r10;
        V2.z r92 = V2.g.f7118a;
        if (r7.getPackageManager().getApplicationInfo(com.google.android.gms.common.d.GOOGLE_PLAY_STORE_PACKAGE, 0).enabled == false) goto L10;
        if (V2.g.a(r7.getPackageManager().getPackageInfo(com.google.android.gms.common.d.GOOGLE_PLAY_STORE_PACKAGE, 64).signatures) == false) goto L10;
        this.f10540a = new V2.e(r7, r8, "IntegrityService", ak.f10545a, ae.f10525a);
        return;
    L10:
        Object[] r72 = new Object[0];
        r8.getClass();
        if (Log.isLoggable("PlayCore", 6) == false) goto L13;
        Log.e("PlayCore", V2.z.c(r8.f7127a, "Phonesky is not installed.", r72));
    L13:
        this.f10540a = null;
    }

    public static Bundle a(aj r22, byte[] r32, Long r42, Parcelable r52) {
        Bundle r53 = new Bundle();
        r53.putString("package.name", r22.f10542c);
        r53.putByteArray("nonce", r32);
        r53.putInt("playcore.integrity.version.major", 1);
        r53.putInt("playcore.integrity.version.minor", 3);
        r53.putInt("playcore.integrity.version.patch", 0);
        if (r42 == null) goto L5;
        r53.putLong("cloud.prj", r42.longValue());
    L5:
        ArrayList r23 = new ArrayList();
        r23.add(new V2.m(3, System.currentTimeMillis()));
        r53.putParcelableArrayList("event_timestamps", new ArrayList(A.l(r23)));
        return r53;
    }

    public static /* bridge */ /* synthetic */ k d(aj r02) {
        return r02.f10544e;
    }

    public static /* bridge */ /* synthetic */ at e(aj r02) {
        return r02.f10543d;
    }

    public static /* bridge */ /* synthetic */ V2.z f(aj r02) {
        return r02.f10541b;
    }

    public static /* bridge */ /* synthetic */ String g(aj r02) {
        return r02.f10542c;
    }

    public final Task b(Activity r11, Bundle r12) {
        if (this.f10540a == null) goto L5;
        int r7 = r12.getInt("dialog.intent.type");
        this.f10541b.b("requestAndShowDialog(%s, %s)", new Object[]{this.f10542c, Integer.valueOf(r7)});
        TaskCompletionSource r02 = new TaskCompletionSource();
        this.f10540a.c(new ag(this, r02, r12, r11, r02, r7), r02);
        return r02.getTask();
    L5:
        return Tasks.forException(new IntegrityServiceException(-2, null));
    }

    public final Task c(IntegrityTokenRequest r12) {
        if (this.f10540a == null) goto L5;
        byte[] r52 = Base64.decode(r12.nonce(), 10);     // Catch: IllegalArgumentException -> L12
        Long r6 = r12.cloudProjectNumber();
        if ((r12 instanceof ao) == false) goto L10;
        ao r02 = (ao) r12;
    L10:
        this.f10541b.b("requestIntegrityToken(%s)", new Object[]{r12});
        TaskCompletionSource r03 = new TaskCompletionSource();
        this.f10540a.c(new af(this, r03, r52, r6, null, r03, r12), r03);
        return r03.getTask();
    L12:
        e = move-exception;
        return Tasks.forException(new IntegrityServiceException(-13, e));
    L5:
        return Tasks.forException(new IntegrityServiceException(-2, null));
    }
}
