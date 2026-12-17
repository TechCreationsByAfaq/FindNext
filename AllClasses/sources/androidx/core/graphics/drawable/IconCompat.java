package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import k1.AbstractC1249c;
import k1.AbstractC1251e;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f9108k = null;

    /* renamed from: a, reason: collision with root package name */
    public int f9109a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9110b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f9111c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f9112d;

    /* renamed from: e, reason: collision with root package name */
    public int f9113e;

    /* renamed from: f, reason: collision with root package name */
    public int f9114f;
    public ColorStateList g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f9115h;

    /* renamed from: i, reason: collision with root package name */
    public String f9116i;
    public String j;

    static {
        f9108k = PorterDuff.Mode.SRC_IN;
    }

    public IconCompat() {
        this.f9109a = -1;
        this.f9111c = null;
        this.f9112d = null;
        this.f9113e = 0;
        this.f9114f = 0;
        this.g = null;
        this.f9115h = f9108k;
        this.f9116i = null;
    }

    public static Bitmap a(Bitmap r9, boolean r10) {
        int r02 = (int) (Math.min(r9.getWidth(), r9.getHeight()) * 0.6666667f);
        Bitmap r12 = Bitmap.createBitmap(r02, r02, Bitmap.Config.ARGB_8888);
        Canvas r22 = new Canvas(r12);
        Paint r32 = new Paint(3);
        float r42 = r02;
        float r52 = 0.5f * r42;
        float r6 = 0.9166667f * r52;
        if (r10 == false) goto L5;
        float r102 = 0.010416667f * r42;
        r32.setColor(0);
        r32.setShadowLayer(r102, 0.0f, r42 * 0.020833334f, 1023410176);
        r22.drawCircle(r52, r52, r6, r32);
        r32.setShadowLayer(r102, 0.0f, 0.0f, 503316480);
        r22.drawCircle(r52, r52, r6, r32);
        r32.clearShadowLayer();
    L5:
        r32.setColor(-16777216);
        Shader.TileMode r43 = Shader.TileMode.CLAMP;
        BitmapShader r103 = new BitmapShader(r9, r43, r43);
        Matrix r44 = new Matrix();
        r44.setTranslate((-(r9.getWidth() - r02)) / 2.0f, (-(r9.getHeight() - r02)) / 2.0f);
        r103.setLocalMatrix(r44);
        r32.setShader(r103);
        r22.drawCircle(r52, r52, r6, r32);
        r22.setBitmap(null);
        return r12;
    }

    public static IconCompat b(int r32) {
        if (r32 == 0) goto L6;
        IconCompat r02 = new IconCompat();
        r02.f9111c = null;
        r02.f9112d = null;
        r02.f9114f = 0;
        r02.g = null;
        r02.f9115h = f9108k;
        r02.f9116i = null;
        r02.f9109a = 2;
        r02.f9113e = r32;
        r02.f9110b = "";
        r02.j = "";
        return r02;
    L6:
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int c() {
        int r02 = this.f9109a;
        if (r02 != (-1)) goto L21;
        int r03 = Build.VERSION.SDK_INT;
        Object r12 = this.f9110b;
        if (r03 < 28) goto L26;
        return AbstractC1251e.a(r12);
    L26:
    L31:
        return ((Integer) r12.getClass().getMethod("getResId", new Class[0]).invoke(r12, new Object[0])).intValue();
    L14:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon resource", e);
        return 0;
    L10:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon resource", e);
        return 0;
    L12:
        e = move-exception;
        Log.e("IconCompat", "Unable to get icon resource", e);
        return 0;
    L21:
        if (r02 != 2) goto L25;
        return this.f9113e;
    L25:
        throw new IllegalStateException("called getResId() on " + this);
    }

    public final Uri d() {
        int r02 = this.f9109a;
        if (r02 != (-1)) goto L7;
        return AbstractC1249c.a(this.f9110b);
    L7:
        if (r02 == 4) goto L14;
        if (r02 == 6) goto L14;
        throw new IllegalStateException("called getUri() on " + this);
    L14:
        return Uri.parse((String) this.f9110b);
    }

    public final String toString() {
        if (this.f9109a == (-1)) goto L5;
        StringBuilder r02 = new StringBuilder("Icon(typ=");
        switch(this.f9109a) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            default: goto L8;
        };
    L8:
        String r12 = "UNKNOWN";
    L15:
        r02.append(r12);
        switch(this.f9109a) {
            case 1: goto L23;
            case 2: goto L22;
            case 3: goto L19;
            case 4: goto L18;
            case 5: goto L23;
            case 6: goto L18;
            default: goto L25;
        };
    L18:
        r02.append(" uri=");
        r02.append(this.f9110b);
        goto L25
    L19:
        r02.append(" len=");
        r02.append(this.f9113e);
        if (this.f9114f == 0) goto L25;
        r02.append(" off=");
        r02.append(this.f9114f);
        goto L25
    L22:
        r02.append(" pkg=");
        r02.append(this.j);
        r02.append(" id=");
        r02.append(String.format("0x%08x", new Object[]{Integer.valueOf(c())}));
        goto L25
    L23:
        r02.append(" size=");
        r02.append(((Bitmap) this.f9110b).getWidth());
        r02.append("x");
        r02.append(((Bitmap) this.f9110b).getHeight());
    L25:
        if (this.g == null) goto L28;
        r02.append(" tint=");
        r02.append(this.g);
    L28:
        if (this.f9115h == f9108k) goto L30;
        r02.append(" mode=");
        r02.append(this.f9115h);
    L30:
        r02.append(")");
        return r02.toString();
    L9:
        r12 = "URI_MASKABLE";
        goto L15
    L10:
        r12 = "BITMAP_MASKABLE";
        goto L15
    L11:
        r12 = "URI";
        goto L15
    L12:
        r12 = "DATA";
        goto L15
    L13:
        r12 = "RESOURCE";
        goto L15
    L14:
        r12 = "BITMAP";
        goto L15
    L5:
        return String.valueOf(this.f9110b);
    }
}
