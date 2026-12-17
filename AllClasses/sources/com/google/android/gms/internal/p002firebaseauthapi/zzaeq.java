package com.google.android.gms.internal.p002firebaseauthapi;

import A2.a;
import K2.h;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import c3.C0794f;
import com.google.android.gms.common.internal.I;
import com.google.firebase.auth.FirebaseAuth;
import f5.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class zzaeq extends AsyncTask<Void, Void, zzaep> {
    private static final a zza = null;
    private final String zzb;
    private final String zzc;
    private final WeakReference<zzaes> zzd;
    private final Uri.Builder zze;
    private final String zzf;
    private final C0794f zzg;

    static {
        zza = new a("FirebaseAuth", new String[]{"GetAuthDomainTask"});
    }

    public zzaeq(String r42, String r52, Intent r6, C0794f r7, zzaes r8) {
        I.e(r42);
        this.zzb = r42;
        I.g(r7);
        this.zzg = r7;
        I.e(r52);
        I.g(r6);
        String r72 = r6.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        I.e(r72);
        Uri.Builder r02 = Uri.parse(r8.zza(r72)).buildUpon();
        Uri.Builder r73 = r02.appendPath("getProjectConfig").appendQueryParameter("key", r72).appendQueryParameter("androidPackageName", r42);
        I.g(r52);
        r73.appendQueryParameter("sha1Cert", r52);
        this.zzc = r02.build().toString();
        this.zzd = new WeakReference(r8);
        this.zze = r8.zza(r6, r42, r52);
        this.zzf = r6.getStringExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN");
    }

    private final zzaep zza(Void... r7) {
        URL r12 = new URL(this.zzc);     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        zzaes r22 = this.zzd.get();     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        HttpURLConnection r13 = r22.zza(r12);     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        r13.addRequestProperty("Content-Type", "application/json; charset=UTF-8");     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        r13.setConnectTimeout(60000);     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        new zzafe(r22.zza(), this.zzg, zzafc.zza().zzb()).zza(r13);     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        int r23 = r13.getResponseCode();     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        if (r23 == 200) goto L13;
        String r14 = zza(r13);     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        zza.c("Error getting project config. Failed with " + r14 + " " + r23, new Object[0]);     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        return zzaep.zzb(r14);
    L13:
        zzahq r72 = new zzahq();     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        r72.zza(new String(zza(r13.getInputStream(), 128)));     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        if (TextUtils.isEmpty(this.zzf) == false) goto L16;
        Iterator<String> r73 = r72.zza().iterator();     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
    L23:
        if (r73.hasNext() == false) goto L39;
        String r15 = r73.next();     // Catch: zzacn -> L7 NullPointerException -> L9 IOException -> L11
        if (zza(r15) == false) goto L23;
        return zzaep.zza(r15);
    L39:
        return null;
    L16:
        if (r72.zza().contains(this.zzf) == true) goto L20;
        return zzaep.zzb("UNAUTHORIZED_DOMAIN");
    L20:
        return zzaep.zza(this.zzf);
    L7:
        e = move-exception;
        zza.c(f.r("ConversionException encountered: ", e.getMessage()), new Object[0]);
        return null;
    L11:
        e = move-exception;
        zza.c(f.r("IOException occurred: ", e.getMessage()), new Object[0]);
        return null;
    L9:
        e = move-exception;
        zza.c(f.r("Null pointer encountered: ", e.getMessage()), new Object[0]);
        return null;
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ zzaep doInBackground(Void[] r12) {
        return zza(r12);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onCancelled(zzaep r12) {
        zza(null);
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(zzaep r12) {
        zza(r12);
    }

    private static String zza(HttpURLConnection r22) {
    L8:
        e = move-exception;
        zza.f("Error parsing error message from response body in getErrorMessageFromBody. ".concat(String.valueOf(e)), new Object[0]);
        return null;
    L3:
        if (r22.getResponseCode() < 400) goto L17;
        InputStream r23 = r22.getErrorStream();     // Catch: IOException -> L8
        if (r23 != null) goto L10;
        return "WEB_INTERNAL_ERROR:Could not retrieve the authDomain for this project but did not receive an error response from the network request. Please try again.";
    L10:
        return (String) zzaex.zza(new String(zza(r23, 128)), String.class);
    L17:
        return null;
    }

    private final void zza(zzaep r42) {
        zzaes r02 = this.zzd.get();
        if (r42 == null) goto L5;
        String r12 = r42.zza();
        String r43 = r42.zzb();
    L6:
        if (r02 != null) goto L10;
        zza.c("An error has occurred: the handler reference has returned null.", new Object[0]);
        return;
    L10:
        if (TextUtils.isEmpty(r12) == true) goto L15;
        Uri.Builder r22 = this.zze;
        if (r22 == null) goto L15;
        r22.authority(r12);
        r02.zza(this.zze.build(), this.zzb, FirebaseAuth.getInstance(this.zzg).f10665p);
        return;
    L15:
        r02.zza(this.zzb, h.V(r43));
        return;
    L5:
        r12 = null;
        r43 = null;
        goto L6
    }

    private static boolean zza(String r52) {
        String r12 = new URI("https://" + r52).getHost();     // Catch: URISyntaxException -> L10
        if (r12 != null) goto L6;
    L15:
        return false;
    L6:
        if (r12.endsWith("firebaseapp.com") == true) goto L12;
        if (r12.endsWith("web.app") == false) goto L15;
        return true;
    L12:
        return true;
    L10:
        e = move-exception;
        zza.c("Error parsing URL for auth domain check: " + r52 + ". " + e.getMessage(), new Object[0]);
        goto L15
    }

    private static byte[] zza(InputStream r32, int r42) {
        ByteArrayOutputStream r43 = new ByteArrayOutputStream();
        byte[] r02 = new byte[128];     // Catch: Throwable -> L7
    L4:
        int r12 = r32.read(r02);     // Catch: Throwable -> L7
        if (r12 == (-1)) goto L9;
        r43.write(r02, 0, r12);     // Catch: Throwable -> L7
        goto L4
    L9:
        byte[] r33 = r43.toByteArray();     // Catch: Throwable -> L7
        r43.close();
        return r33;
    L7:
        th = move-exception;
        r43.close();
        throw th;
    }
}
