package com.google.android.gms.internal.p002firebaseauthapi;

import A2.a;
import E3.b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.api.Status;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public interface zzaes {
    public static final a zza = null;

    static {
        zza = new a("FirebaseAuth", new String[]{"GetAuthDomainTaskResponseHandler"});
    }

    Context zza();

    Uri.Builder zza(Intent r12, String r22, String r32);

    String zza(String r12);

    HttpURLConnection zza(URL r12);

    void zza(Uri r12, String r22, b r32);

    void zza(String r12, Status r22);
}
