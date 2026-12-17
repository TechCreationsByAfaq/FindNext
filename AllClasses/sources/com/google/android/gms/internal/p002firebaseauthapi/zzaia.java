package com.google.android.gms.internal.p002firebaseauthapi;

import G2.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class zzaia {
    private List<zzaib> zza;

    public zzaia() {
        this.zza = new ArrayList();
    }

    public static zzaia zza(JSONArray r12) {
        if (r12 == null) goto L17;
        if (r12.length() == 0) goto L17;
        ArrayList r02 = new ArrayList();
        int r13 = 0;
    L8:
        if (r13 >= r12.length()) goto L15;
        JSONObject r22 = r12.getJSONObject(r13);
        if (r22 != null) goto L12;
        zzaib r23 = new zzaib();
    L13:
        r02.add(r23);
        r13 = r13 + 1;
        goto L8
    L12:
        r23 = new zzaib(e.a(r22.optString("federatedId")), e.a(r22.optString("displayName")), e.a(r22.optString("photoUrl")), e.a(r22.optString("providerId")), null, e.a(r22.optString("phoneNumber")), e.a(r22.optString("email")));
        goto L13
    L15:
        return new zzaia(r02);
    L17:
        return new zzaia(new ArrayList());
    }

    private zzaia(List<zzaib> r22) {
        if (r22.isEmpty() == true) goto L6;
        this.zza = Collections.unmodifiableList(r22);
        return;
    L6:
        this.zza = Collections.emptyList();
    }

    public final List<zzaib> zza() {
        return this.zza;
    }
}
