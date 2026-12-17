package k1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* renamed from: k1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1249c {
    public static Uri a(Object r7) {
        if (Build.VERSION.SDK_INT < 28) goto L21;
        return AbstractC1251e.d(r7);
    L21:
        return (Uri) r7.getClass().getMethod("getUri", new Class[0]).invoke(r7, new Object[0]);
    L13:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon uri", e);
        return null;
    L9:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon uri", e);
        return null;
    L11:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon uri", e);
        return null;
    }

    public static Drawable b(Icon r02, Context r12) {
        return r02.loadDrawable(r12);
    }

    public static Icon c(IconCompat r7, Context r8) {
        int r02 = r7.f9109a;
        String r22 = null;
        InputStream r23 = null;
        r23 = null;
        r22 = null;
        r22 = null;
        switch(r02) {
            case -1: goto L75;
            case 0: goto L5;
            case 1: goto L66;
            case 2: goto L39;
            case 3: goto L37;
            case 4: goto L36;
            case 5: goto L33;
            case 6: goto L7;
            default: goto L5;
        };
    L36:
        Icon r82 = Icon.createWithContentUri((String) r7.f9110b);
    L67:
        ColorStateList r03 = r7.g;
        if (r03 == null) goto L70;
        r82.setTintList(r03);
    L70:
        PorterDuff.Mode r72 = r7.f9115h;
        if (r72 == IconCompat.f9108k) goto L73;
        r82.setTintMode(r72);
    L73:
        return r82;
    L37:
        r82 = Icon.createWithData((byte[]) r7.f9110b, r7.f9113e, r7.f9114f);
        goto L67
    L66:
        r82 = Icon.createWithBitmap((Bitmap) r7.f9110b);
        goto L67
    L5:
        throw new IllegalArgumentException("Unknown type");
    L7:
        if (Build.VERSION.SDK_INT < 30) goto L9;
        r82 = AbstractC1252f.a(r7.d());
        goto L67
    L9:
        if (r8 == null) goto L31;
        Uri r04 = r7.d();
        String r52 = r04.getScheme();
        if ("content".equals(r52) == false) goto L13;
    L78:
        r23 = r8.getContentResolver().openInputStream(r04);     // Catch: Exception -> L21
    L23:
        if (r23 == null) goto L29;
        if (Build.VERSION.SDK_INT < 26) goto L27;
        r82 = AbstractC1250d.b(BitmapFactory.decodeStream(r23));
        goto L67
    L27:
        r82 = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(r23), false));
        goto L67
    L29:
        throw new IllegalStateException("Cannot load adaptive icon from uri: " + r7.d());
    L21:
        e = move-exception;
        Log.w("IconCompat", "Unable to load image from URI: " + r04, e);
        goto L23
    L13:
        if ("file".equals(r52) == true) goto L78;
        r23 = new FileInputStream(new File((String) r7.f9110b));     // Catch: FileNotFoundException -> L17
    L17:
        e = move-exception;
        Log.w("IconCompat", "Unable to load image from path: " + r04, e);
        goto L23
    L31:
        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + r7.d());
    L33:
        if (Build.VERSION.SDK_INT < 26) goto L35;
        r82 = AbstractC1250d.b((Bitmap) r7.f9110b);
        goto L67
    L35:
        r82 = Icon.createWithBitmap(IconCompat.a((Bitmap) r7.f9110b, false));
        goto L67
    L39:
        if (r02 != (-1)) goto L55;
        int r83 = Build.VERSION.SDK_INT;
        Object r05 = r7.f9110b;
        if (r83 < 28) goto L80;
        r22 = AbstractC1251e.b(r05);
    L63:
        r82 = Icon.createWithResource(r22, r7.f9113e);
        goto L67
    L80:
        r22 = (String) r05.getClass().getMethod("getResPackage", new Class[0]).invoke(r05, new Object[0]);     // Catch: NoSuchMethodException -> L45 InvocationTargetException -> L47 IllegalAccessException -> L49
        goto L63
    L49:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon package", e);
    L45:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon package", e);
    L47:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon package", e);
        goto L63
    L55:
        if (r02 != 2) goto L65;
        String r06 = r7.j;
        if (r06 != null) goto L59;
    L62:
        r22 = ((String) r7.f9110b).split(":", -1)[0];
        goto L63
    L59:
        if (TextUtils.isEmpty(r06) == true) goto L62;
        r22 = r7.j;
        goto L63
    L65:
        throw new IllegalStateException("called getResPackage() on " + r7);
    L75:
        return (Icon) r7.f9110b;
    }
}
