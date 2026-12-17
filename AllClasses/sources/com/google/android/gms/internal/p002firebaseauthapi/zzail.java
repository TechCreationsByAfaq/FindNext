package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.I;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzail implements zzafa {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private zzaiw zzg;
    private boolean zzh;
    private zzaiw zzi;
    private String zzj;

    public zzail() {
        this.zzh = true;
        this.zzg = new zzaiw();
        this.zzi = new zzaiw();
    }

    public final zzail zza(String r22) {
        I.e(r22);
        this.zzi.zzb().add(r22);
        return this;
    }

    public final zzail zzb(String r22) {
        if (r22 != null) goto L4;
        this.zzg.zzb().add("DISPLAY_NAME");
    L5:
        return this;
    L4:
        this.zzb = r22;
        goto L5
    }

    public final zzail zzc(String r22) {
        if (r22 != null) goto L4;
        this.zzg.zzb().add("EMAIL");
    L5:
        return this;
    L4:
        this.zzc = r22;
        goto L5
    }

    public final zzail zzd(String r12) {
        I.e(r12);
        this.zza = r12;
        return this;
    }

    public final zzail zze(String r12) {
        I.e(r12);
        this.zze = r12;
        return this;
    }

    public final zzail zzf(String r22) {
        if (r22 != null) goto L4;
        this.zzg.zzb().add("PASSWORD");
    L5:
        return this;
    L4:
        this.zzd = r22;
        goto L5
    }

    public final zzail zzg(String r22) {
        if (r22 != null) goto L4;
        this.zzg.zzb().add("PHOTO_URL");
    L5:
        return this;
    L4:
        this.zzf = r22;
        goto L5
    }

    public final zzail zzh(String r12) {
        this.zzj = r12;
        return this;
    }

    public final boolean zzi(String r22) {
        I.e(r22);
        return this.zzg.zzb().contains(r22);
    }

    public final String zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafa
    public final String zza() {
        JSONObject r22 = new JSONObject();
        r22.put("returnSecureToken", this.zzh);
        int r42 = 0;
        if (this.zzi.zzb().isEmpty() == true) goto L9;
        List<String> r32 = this.zzi.zzb();
        JSONArray r52 = new JSONArray();
        int r6 = 0;
    L6:
        if (r6 >= r32.size()) goto L8;
        r52.put(r32.get(r6));
        r6 = r6 + 1;
        goto L6
    L8:
        r22.put("deleteProvider", r52);
    L9:
        List<String> r33 = this.zzg.zzb();
        int r53 = r33.size();
        int[] r62 = new int[r53];
        int r7 = 0;
    L11:
        if (r7 >= r33.size()) goto L38;
        String r8 = r33.get(r7);
        r8.getClass();
        char r9 = 65535;
        switch(r8.hashCode()) {
            case -333046776: goto L28;
            case 66081660: goto L24;
            case 1939891618: goto L20;
            case 1999612571: goto L16;
            default: goto L31;
        };
    L31:
        switch(r9) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            default: goto L32;
        };
    L32:
        int r82 = 0;
    L37:
        r62[r7] = r82;
        r7 = r7 + 1;
        goto L11
    L33:
        r82 = 5;
        goto L37
    L34:
        r82 = 4;
        goto L37
    L35:
        r82 = 1;
        goto L37
    L36:
        r82 = 2;
        goto L37
    L16:
        if (r8.equals("PASSWORD") == false) goto L31;
        r9 = 3;
        goto L31
    L20:
        if (r8.equals("PHOTO_URL") == false) goto L31;
        r9 = 2;
        goto L31
    L24:
        if (r8.equals("EMAIL") == false) goto L31;
        r9 = 1;
        goto L31
    L28:
        if (r8.equals("DISPLAY_NAME") == false) goto L31;
        r9 = 0;
        goto L31
    L38:
        if (r53 <= 0) goto L43;
        JSONArray r02 = new JSONArray();
    L40:
        if (r42 >= r53) goto L42;
        r02.put(r62[r42]);
        r42 = r42 + 1;
        goto L40
    L42:
        r22.put("deleteAttribute", r02);
    L43:
        String r03 = this.zza;
        if (r03 == null) goto L46;
        r22.put("idToken", r03);
    L46:
        String r04 = this.zzc;
        if (r04 == null) goto L49;
        r22.put("email", r04);
    L49:
        String r05 = this.zzd;
        if (r05 == null) goto L52;
        r22.put("password", r05);
    L52:
        String r06 = this.zzb;
        if (r06 == null) goto L55;
        r22.put("displayName", r06);
    L55:
        String r07 = this.zzf;
        if (r07 == null) goto L58;
        r22.put("photoUrl", r07);
    L58:
        String r08 = this.zze;
        if (r08 == null) goto L61;
        r22.put("oobCode", r08);
    L61:
        String r09 = this.zzj;
        if (r09 == null) goto L65;
        r22.put("tenantId", r09);
    L65:
        return r22.toString();
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }
}
