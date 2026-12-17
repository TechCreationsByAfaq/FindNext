package A1;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import o.g1;

/* loaded from: classes.dex */
public final class d extends Filter {

    /* renamed from: a, reason: collision with root package name */
    public c f255a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object r22) {
        g1 r02 = (g1) this.f255a;
        return r02.c((Cursor) r22);
    }

    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence r52) {
        g1 r02 = (g1) this.f255a;
        if (r52 != null) goto L5;
        String r53 = "";
    L6:
        SearchView r12 = r02.f13800p;
        if (r12.getVisibility() == 0) goto L9;
    L17:
        Cursor r54 = null;
    L18:
        Filter.FilterResults r03 = new Filter.FilterResults();
        if (r54 == null) goto L21;
        r03.count = r54.getCount();
        r03.values = r54;
    L22:
        return r03;
    L21:
        r03.count = 0;
        r03.values = null;
        goto L22
    L9:
        if (r12.getWindowVisibility() != 0) goto L17;
        r54 = r02.g(r02.f13801q, r53);     // Catch: RuntimeException -> L15
        if (r54 == null) goto L17;
        r54.getCount();     // Catch: RuntimeException -> L15
    L15:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
        goto L17
    L5:
        r02.getClass();
        r53 = r52.toString();
        goto L6
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence r22, Filter.FilterResults r32) {
        c r23 = this.f255a;
        Cursor r02 = r23.f250c;
        Object r33 = r32.values;
        if (r33 == null) goto L7;
        if (r33 == r02) goto L8;
        g1 r24 = (g1) r23;
        r24.b((Cursor) r33);
        return;
    L8:
        return;
    }
}
