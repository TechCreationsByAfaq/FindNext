package j1;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import i1.C1189f;
import i1.C1190g;
import java.io.IOException;
import java.io.InputStream;
import o1.C1494f;

/* loaded from: classes.dex */
public final class l extends D5.b {
    public static Font V(FontFamily r52, int r6) {
        if ((r6 & 1) == 0) goto L5;
        int r12 = 700;
    L6:
        int r22 = 1;
        if ((r6 & 2) == 0) goto L9;
        int r62 = 1;
    L10:
        FontStyle r02 = new FontStyle(r12, r62);
        Font r63 = r52.getFont(0);
        int r13 = W(r02, r63.getStyle());
    L12:
        if (r22 >= r52.getSize()) goto L17;
        Font r32 = r52.getFont(r22);
        int r42 = W(r02, r32.getStyle());
        if (r42 >= r13) goto L16;
        r63 = r32;
        r13 = r42;
    L16:
        r22 = r22 + 1;
        goto L12
    L17:
        return r63;
    L9:
        r62 = 0;
        goto L10
    L5:
        r12 = 400;
        goto L6
    }

    public static int W(FontStyle r22, FontStyle r32) {
        int r02 = Math.abs(r22.getWeight() - r32.getWeight()) / 100;
        if (r22.getSlant() != r32.getSlant()) goto L5;
        int r23 = 0;
    L7:
        return r02 + r23;
    L5:
        r23 = 2;
        goto L7
    }

    @Override // D5.b
    public final Typeface l(Context r7, C1189f r8, Resources r9, int r10) {
        C1190g[] r82 = r8.f12502a;     // Catch: Exception -> L16
        int r02 = r82.length;     // Catch: Exception -> L16
        int r12 = 0;
        FontFamily.Builder r22 = null;
    L4:
        if (r12 >= r02) goto L11;
        C1190g r32 = r82[r12];     // Catch: Exception -> L16
        Font r33 = new Font.Builder(r9, r32.f12508f).setWeight(r32.f12504b).setSlant(r32.f12505c ? 1 : 0).setTtcIndex(r32.f12507e).setFontVariationSettings(r32.f12506d).build();     // Catch: IOException -> L15 Exception -> L16
        if (r22 != null) goto L9;
        r22 = new FontFamily.Builder(r33);     // Catch: IOException -> L15 Exception -> L16
        goto L10
    L9:
        r22.addFont(r33);     // Catch: IOException -> L15 Exception -> L16
    L10:
        r12 = r12 + 1;
        goto L4
    L11:
        if (r22 != null) goto L13;
        return null;
    L13:
        FontFamily r83 = r22.build();     // Catch: Exception -> L16
        return new Typeface.CustomFallbackBuilder(r83).setStyle(V(r83, r10).getStyle()).build();
    L24:
        return null;
    }

    @Override // D5.b
    public final Typeface m(Context r9, C1494f[] r10, int r11) {
        ContentResolver r92 = r9.getContentResolver();
        int r12 = r10.length;     // Catch: Exception -> L28
        int r22 = 0;
        FontFamily.Builder r32 = null;
    L4:
        if (r22 >= r12) goto L24;
        C1494f r42 = r10[r22];     // Catch: Exception -> L28
        ParcelFileDescriptor r52 = r92.openFileDescriptor(r42.f14097a, "r", null);     // Catch: IOException -> L29 Exception -> L28
        if (r52 != null) goto L30;
        if (r52 == null) goto L23;
    L9:
        r52.close();     // Catch: IOException -> L29 Exception -> L28
        goto L23
    L30:
        Font r43 = new Font.Builder(r52).setWeight(r42.f14099c).setSlant(r42.f14100d ? 1 : 0).setTtcIndex(r42.f14098b).build();     // Catch: Throwable -> L14
        if (r32 != null) goto L16;
        r32 = new FontFamily.Builder(r43);     // Catch: Throwable -> L14
        goto L9
    L16:
        r32.addFont(r43);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        r52.close();     // Catch: Throwable -> L20
    L22:
        throw th;     // Catch: IOException -> L29 Exception -> L28
    L20:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L29 Exception -> L28
    L23:
        r22 = r22 + 1;
        goto L4
    L24:
        if (r32 != null) goto L26;
        return null;
    L26:
        FontFamily r93 = r32.build();     // Catch: Exception -> L28
        return new Typeface.CustomFallbackBuilder(r93).setStyle(V(r93, r11).getStyle()).build();
    L28:
        return null;
    }

    @Override // D5.b
    public final Typeface n(Context r12, InputStream r22) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // D5.b
    public final Typeface o(Context r12, Resources r22, int r32, String r42, int r52) {
        Font r13 = new Font.Builder(r22, r32).build();     // Catch: Exception -> L4
        return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(r13).build()).setStyle(r13.getStyle()).build();
    L4:
        return null;
    }

    @Override // D5.b
    public final C1494f t(C1494f[] r12, int r22) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
