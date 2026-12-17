package U1;

import B3.RunnableC0080e;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f6994a;

    /* renamed from: b, reason: collision with root package name */
    public final d f6995b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f6996c;

    /* renamed from: d, reason: collision with root package name */
    public final File f6997d;

    /* renamed from: e, reason: collision with root package name */
    public final String f6998e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6999f;
    public b[] g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f7000h;

    public a(AssetManager r12, Executor r22, d r32, String r42, File r52) {
        this.f6999f = false;
        this.f6994a = r22;
        this.f6995b = r32;
        this.f6998e = r42;
        this.f6997d = r52;
        int r13 = Build.VERSION.SDK_INT;
        byte[] r33 = null;
        if (r13 >= 24) goto L6;
    L14:
        this.f6996c = r33;
        return;
    L6:
        if (r13 < 31) goto L8;
        r33 = e.f7012d;
        goto L14
    L8:
        switch(r13) {
            case 24: goto L13;
            case 25: goto L13;
            case 26: goto L12;
            case 27: goto L11;
            case 28: goto L10;
            case 29: goto L10;
            case 30: goto L10;
            default: goto L14;
        };
    L10:
        r33 = e.f7013e;
        goto L14
    L11:
        r33 = e.f7014f;
        goto L14
    L12:
        r33 = e.g;
        goto L14
    L13:
        r33 = e.f7015h;
        goto L14
    }

    public final FileInputStream a(AssetManager r12, String r22) {
        return r12.openFd(r22).createInputStream();
    L4:
        e = move-exception;
        String r13 = e.getMessage();
        if (r13 != null) goto L8;
    L10:
        return null;
    L8:
        if (r13.contains("compressed") == false) goto L10;
        this.f6995b.q();
        goto L10
    }

    public final void b(int r32, Serializable r42) {
        RunnableC0080e r02 = new RunnableC0080e(this, r32, 1, r42);
        this.f6994a.execute(r02);
    }
}
