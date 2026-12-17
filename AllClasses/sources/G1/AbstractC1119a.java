package g1;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;

/* renamed from: g1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1119a {
    public static File a(Context r02) {
        return r02.getCodeCacheDir();
    }

    public static Drawable b(Context r02, int r12) {
        return r02.getDrawable(r12);
    }

    public static File c(Context r02) {
        return r02.getNoBackupFilesDir();
    }
}
