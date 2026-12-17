package com.google.android.gms.internal.mlkit_common;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import g1.AbstractC1126h;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zzj {
    public static final /* synthetic */ int zza = 0;
    private static final String[] zzb = null;
    private static final String[] zzc = null;
    private static final String[] zzd = null;

    static {
        zzb = new String[]{"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze"};
        String r02 = Build.HARDWARE;
        String r22 = "";
        if (r02.equals("goldfish") == false) goto L5;
    L8:
        String r03 = "androidx.test.services.storage.runfiles";
    L9:
        zzc = new String[]{"media", r03};
        int r04 = Build.VERSION.SDK_INT;
        if (r04 > 25) goto L12;
        String r32 = "com.google.android.inputmethod.latin.inputcontent";
    L13:
        if (r04 > 25) goto L15;
        r22 = "com.google.android.inputmethod.latin.dev.inputcontent";
    L15:
        zzd = new String[]{r32, r22, "com.google.android.apps.docs.storage.legacy"};
        return;
    L12:
        r32 = "";
        goto L13
    L5:
        if (r02.equals("ranchu") == true) goto L8;
        r03 = "";
        goto L9
    }

    public static AssetFileDescriptor zza(Context r42, Uri r52, String r6) {
        zzi r62 = zzi.zza;
        ContentResolver r02 = r42.getContentResolver();
        Uri r53 = zzc(r52);
        String r12 = r53.getScheme();
        if ("android.resource".equals(r12) == false) goto L6;
        return r02.openAssetFileDescriptor(r53, "r");
    L6:
        if ("content".equals(r12) == false) goto L13;
        if (zzi(r42, r53, 1, r62) == false) goto L11;
        AssetFileDescriptor r43 = r02.openAssetFileDescriptor(r53, "r");
        zzd(r43);
        return r43;
    L11:
        throw new FileNotFoundException("Can't open content uri.");
    L13:
        if ("file".equals(r12) == false) goto L27;
        AssetFileDescriptor r03 = r02.openAssetFileDescriptor(r53, "r");
        zzd(r03);
        zzh(r42, r03.getParcelFileDescriptor(), r53, r62);     // Catch: IOException -> L18 FileNotFoundException -> L20
    L17:
        return r03;
    L20:
        e = move-exception;
        zzf(r03, e);
        throw e;
    L18:
        e = move-exception;
        FileNotFoundException r54 = new FileNotFoundException("Validation failed.");
        r54.initCause(e);
        zzf(r03, r54);
        throw r54;
    L27:
        throw new FileNotFoundException("Unsupported scheme");
    }

    public static InputStream zzb(Context r32, Uri r42, zzi r52) {
        ContentResolver r02 = r32.getContentResolver();
        Uri r43 = zzc(r42);
        String r12 = r43.getScheme();
        if ("android.resource".equals(r12) == false) goto L6;
        return r02.openInputStream(r43);
    L6:
        if ("content".equals(r12) == false) goto L13;
        if (zzi(r32, r43, 1, r52) == false) goto L11;
        InputStream r33 = r02.openInputStream(r43);
        zzd(r33);
        return r33;
    L11:
        throw new FileNotFoundException("Can't open content uri.");
    L13:
        if ("file".equals(r12) == false) goto L31;
        ParcelFileDescriptor r03 = r02.openFileDescriptor(Uri.fromFile(new File(r43.getPath()).getCanonicalFile()), "r");
        zzh(r32, r03, r43, r52);     // Catch: IOException -> L19 FileNotFoundException -> L21
        return new ParcelFileDescriptor.AutoCloseInputStream(r03);
    L21:
        e = move-exception;
        zzg(r03, e);
        throw e;
    L19:
        e = move-exception;
        FileNotFoundException r44 = new FileNotFoundException("Validation failed.");
        r44.initCause(e);
        zzg(r03, r44);
        throw r44;
    L27:
        e = move-exception;
        FileNotFoundException r45 = new FileNotFoundException("Canonicalization failed.");
        r45.initCause(e);
        throw r45;
    L31:
        throw new FileNotFoundException("Unsupported scheme");
    }

    private static Uri zzc(Uri r22) {
        if (Build.VERSION.SDK_INT < 30) goto L5;
        return r22;
    L5:
        return Uri.parse(r22.toString());
    }

    private static Object zzd(Object r12) {
        if (r12 == null) goto L5;
        return r12;
    L5:
        throw new FileNotFoundException("Content resolver returned null value.");
    }

    private static String zze(File r22) {
        String r23 = r22.getCanonicalPath();
        if (r23.endsWith("/") == false) goto L5;
        return r23;
    L5:
        return r23.concat("/");
    }

    private static void zzf(AssetFileDescriptor r02, FileNotFoundException r12) {
        r02.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        zzb.zza(r12, e);
    }

    private static void zzg(ParcelFileDescriptor r02, FileNotFoundException r12) {
        r02.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        zzb.zza(r12, e);
    }

    private static void zzh(final Context r7, ParcelFileDescriptor r8, Uri r9, zzi r10) {
        String r92 = new File(r9.getPath()).getCanonicalPath();
        zzq r82 = zzq.zza(r8.getFileDescriptor());
        zzq r02 = zzq.zzb(r92);
        if (r02.zzc == true) goto L52;
        if (r82.zza != r02.zza) goto L50;
        if (r82.zzb != r02.zzb) goto L50;
        if (r92.startsWith("/proc/") == true) goto L48;
        if (r92.startsWith("/data/misc/") == true) goto L48;
        zzi.zza(r10);
        File r83 = AbstractC1126h.getDataDir(r7);
        boolean r03 = true;
        if (r83 == null) goto L18;
        if (r92.startsWith(zze(r83)) == true) goto L45;
    L20:
        Context r84 = AbstractC1126h.createDeviceProtectedStorageContext(r7);
        if (r84 == null) goto L27;
        File r85 = AbstractC1126h.getDataDir(r84);
        if (r85 == null) goto L27;
        if (r92.startsWith(zze(r85)) == true) goto L45;
    L27:
        File[] r86 = zzj(new zzc(r7));
        int r12 = r86.length;
        int r42 = 0;
    L28:
        if (r42 >= r12) goto L35;
        File r52 = r86[r42];
        if (r52 == null) goto L34;
        if (r92.startsWith(zze(r52)) == true) goto L45;
    L34:
        r42 = r42 + 1;
        goto L28
    L35:
        File[] r72 = zzj(new zzd(r7));
        int r87 = r72.length;
        int r13 = 0;
    L36:
        if (r13 >= r87) goto L43;
        File r43 = r72[r13];
        if (r43 == null) goto L42;
        if (r92.startsWith(zze(r43)) == true) goto L45;
    L42:
        r13 = r13 + 1;
        goto L36
    L43:
        r03 = false;
    L45:
        if (r03 != zzi.zzb(r10)) goto L48;
        return;
    L18:
        if (r92.startsWith(zze(Environment.getDataDirectory())) == false) goto L20;
    L48:
        throw new FileNotFoundException("Can't open file: ".concat(r92));
    L50:
        throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(r92)));
    L52:
        throw new FileNotFoundException("Can't open file: ".concat(String.valueOf(r92)));
    }

    private static boolean zzi(Context r52, Uri r6, int r7, zzi r8) {
        String r72 = r6.getAuthority();
        ProviderInfo r02 = r52.getPackageManager().resolveContentProvider(r72, 0);
        if (r02 != null) goto L13;
        int r32 = r72.lastIndexOf(64);
        if (r32 < 0) goto L7;
        r72 = r72.substring(r32 + 1);
        r02 = r52.getPackageManager().resolveContentProvider(r72, 0);
    L7:
        if (r02 != null) goto L13;
        if (zzi.zzb(r8) == true) goto L11;
        return true;
    L11:
        return false;
    L13:
        if ((zzi.zzc(r8, r52, new zzr(r6, r02, r72)) - 1) != 1) goto L15;
        return false;
    L15:
        if (r52.getPackageName().equals(r02.packageName) == false) goto L19;
        return zzi.zzb(r8);
    L19:
        if (zzi.zzb(r8) == false) goto L22;
        return false;
    L22:
        if (r52.checkUriPermission(r6, Process.myPid(), Process.myUid(), 1) != 0) goto L25;
        return true;
    L25:
        if (r02.exported == false) goto L53;
        String[] r53 = zzc;
        int r62 = r53.length;
        int r63 = 0;
    L28:
        if (r63 >= 2) goto L33;
        if (r53[r63].equals(r72) == true) goto L31;
        r63 = r63 + 1;
        goto L28
    L31:
        return true;
    L33:
        String[] r54 = zzd;
        int r64 = r54.length;
        int r65 = 0;
    L35:
        if (r65 >= 3) goto L40;
        if (r54[r65].equals(r72) == true) goto L38;
        r65 = r65 + 1;
        goto L35
    L38:
        return true;
    L40:
        String[] r55 = zzb;
        int r66 = 0;
    L42:
        if (r66 >= 6) goto L53;
        String r73 = r55[r66];
        if (r73.charAt(r73.length() - 1) != '.') goto L50;
        if (r02.packageName.startsWith(r73) == false) goto L52;
        return false;
    L52:
        r66 = r66 + 1;
        goto L42
    L50:
        if (r02.packageName.equals(r73) == false) goto L52;
        return false;
    L53:
        return true;
    }

    private static File[] zzj(Callable r12) {
        return (File[]) r12.call();
    L6:
        e = move-exception;
        throw e;
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
