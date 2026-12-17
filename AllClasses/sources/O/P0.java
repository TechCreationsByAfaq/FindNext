package o;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import k.C1240e;

/* loaded from: classes.dex */
public final class P0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13723a;

    public /* synthetic */ P0(int r12) {
        this.f13723a = r12;
    }

    public final Drawable a(Context r52, XmlResourceParser r6, AttributeSet r7, Resources.Theme r8) {
        switch(this.f13723a) {
            case 0: goto L19;
            case 1: goto L26;
            case 2: goto L28;
            default: goto L32;
        };
    L19:
        String r02 = r7.getClassAttribute();
        if (r02 == null) goto L37;
        Drawable r03 = (Drawable) P0.class.getClassLoader().loadClass(r02).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L23
        l.b.c(r03, r52.getResources(), r6, r7, r8);     // Catch: Exception -> L23
        return r03;
    L23:
        e = move-exception;
        Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
        return null;
    L37:
        return null;
    L26:
        return C1240e.c(r52, r52.getResources(), r6, r7, r8);
    L16:
        e = move-exception;
        Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
        return null;
    L28:
        Resources r04 = r52.getResources();     // Catch: Exception -> L11
        Y1.e r12 = new Y1.e(r52);     // Catch: Exception -> L11
        r12.inflate(r04, r6, r7, r8);     // Catch: Exception -> L11
        return r12;
    L11:
        e = move-exception;
        Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
        return null;
    L32:
        Resources r53 = r52.getResources();     // Catch: Exception -> L6
        Y1.q r05 = new Y1.q();     // Catch: Exception -> L6
        r05.inflate(r53, r6, r7, r8);     // Catch: Exception -> L6
        return r05;
    L6:
        e = move-exception;
        Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
        return null;
    }
}
