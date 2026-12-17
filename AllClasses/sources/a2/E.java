package a2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.InputStream;
import l0.C1279g;
import o5.C1509i;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class E extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f7733a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7734b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f7735c;

    public E(String r12, Context r22, InterfaceC1690d r32) {
        this.f7734b = r12;
        this.f7735c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        E r02 = new E(this.f7734b, this.f7735c, r52);
        r02.f7733a = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((E) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r7);
        L5.D r72 = (L5.D) this.f7733a;
        String r73 = this.f7734b;
        Context r03 = this.f7735c;
        Uri r74 = Uri.parse(r73);     // Catch: Throwable -> L8
        BitmapFactory.Options r22 = new BitmapFactory.Options();     // Catch: Throwable -> L8
        int r32 = 1;
        r22.inJustDecodeBounds = true;     // Catch: Throwable -> L8
        InputStream r42 = r03.getContentResolver().openInputStream(r74);     // Catch: Throwable -> L8
        if (r42 == null) goto L16;
        BitmapFactory.decodeStream(r42, null, r22);     // Catch: Throwable -> L10
        u4.c.b(r42, null);     // Catch: Throwable -> L8
        goto L16
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        u4.c.b(r42, th);     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L16:
        if ((Math.max(r22.outWidth, r22.outHeight) / r32) <= 512) goto L18;
        r32 = r32 * 2;     // Catch: Throwable -> L8
        goto L16
    L18:
        InputStream r75 = r03.getContentResolver().openInputStream(r74);     // Catch: Throwable -> L8
        if (r75 != null) goto L37;
    L30:
        Object r76 = null;
    L33:
        if ((r76 instanceof C1509i) == false) goto L36;
        return null;
    L36:
        return r76;
    L37:
        BitmapFactory.Options r04 = new BitmapFactory.Options();     // Catch: Throwable -> L25
        r04.inSampleSize = r32;     // Catch: Throwable -> L25
        Bitmap r05 = BitmapFactory.decodeStream(r75, null, r04);     // Catch: Throwable -> L25
        u4.c.b(r75, null);     // Catch: Throwable -> L8
        if (r05 == null) goto L30;
        r76 = new C1279g(r05);     // Catch: Throwable -> L8
        goto L33
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        u4.c.b(r75, th);     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r76 = K2.h.s(th);
        goto L33
    }
}
