package H0;

import android.view.ViewStructure;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;

/* loaded from: classes.dex */
public abstract class d {
    public static void a(ContentCaptureSession r02, List<ViewStructure> r12) {
        r02.notifyViewsAppeared(r12);
    }
}
