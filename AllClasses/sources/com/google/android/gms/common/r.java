package com.google.android.gms.common;

import android.content.Context;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final n f10471a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final n f10472b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Context f10473c;

    static {
        new n(o.c("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new n(o.c("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new n(o.c("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new n(o.c("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        f10471a = new n(o.c("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        f10472b = new n(o.c("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
    }

    public static synchronized void a(Context r22) {
        monitor-enter(r.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f10473c != null) goto L14;
        if (r22 == null) goto L12;
        f10473c = r22.getApplicationContext();     // Catch: Throwable -> L10
        monitor-exit(r.class);
        return;
    L12:
        monitor-exit(r.class);
        return;
    L14:
        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");     // Catch: Throwable -> L10
        monitor-exit(r.class);
    }
}
