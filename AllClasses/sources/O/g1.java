package o;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.mapbox.maps.MapboxMap;
import com.neartrack.familygps.R;
import g1.AbstractC1126h;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class g1 extends A1.c implements View.OnClickListener {

    /* renamed from: C, reason: collision with root package name */
    public static final /* synthetic */ int f13794C = 0;

    /* renamed from: A, reason: collision with root package name */
    public int f13795A;

    /* renamed from: B, reason: collision with root package name */
    public int f13796B;

    /* renamed from: m, reason: collision with root package name */
    public final int f13797m;

    /* renamed from: n, reason: collision with root package name */
    public final int f13798n;

    /* renamed from: o, reason: collision with root package name */
    public final LayoutInflater f13799o;

    /* renamed from: p, reason: collision with root package name */
    public final SearchView f13800p;

    /* renamed from: q, reason: collision with root package name */
    public final SearchableInfo f13801q;

    /* renamed from: r, reason: collision with root package name */
    public final Context f13802r;

    /* renamed from: s, reason: collision with root package name */
    public final WeakHashMap f13803s;

    /* renamed from: t, reason: collision with root package name */
    public final int f13804t;

    /* renamed from: u, reason: collision with root package name */
    public int f13805u;

    /* renamed from: v, reason: collision with root package name */
    public ColorStateList f13806v;

    /* renamed from: w, reason: collision with root package name */
    public int f13807w;

    /* renamed from: x, reason: collision with root package name */
    public int f13808x;

    /* renamed from: y, reason: collision with root package name */
    public int f13809y;

    /* renamed from: z, reason: collision with root package name */
    public int f13810z;

    public g1(Context r6, SearchView r7, SearchableInfo r8, WeakHashMap r9) {
        int r02 = r7.getSuggestionRowLayout();
        this.f249b = true;
        this.f250c = null;
        this.f248a = false;
        this.f251d = -1;
        this.f252e = new A1.a(this);
        this.f253f = new A1.b(this, 0);
        this.f13798n = r02;
        this.f13797m = r02;
        this.f13799o = (LayoutInflater) r6.getSystemService("layout_inflater");
        this.f13805u = 1;
        this.f13807w = -1;
        this.f13808x = -1;
        this.f13809y = -1;
        this.f13810z = -1;
        this.f13795A = -1;
        this.f13796B = -1;
        this.f13800p = r7;
        this.f13801q = r8;
        this.f13804t = r7.getSuggestionCommitIconResId();
        this.f13802r = r6;
        this.f13803s = r9;
    }

    public static String h(Cursor r22, int r32) {
        if (r32 != (-1)) goto L10;
        return null;
    L10:
        return r22.getString(r32);
    L7:
        e = move-exception;
        Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // A1.c
    public final void a(View r22, Cursor r23) {
        f1 r32 = (f1) r22.getTag();
        int r02 = this.f13796B;
        if (r02 == (-1)) goto L5;
        int r6 = r23.getInt(r02);
    L6:
        TextView r7 = r32.f13787a;
        if (r7 == null) goto L12;
        String r03 = h(r23, this.f13807w);
        r7.setText(r03);
        if (TextUtils.isEmpty(r03) == false) goto L11;
        r7.setVisibility(8);
        goto L12
    L11:
        r7.setVisibility(0);
    L12:
        Context r11 = this.f13802r;
        TextView r04 = r32.f13788b;
        if (r04 == null) goto L31;
        String r12 = h(r23, this.f13809y);
        if (r12 != null) goto L17;
        String r13 = h(r23, this.f13808x);
    L22:
        if (TextUtils.isEmpty(r13) == false) goto L25;
        if (r7 == null) goto L27;
        r7.setSingleLine(false);
        r7.setMaxLines(2);
    L27:
        r04.setText(r13);
        if (TextUtils.isEmpty(r13) == false) goto L30;
        r04.setVisibility(8);
        goto L31
    L30:
        r04.setVisibility(0);
        goto L31
    L25:
        if (r7 == null) goto L27;
        r7.setSingleLine(true);
        r7.setMaxLines(1);
        goto L27
    L17:
        if (this.f13806v != null) goto L19;
        TypedValue r132 = new TypedValue();
        r11.getTheme().resolveAttribute(R.attr.textColorSearchUrl, r132, true);
        this.f13806v = r11.getResources().getColorStateList(r132.resourceId);
    L19:
        SpannableString r133 = new SpannableString(r12);
        r133.setSpan(new TextAppearanceSpan(null, 0, 0, this.f13806v, null), 0, r12.length(), 33);
        r13 = r133;
    L31:
        ImageView r122 = r32.f13789c;
        if (r122 == null) goto L67;
        int r05 = this.f13810z;
        if (r05 != (-1)) goto L36;
        Drawable r06 = null;
    L63:
        r122.setImageDrawable(r06);
        if (r06 != null) goto L66;
        r122.setVisibility(4);
        goto L67
    L66:
        r122.setVisibility(0);
        r06.setVisible(false, false);
        r06.setVisible(true, false);
        goto L67
    L36:
        r06 = f(r23.getString(r05));
        if (r06 != null) goto L63;
        ComponentName r07 = this.f13801q.getSearchActivity();
        String r134 = r07.flattenToShortString();
        WeakHashMap r14 = this.f13803s;
        if (r14.containsKey(r134) == false) goto L45;
        Drawable.ConstantState r08 = (Drawable.ConstantState) r14.get(r134);
        if (r08 != null) goto L44;
        r06 = null;
    L60:
        if (r06 != null) goto L63;
        r06 = r11.getPackageManager().getDefaultActivityIcon();
        goto L63
    L44:
        r06 = r08.newDrawable(r11.getResources());
        goto L60
    L45:
        PackageManager r52 = r11.getPackageManager();
        ActivityInfo r10 = r52.getActivityInfo(r07, 128);     // Catch: PackageManager.NameNotFoundException -> L54
        int r8 = r10.getIconResource();
        if (r8 != 0) goto L50;
    L49:
        r06 = null;
    L56:
        if (r06 != null) goto L58;
        Drawable.ConstantState r53 = null;
    L59:
        r14.put(r134, r53);
        goto L60
    L58:
        r53 = r06.getConstantState();
        goto L59
    L50:
        Drawable r54 = r52.getDrawable(r07.getPackageName(), r8, r10.applicationInfo);
        if (r54 != null) goto L53;
        StringBuilder r55 = f5.f.u("Invalid icon resource ", r8, " for ");
        r55.append(r07.flattenToShortString());
        Log.w("SuggestionsAdapter", r55.toString());
        goto L49
    L53:
        r06 = r54;
    L54:
        e = move-exception;
        Log.w("SuggestionsAdapter", e.toString());
    L67:
        ImageView r09 = r32.f13790d;
        if (r09 == null) goto L77;
        int r56 = this.f13795A;
        if (r56 != (-1)) goto L72;
        Drawable r57 = null;
    L73:
        r09.setImageDrawable(r57);
        if (r57 != null) goto L76;
        r09.setVisibility(8);
        goto L77
    L76:
        r09.setVisibility(0);
        r57.setVisible(false, false);
        int r24 = 1;
        r57.setVisible(true, false);
    L78:
        int r010 = this.f13805u;
        ImageView r33 = r32.f13791e;
        if (r010 == 2) goto L85;
        if (r010 == r24) goto L82;
    L84:
        r33.setVisibility(8);
        return;
    L82:
        if ((r6 & 1) == 0) goto L84;
    L85:
        r33.setVisibility(0);
        r33.setTag(r7.getText());
        r33.setOnClickListener(this);
        return;
    L72:
        r57 = f(r23.getString(r56));
    L77:
        r24 = 1;
        goto L78
    L5:
        r6 = 0;
        goto L6
    }

    @Override // A1.c
    public final void b(Cursor r32) {
        super.b(r32);     // Catch: Exception -> L6
        if (r32 == null) goto L11;
        this.f13807w = r32.getColumnIndex("suggest_text_1");     // Catch: Exception -> L6
        this.f13808x = r32.getColumnIndex("suggest_text_2");     // Catch: Exception -> L6
        this.f13809y = r32.getColumnIndex("suggest_text_2_url");     // Catch: Exception -> L6
        this.f13810z = r32.getColumnIndex("suggest_icon_1");     // Catch: Exception -> L6
        this.f13795A = r32.getColumnIndex("suggest_icon_2");     // Catch: Exception -> L6
        this.f13796B = r32.getColumnIndex("suggest_flags");     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
    }

    @Override // A1.c
    public final String c(Cursor r42) {
        if (r42 != null) goto L5;
        return null;
    L5:
        String r12 = h(r42, r42.getColumnIndex("suggest_intent_query"));
        if (r12 == null) goto L8;
        return r12;
    L8:
        SearchableInfo r13 = this.f13801q;
        if (r13.shouldRewriteQueryFromData() == false) goto L14;
        String r22 = h(r42, r42.getColumnIndex("suggest_intent_data"));
        if (r22 == null) goto L14;
        return r22;
    L14:
        if (r13.shouldRewriteQueryFromText() == false) goto L18;
        String r43 = h(r42, r42.getColumnIndex("suggest_text_1"));
        if (r43 == null) goto L18;
        return r43;
    L18:
        return null;
    }

    @Override // A1.c
    public final View d(ViewGroup r42) {
        View r43 = this.f13799o.inflate(this.f13797m, r42, false);
        r43.setTag(new f1(r43));
        ((ImageView) r43.findViewById(R.id.edit_query)).setImageResource(this.f13804t);
        return r43;
    }

    public final Drawable e(Uri r8) {
        String r02 = r8.getAuthority();
        if (TextUtils.isEmpty(r02) == true) goto L28;
        Resources r12 = this.f13802r.getPackageManager().getResourcesForApplication(r02);     // Catch: PackageManager.NameNotFoundException -> L25
        List<String> r22 = r8.getPathSegments();
        if (r22 == null) goto L24;
        int r32 = r22.size();
        if (r32 != 1) goto L14;
        int r03 = Integer.parseInt(r22.get(0));     // Catch: NumberFormatException -> L11
    L16:
        if (r03 == 0) goto L20;
        return r12.getDrawable(r03);
    L20:
        throw new FileNotFoundException("No resource found for: " + r8);
    L12:
        throw new FileNotFoundException("Single path segment is not a resource ID: " + r8);
    L14:
        if (r32 != 2) goto L22;
        r03 = r12.getIdentifier(r22.get(1), r22.get(0), r02);
        goto L16
    L22:
        throw new FileNotFoundException("More than two path segments: " + r8);
    L24:
        throw new FileNotFoundException("No path: " + r8);
    L26:
        throw new FileNotFoundException("No package found for authority: " + r8);
    L28:
        throw new FileNotFoundException("No authority: " + r8);
    }

    public final Drawable f(String r11) {
        WeakHashMap r02 = this.f13803s;
        Context r22 = this.f13802r;
        Drawable r42 = null;
        if (r11 != null) goto L5;
    L55:
        return r42;
    L5:
        if (r11.isEmpty() == true) goto L55;
        if ("0".equals(r11) == true) goto L55;
        int r52 = Integer.parseInt(r11);     // Catch: Resources.NotFoundException -> L19 NumberFormatException -> L21
        String r32 = "android.resource://" + r22.getPackageName() + "/" + r52;     // Catch: Resources.NotFoundException -> L19 NumberFormatException -> L21
        Drawable.ConstantState r6 = (Drawable.ConstantState) r02.get(r32);     // Catch: Resources.NotFoundException -> L19 NumberFormatException -> L21
        if (r6 != null) goto L12;
        Drawable r62 = null;
    L13:
        if (r62 == null) goto L15;
        return r62;
    L15:
        Drawable r53 = AbstractC1126h.getDrawable(r22, r52);     // Catch: Resources.NotFoundException -> L19 NumberFormatException -> L21
        if (r53 == null) goto L18;
        r02.put(r32, r53.getConstantState());     // Catch: Resources.NotFoundException -> L19 NumberFormatException -> L21
    L18:
        return r53;
    L12:
        r62 = r6.newDrawable();     // Catch: Resources.NotFoundException -> L19 NumberFormatException -> L21
    L19:
        Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(r11));
        return null;
    L21:
        Drawable.ConstantState r33 = (Drawable.ConstantState) r02.get(r11);
        if (r33 != null) goto L24;
        Drawable r34 = null;
    L25:
        if (r34 == null) goto L27;
        return r34;
    L27:
        Uri r35 = Uri.parse(r11);
    L32:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Icon not found: " + r35 + ", " + e.getMessage());
    L53:
        if (r42 == null) goto L55;
        r02.put(r11, r42.getConstantState());
        goto L55
    L29:
        if ("android.resource".equals(r35.getScheme()) == true) goto L62;
        InputStream r23 = r22.getContentResolver().openInputStream(r35);     // Catch: FileNotFoundException -> L32
        if (r23 == null) goto L51;
        Drawable r63 = Drawable.createFromStream(r23, null);     // Catch: Throwable -> L44
    L60:
        r23.close();     // Catch: IOException -> L41
    L43:
        r42 = r63;
        goto L53
    L41:
        e = move-exception;
        Log.e("SuggestionsAdapter", "Error closing icon stream for " + r35, e);     // Catch: FileNotFoundException -> L32
    L44:
        th = move-exception;
        r23.close();     // Catch: IOException -> L47
    L49:
        throw th;     // Catch: FileNotFoundException -> L32
    L47:
        e = move-exception;
        Log.e("SuggestionsAdapter", "Error closing icon stream for " + r35, e);     // Catch: FileNotFoundException -> L32
        goto L49
    L51:
        throw new FileNotFoundException("Failed to open " + r35);     // Catch: FileNotFoundException -> L32
    L62:
        r42 = e(r35);     // Catch: FileNotFoundException -> L32 Resources.NotFoundException -> L34
    L35:
        throw new FileNotFoundException("Resource does not exist: " + r35);     // Catch: FileNotFoundException -> L32
    L24:
        r34 = r33.newDrawable();
        goto L25
    }

    public final Cursor g(SearchableInfo r10, String r11) {
        String[] r02 = null;
        if (r10 != null) goto L5;
        return null;
    L5:
        String r12 = r10.getSuggestAuthority();
        if (r12 != null) goto L8;
        return null;
    L8:
        Uri.Builder r13 = new Uri.Builder().scheme("content").authority(r12).query("").fragment("");
        String r22 = r10.getSuggestPath();
        if (r22 == null) goto L11;
        r13.appendEncodedPath(r22);
    L11:
        r13.appendPath("search_suggest_query");
        String r6 = r10.getSuggestSelection();
        if (r6 == null) goto L15;
        r02 = new String[]{r11};
    L14:
        String[] r7 = r02;
        r13.appendQueryParameter(MapboxMap.QFE_LIMIT, String.valueOf(50));
        return this.f13802r.getContentResolver().query(r13.build(), null, r6, r7, null);
    L15:
        r13.appendPath(r11);
        goto L14
    }

    @Override // A1.c, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int r32, View r42, ViewGroup r52) {
        return super.getDropDownView(r32, r42, r52);
    L4:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
        int r43 = this.f13798n;
        View r44 = this.f13799o.inflate(r43, r52, false);
        if (r44 == null) goto L8;
        ((f1) r44.getTag()).f13787a.setText(e.toString());
    L8:
        return r44;
    }

    @Override // A1.c, android.widget.Adapter
    public final View getView(int r22, View r32, ViewGroup r42) {
        return super.getView(r22, r32, r42);
    L4:
        e = move-exception;
        Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
        View r33 = d(r42);
        ((f1) r33.getTag()).f13787a.setText(e.toString());
        return r33;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor r02 = this.f250c;
        if (r02 == null) goto L5;
        Bundle r03 = r02.getExtras();
    L6:
        if (r03 == null) goto L9;
        r03.getBoolean("in_progress");
        return;
    L9:
        return;
    L5:
        r03 = null;
        goto L6
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor r02 = this.f250c;
        if (r02 == null) goto L5;
        Bundle r03 = r02.getExtras();
    L6:
        if (r03 == null) goto L9;
        r03.getBoolean("in_progress");
        return;
    L9:
        return;
    L5:
        r03 = null;
        goto L6
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r22) {
        Object r23 = r22.getTag();
        if ((r23 instanceof CharSequence) == false) goto L6;
        this.f13800p.q((CharSequence) r23);
        return;
    }
}
