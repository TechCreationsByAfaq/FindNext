package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Log;
import com.google.android.gms.common.internal.I;
import i3.C1201b;
import i3.C1203d;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzagx implements zzafa {
    private static final String zza = "zzagx";
    private final String zzb;
    private final String zzc;
    private final C1203d zzd;
    private final String zze;
    private final String zzf;

    static {
        int r02 = 0;
        String[] r12 = new String[0];
        int r22 = r12.length;
        if (r22 == 0) goto L12;
        StringBuilder r42 = new StringBuilder();
        r42.append('[');
    L6:
        if (r02 >= r22) goto L11;
        String r52 = r12[r02];
        if (r42.length() <= 1) goto L10;
        r42.append(",");
    L10:
        r42.append(r52);
        r02 = r02 + 1;
        goto L6
    L11:
        r42.append("] ");
    L12:
        int r13 = 2;
    L14:
        if (r13 > 7) goto L24;
        if (Log.isLoggable(zza, r13) == true) goto L18;
        r13 = r13 + 1;
        goto L14
    L18:
        return;
    }

    public zzagx(C1203d r22, String r32, String r42) {
        I.g(r22);
        this.zzd = r22;
        String r02 = r22.f12581a;
        I.e(r02);
        this.zzb = r02;
        String r23 = r22.f12583c;
        I.e(r23);
        this.zzc = r23;
        this.zze = r32;
        this.zzf = r42;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        String r02 = this.zzc;
        int r12 = C1201b.f12578c;
        I.e(r02);
        String r13 = null;
        C1201b r22 = new C1201b(r02);     // Catch: IllegalArgumentException -> L5
    L6:
        if (r22 == null) goto L8;
        String r03 = r22.f12579a;
    L9:
        if (r22 == null) goto L11;
        r13 = r22.f12580b;
    L11:
        JSONObject r23 = new JSONObject();
        r23.put("email", this.zzb);
        if (r03 == null) goto L14;
        r23.put("oobCode", r03);
    L14:
        if (r13 == null) goto L16;
        r23.put("tenantId", r13);
    L16:
        String r04 = this.zze;
        if (r04 == null) goto L19;
        r23.put("idToken", r04);
    L19:
        String r05 = this.zzf;
        if (r05 == null) goto L22;
        zzajk.zza(r23, "captchaResp", r05);
    L24:
        return r23.toString();
    L22:
        zzajk.zza(r23);
        goto L24
    L8:
        r03 = null;
    L5:
        r22 = null;
        goto L6
    }

    public final C1203d zzb() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzf;
    }
}
