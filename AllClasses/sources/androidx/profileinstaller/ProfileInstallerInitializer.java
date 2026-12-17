package androidx.profileinstaller;

import U1.f;
import W1.b;
import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import m5.C1380c;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    public ProfileInstallerInitializer() {
    }

    @Override // W1.b
    public final Object create(Context r32) {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        final Context r33 = r32.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new f(this, r33));
        return new C1380c();
    L7:
        return new C1380c();
    }

    @Override // W1.b
    public final List dependencies() {
        return Collections.emptyList();
    }
}
