package T4;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.maps.MapboxLogger;
import com.neartrack.familygps.R;
import kotlin.jvm.internal.l;
import o.C1476w;

/* loaded from: classes.dex */
public final class b extends C1476w implements a {
    public boolean getLogoEnabled() {
        if (getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int getLogoGravity() {
        ViewGroup.LayoutParams r02 = getLayoutParams();
        l.e(r02, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        return ((FrameLayout.LayoutParams) r02).gravity;
    }

    public void setLogoEnabled(boolean r22) {
        if (r22 == false) goto L4;
        int r23 = 0;
    L5:
        setVisibility(r23);
        return;
    L4:
        String r24 = getContext().getString(R.string.mapbox_warning_logo_disabled);
        l.f(r24, "context.getString(R.stri…ox_warning_logo_disabled)");
        MapboxLogger.logW("MbxLogo", r24);
        r23 = 8;
        goto L5
    }

    public void setLogoGravity(int r32) {
        ViewGroup.LayoutParams r02 = getLayoutParams();
        l.e(r02, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) r02).gravity = r32;
    }
}
