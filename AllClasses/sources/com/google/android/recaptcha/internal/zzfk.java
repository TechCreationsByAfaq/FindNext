package com.google.android.recaptcha.internal;

import K5.m;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1546l;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class zzfk {
    private final List zza;

    public zzfk() {
        this(true);
    }

    public static final boolean zzc(Uri r02) {
        return zze(r02);
    }

    private final boolean zzd(String r42) {
        List r02 = this.zza;
        if ((r02 instanceof Collection) == true) goto L5;
    L7:
        Iterator r03 = r02.iterator();
    L9:
        if (r03.hasNext() == false) goto L18;
        if (m.i0(r42, (String) r03.next(), false) == false) goto L9;
        return true;
    L18:
        return false;
    L5:
        if (r02.isEmpty() == false) goto L7;
        return false;
    }

    private static final boolean zze(Uri r22) {
        if (TextUtils.isEmpty(r22.toString()) == false) goto L5;
        return false;
    L5:
        if ("https".equals(r22.getScheme()) == true) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(r22.getHost()) == true) goto L13;
        return true;
    L13:
        return false;
    }

    private static final List zzf(List r42) {
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r42));
        Iterator r43 = r42.iterator();
    L4:
        if (r43.hasNext() == false) goto L6;
        r02.add("https://" + ((String) r43.next()) + "/");
        goto L4
    L6:
        return r02;
    }

    public final boolean zza(Uri r22) {
        if (zze(r22) == true) goto L5;
        return false;
    L5:
        if (zzd(r22.toString()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean zzb(String r22) {
        Uri r23 = Uri.parse(r22);
        l.d(r23);
        if (zze(r23) == true) goto L5;
        return false;
    L5:
        if (zzd(r23.toString()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public zzfk(boolean r32) {
        this.zza = zzf(AbstractC1546l.e0(new String[]{"www.recaptcha.net", "www.gstatic.com/recaptcha", "www.gstatic.cn/recaptcha"}));
    }
}
