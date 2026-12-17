package Y3;

import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;

/* loaded from: classes.dex */
public final class b implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ b f7494a = null;

    static {
        f7494a = new b();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception r32) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", r32);
    }
}
