package H4;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.maps.MapboxLogger;
import com.neartrack.familygps.R;
import kotlin.jvm.internal.l;
import o.C1476w;

/* loaded from: classes.dex */
public final class i extends C1476w implements h {
    @Override // android.view.View
    public void setContentDescription(CharSequence r12) {
        super.setContentDescription(r12);
    }

    public void setEnable(boolean r22) {
        if (r22 == false) goto L4;
        int r23 = 0;
    L5:
        setVisibility(r23);
        return;
    L4:
        String r24 = getContext().getString(R.string.mapbox_warning_attribution_disabled);
        l.f(r24, "context.getString(R.stri…ing_attribution_disabled)");
        MapboxLogger.logW("MbxAttribution", r24);
        r23 = 8;
        goto L5
    }

    public void setGravity(int r32) {
        ViewGroup.LayoutParams r02 = getLayoutParams();
        l.e(r02, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) r02).gravity = r32;
    }

    public void setIconColor(int r6) {
        x1.f.c(this, new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]}, new int[]{r6, r6}));
    }

    public void setViewOnClickListener(View.OnClickListener r22) {
        l.g(r22, "listener");
        setOnClickListener(r22);
    }
}
