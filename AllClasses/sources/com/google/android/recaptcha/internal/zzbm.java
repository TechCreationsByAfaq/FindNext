package com.google.android.recaptcha.internal;

import H5.b;
import H5.c;
import K5.m;
import android.content.Context;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class zzbm implements zzaq {
    private final Context zza;
    private final String zzb;

    public zzbm(Context r22) {
        this.zza = r22;
        this.zzb = "rce_";
        new zzcd(r22);
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final String zza(String r42) {
        String r02 = this.zzb;
        String r43 = String.valueOf(r42);
        File r22 = new File(this.zza.getCacheDir(), r02.concat(r43));
        if (r22.exists() == true) goto L5;
        return null;
    L5:
        return new String(zzcd.zza(r22), StandardCharsets.UTF_8);
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzb() {
        File[] r02 = this.zza.getCacheDir().listFiles();     // Catch: Exception -> L16
        if (r02 == null) goto L15;
        ArrayList r12 = new ArrayList();     // Catch: Exception -> L16
        int r22 = r02.length;     // Catch: Exception -> L16
        int r42 = 0;
    L5:
        if (r42 >= r22) goto L10;
        File r52 = r02[r42];     // Catch: Exception -> L16
        if (m.i0(r52.getName(), this.zzb, false) == false) goto L9;
        r12.add(r52);     // Catch: Exception -> L16
    L9:
        r42 = r42 + 1;     // Catch: Exception -> L16
        goto L5
    L10:
        Iterator r03 = r12.iterator();     // Catch: Exception -> L16
    L11:
        if (r03.hasNext() == false) goto L24;
        ((File) r03.next()).delete();     // Catch: Exception -> L16
        goto L11
    L24:
        return;
    L15:
        return;
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzc(String r11, String r12) {
        c r02 = new c('A', 'z');
        ArrayList r13 = new ArrayList(AbstractC1547m.i0(r02));
        Iterator r03 = r02.iterator();
    L4:
        if (((b) r03).f2827c == false) goto L14;
        b r22 = (b) r03;
        int r42 = r22.f2828d;
        if (r42 == r22.f2826b) goto L8;
        r22.f2828d = r22.f2825a + r42;
    L13:
        r13.add(Character.valueOf((char) r42));
        goto L4
    L8:
        if (r22.f2827c == false) goto L11;
        r22.f2827c = false;
        goto L13
    L11:
        throw new NoSuchElementException();
    L14:
        List r04 = AbstractC1545k.M0(r13);
        Collections.shuffle(r04);
        String r05 = AbstractC1545k.z0(((ArrayList) r04).subList(0, 8), "", null, null, null, 62);
        Context r14 = this.zza;
        String r23 = this.zzb;
        String r06 = String.valueOf(r05);
        File r32 = new File(r14.getCacheDir(), r23.concat(r06));
        zzcd.zzb(r32, String.valueOf(r12).getBytes(StandardCharsets.UTF_8));
        Context r122 = this.zza;
        String r07 = this.zzb;
        String r112 = String.valueOf(r11);
        r32.renameTo(new File(r122.getCacheDir(), r07.concat(r112)));
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final boolean zzd(String r10) {
        File[] r12 = this.zza.getCacheDir().listFiles();     // Catch: Exception -> L14
        File r22 = null;
        if (r12 == null) goto L11;
        int r32 = r12.length;     // Catch: Exception -> L14
        int r42 = 0;
    L6:
        if (r42 >= r32) goto L11;
        File r52 = r12[r42];     // Catch: Exception -> L14
        if (l.c(r52.getName(), this.zzb + r10) == true) goto L9;
        r42 = r42 + 1;
        goto L6
    L9:
        r22 = r52;
    L11:
        if (r22 == null) goto L19;
        return true;
    L19:
        return false;
    L20:
        return false;
    }
}
