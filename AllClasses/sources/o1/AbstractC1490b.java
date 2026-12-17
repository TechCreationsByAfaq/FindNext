package o1;

import B3.C0093s;
import B3.G;
import C3.t;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import i1.AbstractC1185b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import x2.i;

/* renamed from: o1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1490b {

    /* renamed from: a, reason: collision with root package name */
    public static final t f14085a = null;

    static {
        f14085a = new t(5);
    }

    public static C0093s a(Context r21, G r22) {
        PackageManager r23 = r21.getPackageManager();
        Resources r32 = r21.getResources();
        String r42 = (String) r22.f537b;
        ProviderInfo r6 = r23.resolveContentProvider(r42, 0);
        if (r6 == null) goto L77;
        String r7 = r6.packageName;
        String r8 = (String) r22.f538c;
        if (r7.equals(r8) == false) goto L75;
        Signature[] r24 = r23.getPackageInfo(r6.packageName, 64).signatures;
        ArrayList r43 = new ArrayList();
        int r72 = r24.length;
        int r82 = 0;
    L7:
        if (r82 >= r72) goto L9;
        r43.add(r24[r82].toByteArray());
        r82 = r82 + 1;
        goto L7
    L9:
        t r25 = f14085a;
        Collections.sort(r43, r25);
        List r73 = (List) r22.f540e;
        if (r73 != null) goto L13;
        r73 = AbstractC1185b.i(r32, 0);
    L13:
        int r33 = 0;
    L14:
        Cursor r9 = null;
        if (r33 >= r73.size()) goto L26;
        ArrayList r83 = new ArrayList((Collection) r73.get(r33));
        Collections.sort(r83, r25);
        if (r43.size() != r83.size()) goto L24;
        int r10 = 0;
    L21:
        if (r10 >= r43.size()) goto L28;
        if (Arrays.equals((byte[]) r43.get(r10), (byte[]) r83.get(r10)) == false) goto L24;
        r10 = r10 + 1;
    L28:
        if (r6 == null) goto L30;
        String r34 = r6.authority;
        ArrayList r44 = new ArrayList();
        Uri r62 = new Uri.Builder().scheme("content").authority(r34).build();
        Uri r35 = new Uri.Builder().scheme("content").authority(r34).appendPath("file").build();
        if (Build.VERSION.SDK_INT >= 24) goto L34;
        InterfaceC1489a r74 = new i(r21, r62);
    L78:
        r9 = r74.d(r62, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, new String[]{(String) r22.f539d});     // Catch: Throwable -> L45
        if (r9 != null) goto L38;
    L66:
        if (r9 == null) goto L68;
        r9.close();
    L68:
        r74.close();
        return new C0093s((C1494f[]) r44.toArray(new C1494f[0]), 0, 4);
    L38:
        if (r9.getCount() <= 0) goto L66;
        int r02 = r9.getColumnIndex("result_code");     // Catch: Throwable -> L45
        r44 = new ArrayList();     // Catch: Throwable -> L45
        int r12 = r9.getColumnIndex("_id");     // Catch: Throwable -> L45
        int r84 = r9.getColumnIndex("file_id");     // Catch: Throwable -> L45
        int r102 = r9.getColumnIndex("font_ttc_index");     // Catch: Throwable -> L45
        int r11 = r9.getColumnIndex("font_weight");     // Catch: Throwable -> L45
        int r122 = r9.getColumnIndex("font_italic");     // Catch: Throwable -> L45
    L40:
        if (r9.moveToNext() == false) goto L66;
        if (r02 == (-1)) goto L47;
        int r20 = r9.getInt(r02);     // Catch: Throwable -> L45
    L48:
        if (r102 == (-1)) goto L50;
        int r17 = r9.getInt(r102);     // Catch: Throwable -> L45
    L51:
        if (r84 != (-1)) goto L54;
        Uri r14 = ContentUris.withAppendedId(r62, r9.getLong(r12));     // Catch: Throwable -> L45
    L53:
        Uri r16 = r14;
        if (r11 == (-1)) goto L58;
        int r142 = r9.getInt(r11);     // Catch: Throwable -> L45
    L57:
        int r18 = r142;
        if (r122 != (-1)) goto L61;
    L63:
        boolean r19 = false;
    L64:
        r44.add(new C1494f(r16, r17, r18, r19, r20));     // Catch: Throwable -> L45
        goto L40
    L61:
        if (r9.getInt(r122) != 1) goto L63;
        r19 = true;
        goto L64
    L58:
        r142 = 400;
        goto L57
    L54:
        r14 = ContentUris.withAppendedId(r35, r9.getLong(r84));     // Catch: Throwable -> L45
        goto L53
    L50:
        r17 = 0;
        goto L51
    L47:
        r20 = 0;
    L45:
        th = move-exception;
        if (r9 == null) goto L72;
        r9.close();
    L72:
        r74.close();
        throw th;
    L34:
        r74 = new L3.c(r21, r62);
        goto L78
    L30:
        return new C0093s(null, 1, 4);
    L24:
        r33 = r33 + 1;
        goto L14
    L26:
        r6 = null;
        goto L28
    L75:
        throw new PackageManager.NameNotFoundException("Found content provider " + r42 + ", but package was not " + r8);
    L77:
        throw new PackageManager.NameNotFoundException(f5.f.r("No package found for authority: ", r42));
    }
}
