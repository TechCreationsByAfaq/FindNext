package n1;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* loaded from: classes.dex */
public abstract class c {
    public static final void a(Bundle r02, String r12, Size r22) {
        r02.putSize(r12, r22);
    }

    public static final void b(Bundle r02, String r12, SizeF r22) {
        r02.putSizeF(r12, r22);
    }
}
