package com.google.android.play.core.integrity;

import T3.A;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class bn {

    /* renamed from: a, reason: collision with root package name */
    final V2.e f10603a;

    /* renamed from: b, reason: collision with root package name */
    private final V2.z f10604b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10605c;

    /* renamed from: d, reason: collision with root package name */
    private final TaskCompletionSource f10606d;

    /* renamed from: e, reason: collision with root package name */
    private final at f10607e;

    /* renamed from: f, reason: collision with root package name */
    private final k f10608f;

    public bn(Context r9, V2.z r10, at r11, k r12) {
        TaskCompletionSource r02 = new TaskCompletionSource();
        this.f10606d = r02;
        this.f10605c = r9.getPackageName();
        this.f10604b = r10;
        this.f10607e = r11;
        this.f10608f = r12;
        V2.e r112 = new V2.e(r9, r10, "ExpressIntegrityService", bo.f10609a, bd.f10578a);
        this.f10603a = r112;
        be r102 = new be(this, r02, r9);
        r112.a().post(r102);
    }

    public static Bundle a(bn r12, String r22, long r32, long r52, int r7) {
        Bundle r72 = new Bundle();
        r72.putString("package.name", r12.f10605c);
        r72.putLong("cloud.prj", r32);
        r72.putString("nonce", r22);
        r72.putLong("warm.up.sid", r52);
        r72.putInt("playcore.integrity.version.major", 1);
        r72.putInt("playcore.integrity.version.minor", 3);
        r72.putInt("playcore.integrity.version.patch", 0);
        r72.putInt("webview.request.mode", 0);
        ArrayList r13 = new ArrayList();
        r13.add(new V2.m(5, System.currentTimeMillis()));
        r72.putParcelableArrayList("event_timestamps", new ArrayList(A.l(r13)));
        return r72;
    }

    public static Bundle b(bn r22, long r32, int r52) {
        Bundle r53 = new Bundle();
        r53.putString("package.name", r22.f10605c);
        r53.putLong("cloud.prj", r32);
        r53.putInt("playcore.integrity.version.major", 1);
        r53.putInt("playcore.integrity.version.minor", 3);
        r53.putInt("playcore.integrity.version.patch", 0);
        r53.putInt("webview.request.mode", 0);
        ArrayList r23 = new ArrayList();
        r23.add(new V2.m(4, System.currentTimeMillis()));
        r53.putParcelableArrayList("event_timestamps", new ArrayList(A.l(r23)));
        return r53;
    }

    public static /* bridge */ /* synthetic */ TaskCompletionSource f(bn r02) {
        return r02.f10606d;
    }

    public static /* bridge */ /* synthetic */ k g(bn r02) {
        return r02.f10608f;
    }

    public static /* bridge */ /* synthetic */ at h(bn r02) {
        return r02.f10607e;
    }

    public static /* bridge */ /* synthetic */ V2.z i(bn r02) {
        return r02.f10604b;
    }

    public static /* bridge */ /* synthetic */ String j(bn r02) {
        return r02.f10605c;
    }

    public static /* bridge */ /* synthetic */ boolean k(bn r12) {
        if (r12.f10606d.getTask().isSuccessful() == true) goto L5;
        return false;
    L5:
        if (((Integer) r12.f10606d.getTask().getResult()).intValue() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    public final Task c(Activity r10, Bundle r11) {
        int r7 = r11.getInt("dialog.intent.type");
        this.f10604b.b("requestAndShowDialog(%s)", new Object[]{Integer.valueOf(r7)});
        TaskCompletionSource r02 = new TaskCompletionSource();
        this.f10603a.c(new bh(this, r02, r11, r10, r02, r7), r02);
        return r02.getTask();
    }

    public final Task d(String r14, long r15, long r17, int r19) {
        this.f10604b.b("requestExpressIntegrityToken(%s)", new Object[]{Long.valueOf(r17)});
        TaskCompletionSource r11 = new TaskCompletionSource();
        this.f10603a.c(new bg(this, r11, 0, r14, r15, r17, r11), r11);
        return r11.getTask();
    }

    public final Task e(long r10, int r12) {
        this.f10604b.b("warmUpIntegrityToken(%s)", new Object[]{Long.valueOf(r10)});
        TaskCompletionSource r122 = new TaskCompletionSource();
        this.f10603a.c(new bf(this, r122, 0, r10, r122), r122);
        return r122.getTask();
    }
}
