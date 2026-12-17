package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzahq implements zzaez<zzahq> {
    private static final String zza = "zzahq";
    private List<String> zzb;

    public zzahq() {
    }

    private final zzahq zzb(String r52) {
        JSONObject r02 = new JSONObject(r52);     // Catch: JSONException -> L9
        this.zzb = new ArrayList();     // Catch: JSONException -> L9
        JSONArray r03 = r02.optJSONArray("authorizedDomains");     // Catch: JSONException -> L9
        if (r03 == null) goto L11;
        int r12 = 0;
    L5:
        if (r12 >= r03.length()) goto L11;
        this.zzb.add(r03.getString(r12));     // Catch: JSONException -> L9
        r12 = r12 + 1;
    L11:
        return this;
    L9:
        e = move-exception;
        throw zzajk.zza(e, zza, r52);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaez
    public final /* synthetic */ zzaez zza(String r12) {
        return zzb(r12);
    }

    public final List<String> zza() {
        return this.zzb;
    }
}
