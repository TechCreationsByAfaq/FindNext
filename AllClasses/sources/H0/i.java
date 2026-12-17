package H0;

import android.os.Bundle;
import android.view.ViewStructure;

/* loaded from: classes.dex */
public abstract class i {
    public static Bundle a(ViewStructure r02) {
        return r02.getExtras();
    }

    public static void b(ViewStructure r02, String r12) {
        r02.setClassName(r12);
    }

    public static void c(ViewStructure r02, CharSequence r12) {
        r02.setContentDescription(r12);
    }

    public static void d(ViewStructure r02, int r12, int r22, int r32, int r42, int r52, int r6) {
        r02.setDimens(r12, r22, r32, r42, r52, r6);
    }

    public static void e(ViewStructure r02, CharSequence r12) {
        r02.setText(r12);
    }

    public static void f(ViewStructure r02, float r12, int r22, int r32, int r42) {
        r02.setTextStyle(r12, r22, r32, r42);
    }
}
