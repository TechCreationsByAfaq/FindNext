package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInstaller;
import android.os.Bundle;
import android.os.UserManager;
import com.google.android.gms.common.internal.I;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f10320a = null;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f10321b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f10322c = false;

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f10323d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f10324e = 0;

    static {
        f10320a = new AtomicBoolean();
        f10323d = new AtomicBoolean();
    }

    public static boolean a(Context r52, String r6) {
        boolean r02 = r6.equals("com.google.android.gms");
        Iterator<PackageInstaller.SessionInfo> r22 = r52.getPackageManager().getPackageInstaller().getAllSessions().iterator();
    L6:
        if (r22.hasNext() == false) goto L10;
        if (r6.equals(r22.next().getAppPackageName()) == false) goto L6;
        return true;
    L10:
        ApplicationInfo r62 = r52.getPackageManager().getApplicationInfo(r6, 8192);
        if (r02 == false) goto L15;
        return r62.enabled;
    L15:
        if (r62.enabled == false) goto L22;
        Object r63 = r52.getSystemService("user");
        I.g(r63);
        Bundle r53 = ((UserManager) r63).getApplicationRestrictions(r52.getPackageName());
        if (r53 != null) goto L19;
    L21:
        return true;
    L19:
        if ("true".equals(r53.getString("restricted_profile")) == false) goto L21;
    L22:
        return false;
    }
}
