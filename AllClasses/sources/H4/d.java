package H4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.neartrack.familygps.R;
import g1.AbstractC1126h;
import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d extends ArrayAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f2804a;

    public d(Context r22, List r32) {
        this.f2804a = r32;
        super(r22, R.layout.mapbox_attribution_list_item, r32);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int r32, View r42, ViewGroup r52) {
        l.g(r52, "parent");
        View r43 = super.getView(r32, r42, r52);
        l.f(r43, "super.getView(position, convertView, parent)");
        a r33 = (a) this.f2804a.get(r32);
        TextView r53 = (TextView) r43.findViewById(android.R.id.text1);
        if (r33.f2798b.length() != 0) goto L5;
        int r02 = -7829368;
    L6:
        r53.setTextColor(r02);
        r53.setText(r33.f2797a);
        return r43;
    L5:
        r02 = AbstractC1126h.getColor(r53.getContext(), R.color.mapbox_blue);
        goto L6
    }
}
