package o;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.neartrack.familygps.R;

/* loaded from: classes.dex */
public final class X0 implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f13757a;

    public X0(SearchView r12) {
        this.f13757a = r12;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View r12, int r22, int r32, int r42, int r52, int r6, int r7, int r8, int r9) {
        SearchView r13 = this.f13757a;
        View r23 = r13.f8835C;
        if (r23.getWidth() <= 1) goto L14;
        Resources r33 = r13.getContext().getResources();
        int r43 = r13.f8866w.getPaddingLeft();
        Rect r53 = new Rect();
        boolean r62 = y1.a(r13);
        if (r13.f8847R == false) goto L7;
        int r72 = r33.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
        int r34 = r33.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + r72;
    L8:
        SearchView.SearchAutoComplete r14 = r13.f8864u;
        r14.getDropDownBackground().getPadding(r53);
        if (r62 == false) goto L11;
        int r63 = -r53.left;
    L12:
        r14.setDropDownHorizontalOffset(r63);
        r14.setDropDownWidth((((r23.getWidth() + r53.left) + r53.right) + r34) - r43);
        return;
    L11:
        r63 = r43 - (r53.left + r34);
        goto L12
    L7:
        r34 = 0;
        goto L8
    }
}
