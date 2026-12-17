package l;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public abstract class b {
    public static Drawable a(Resources r02, XmlPullParser r12, AttributeSet r22, Resources.Theme r32) {
        return Drawable.createFromXmlInner(r02, r12, r22, r32);
    }

    public static int b(TypedArray r02) {
        return r02.getChangingConfigurations();
    }

    public static void c(Drawable r02, Resources r12, XmlPullParser r22, AttributeSet r32, Resources.Theme r42) {
        r02.inflate(r12, r22, r32, r42);
    }
}
