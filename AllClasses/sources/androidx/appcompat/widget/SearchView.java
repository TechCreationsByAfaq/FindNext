package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.neartrack.familygps.R;
import h.AbstractC1133a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l0.C1278f;
import o.A0;
import o.B0;
import o.C1418L;
import o.C1456m;
import o.U0;
import o.V0;
import o.W0;
import o.X0;
import o.Y0;
import o.Z0;
import o.a1;
import o.b1;
import o.c1;
import o.d1;
import o.e1;
import o.g1;
import r1.N;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public class SearchView extends A0 implements m.b {

    /* renamed from: l0, reason: collision with root package name */
    public static final c1 f8832l0 = null;

    /* renamed from: A, reason: collision with root package name */
    public final ImageView f8833A;

    /* renamed from: B, reason: collision with root package name */
    public final ImageView f8834B;

    /* renamed from: C, reason: collision with root package name */
    public final View f8835C;

    /* renamed from: D, reason: collision with root package name */
    public e1 f8836D;

    /* renamed from: E, reason: collision with root package name */
    public final Rect f8837E;

    /* renamed from: F, reason: collision with root package name */
    public final Rect f8838F;

    /* renamed from: G, reason: collision with root package name */
    public final int[] f8839G;

    /* renamed from: H, reason: collision with root package name */
    public final int[] f8840H;

    /* renamed from: I, reason: collision with root package name */
    public final ImageView f8841I;

    /* renamed from: J, reason: collision with root package name */
    public final Drawable f8842J;

    /* renamed from: K, reason: collision with root package name */
    public final int f8843K;
    public final int L;
    public final Intent M;
    public final Intent N;

    /* renamed from: O, reason: collision with root package name */
    public final CharSequence f8844O;

    /* renamed from: P, reason: collision with root package name */
    public View.OnFocusChangeListener f8845P;

    /* renamed from: Q, reason: collision with root package name */
    public View.OnClickListener f8846Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f8847R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f8848S;

    /* renamed from: T, reason: collision with root package name */
    public A1.c f8849T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f8850U;

    /* renamed from: V, reason: collision with root package name */
    public CharSequence f8851V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f8852W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f8853a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f8854b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f8855c0;

    /* renamed from: d0, reason: collision with root package name */
    public CharSequence f8856d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f8857e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f8858f0;

    /* renamed from: g0, reason: collision with root package name */
    public SearchableInfo f8859g0;

    /* renamed from: h0, reason: collision with root package name */
    public Bundle f8860h0;

    /* renamed from: i0, reason: collision with root package name */
    public final V0 f8861i0;

    /* renamed from: j0, reason: collision with root package name */
    public final V0 f8862j0;

    /* renamed from: k0, reason: collision with root package name */
    public final WeakHashMap f8863k0;

    /* renamed from: u, reason: collision with root package name */
    public final SearchAutoComplete f8864u;

    /* renamed from: v, reason: collision with root package name */
    public final View f8865v;

    /* renamed from: w, reason: collision with root package name */
    public final View f8866w;

    /* renamed from: x, reason: collision with root package name */
    public final View f8867x;

    /* renamed from: y, reason: collision with root package name */
    public final ImageView f8868y;

    /* renamed from: z, reason: collision with root package name */
    public final ImageView f8869z;

    public static class SearchAutoComplete extends C1456m {

        /* renamed from: e, reason: collision with root package name */
        public int f8870e;

        /* renamed from: f, reason: collision with root package name */
        public SearchView f8871f;

        /* renamed from: l, reason: collision with root package name */
        public boolean f8872l;

        /* renamed from: m, reason: collision with root package name */
        public final d f8873m;

        public SearchAutoComplete(Context r12, AttributeSet r22) {
            super(r12, r22);
            this.f8873m = new d(this);
            this.f8870e = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration r02 = getResources().getConfiguration();
            int r12 = r02.screenWidthDp;
            int r22 = r02.screenHeightDp;
            if (r12 < 960) goto L11;
            if (r22 < 720) goto L11;
            if (r02.orientation != 2) goto L11;
            return 256;
        L11:
            if (r12 < 600) goto L13;
            return 192;
        L13:
            if (r12 >= 640) goto L15;
            return 160;
        L15:
            if (r22 >= 480) goto L22;
            return 160;
        L22:
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT < 29) goto L7;
            c.b(this, 1);
            if (enoughToFilter() == false) goto L14;
            showDropDown();
            return;
        L14:
            return;
        L7:
            c1 r12 = SearchView.f8832l0;
            r12.getClass();
            c1.a();
            Method r13 = r12.f13776c;
            if (r13 == null) goto L16;
            r13.invoke(this, new Object[]{Boolean.TRUE});     // Catch: Exception -> L11
            return;
        L17:
            return;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            if (this.f8870e > 0) goto L5;
        L8:
            return true;
        L5:
            if (super.enoughToFilter() == true) goto L8;
            return false;
        }

        @Override // o.C1456m, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo r22) {
            InputConnection r23 = super.onCreateInputConnection(r22);
            if (this.f8872l == false) goto L5;
            d r02 = this.f8873m;
            removeCallbacks(r02);
            post(r02);
        L5:
            return r23;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean r12, int r22, Rect r32) {
            super.onFocusChanged(r12, r22, r32);
            SearchView r13 = this.f8871f;
            r13.x(r13.f8848S);
            r13.post(r13.f8861i0);
            if (r13.f8864u.hasFocus() == false) goto L6;
            r13.m();
            return;
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int r32, KeyEvent r42) {
            if (r32 != 4) goto L24;
            if (r42.getAction() != 0) goto L13;
            if (r42.getRepeatCount() != 0) goto L13;
            KeyEvent.DispatcherState r33 = getKeyDispatcherState();
            if (r33 == null) goto L11;
            r33.startTracking(r42, this);
        L11:
            return true;
        L13:
            if (r42.getAction() != 1) goto L24;
            KeyEvent.DispatcherState r02 = getKeyDispatcherState();
            if (r02 == null) goto L18;
            r02.handleUpEvent(r42);
        L18:
            if (r42.isTracking() == false) goto L24;
            if (r42.isCanceled() == true) goto L24;
            this.f8871f.clearFocus();
            setImeVisibility(false);
            return true;
        L24:
            return super.onKeyPreIme(r32, r42);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean r22) {
            super.onWindowFocusChanged(r22);
            if (r22 == true) goto L5;
            return;
        L5:
            if (this.f8871f.hasFocus() == true) goto L7;
            return;
        L7:
            if (getVisibility() != 0) goto L14;
            this.f8872l = true;
            Context r23 = getContext();
            c1 r02 = SearchView.f8832l0;
            if (r23.getResources().getConfiguration().orientation != 2) goto L15;
            a();
            return;
        L15:
            return;
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence r12) {
        }

        public void setImeVisibility(boolean r42) {
            InputMethodManager r02 = (InputMethodManager) getContext().getSystemService("input_method");
            d r12 = this.f8873m;
            if (r42 == true) goto L7;
            this.f8872l = false;
            removeCallbacks(r12);
            r02.hideSoftInputFromWindow(getWindowToken(), 0);
            return;
        L7:
            if (r02.isActive(this) == false) goto L10;
            this.f8872l = false;
            removeCallbacks(r12);
            r02.showSoftInput(this, 0);
            return;
        L10:
            this.f8872l = true;
        }

        public void setSearchView(SearchView r12) {
            this.f8871f = r12;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int r12) {
            super.setThreshold(r12);
            this.f8870e = r12;
        }
    }

    static {
        c1 r42 = null;
        if (Build.VERSION.SDK_INT >= 29) goto L9;
        c1 r22 = new c1();
        r22.f13774a = null;
        r22.f13775b = null;
        r22.f13776c = null;
        c1.a();
        Method r43 = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);     // Catch: NoSuchMethodException -> L11
        r22.f13774a = r43;     // Catch: NoSuchMethodException -> L11
        r43.setAccessible(true);     // Catch: NoSuchMethodException -> L11
    L14:
        Method r44 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);     // Catch: NoSuchMethodException -> L12
        r22.f13775b = r44;     // Catch: NoSuchMethodException -> L12
        r44.setAccessible(true);     // Catch: NoSuchMethodException -> L12
    L16:
        Method r12 = AutoCompleteTextView.class.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});     // Catch: NoSuchMethodException -> L13
        r22.f13776c = r12;     // Catch: NoSuchMethodException -> L13
        r12.setAccessible(true);     // Catch: NoSuchMethodException -> L13
    L8:
        r42 = r22;
    L9:
        f8832l0 = r42;
    }

    public SearchView(Context r22) {
        this(r22, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence r32) {
        SearchAutoComplete r02 = this.f8864u;
        r02.setText(r32);
        if (TextUtils.isEmpty(r32) == false) goto L5;
        int r33 = 0;
    L6:
        r02.setSelection(r33);
        return;
    L5:
        r33 = r32.length();
        goto L6
    }

    @Override // m.b
    public final void a() {
        if (this.f8857e0 == false) goto L5;
        return;
    L5:
        this.f8857e0 = true;
        SearchAutoComplete r02 = this.f8864u;
        int r12 = r02.getImeOptions();
        this.f8858f0 = r12;
        r02.setImeOptions(r12 | 33554432);
        r02.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f8853a0 = true;
        super.clearFocus();
        SearchAutoComplete r02 = this.f8864u;
        r02.clearFocus();
        r02.setImeVisibility(false);
        this.f8853a0 = false;
    }

    @Override // m.b
    public final void d() {
        SearchAutoComplete r02 = this.f8864u;
        r02.setText("");
        r02.setSelection(r02.length());
        this.f8856d0 = "";
        clearFocus();
        x(true);
        r02.setImeOptions(this.f8858f0);
        this.f8857e0 = false;
    }

    public int getImeOptions() {
        return this.f8864u.getImeOptions();
    }

    public int getInputType() {
        return this.f8864u.getInputType();
    }

    public int getMaxWidth() {
        return this.f8854b0;
    }

    public CharSequence getQuery() {
        return this.f8864u.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence r02 = this.f8851V;
        if (r02 != null) goto L13;
        SearchableInfo r03 = this.f8859g0;
        if (r03 == null) goto L11;
        if (r03.getHintId() == 0) goto L11;
        return getContext().getText(this.f8859g0.getHintId());
    L11:
        return this.f8844O;
    L13:
        return r02;
    }

    public int getSuggestionCommitIconResId() {
        return this.L;
    }

    public int getSuggestionRowLayout() {
        return this.f8843K;
    }

    public A1.c getSuggestionsAdapter() {
        return this.f8849T;
    }

    public final Intent k(Uri r22, String r32, String r42, String r52) {
        Intent r02 = new Intent(r32);
        r02.addFlags(268435456);
        if (r22 == null) goto L5;
        r02.setData(r22);
    L5:
        r02.putExtra("user_query", this.f8856d0);
        if (r52 == null) goto L8;
        r02.putExtra("query", r52);
    L8:
        if (r42 == null) goto L10;
        r02.putExtra("intent_extra_data_key", r42);
    L10:
        Bundle r23 = this.f8860h0;
        if (r23 == null) goto L13;
        r02.putExtra("app_data", r23);
    L13:
        r02.setComponent(this.f8859g0.getSearchActivity());
        return r02;
    }

    public final Intent l(Intent r9, SearchableInfo r10) {
        ComponentName r02 = r10.getSearchActivity();
        Intent r12 = new Intent("android.intent.action.SEARCH");
        r12.setComponent(r02);
        PendingIntent r13 = PendingIntent.getActivity(getContext(), 0, r12, 1107296256);
        Bundle r22 = new Bundle();
        Bundle r32 = this.f8860h0;
        if (r32 == null) goto L5;
        r22.putParcelable("app_data", r32);
    L5:
        Intent r33 = new Intent(r9);
        Resources r92 = getResources();
        if (r10.getVoiceLanguageModeId() == 0) goto L8;
        String r42 = r92.getString(r10.getVoiceLanguageModeId());
    L9:
        String r6 = null;
        if (r10.getVoicePromptTextId() == 0) goto L12;
        String r52 = r92.getString(r10.getVoicePromptTextId());
    L14:
        if (r10.getVoiceLanguageId() == 0) goto L16;
        String r93 = r92.getString(r10.getVoiceLanguageId());
    L18:
        if (r10.getVoiceMaxResults() == 0) goto L20;
        int r102 = r10.getVoiceMaxResults();
    L21:
        r33.putExtra("android.speech.extra.LANGUAGE_MODEL", r42);
        r33.putExtra("android.speech.extra.PROMPT", r52);
        r33.putExtra("android.speech.extra.LANGUAGE", r93);
        r33.putExtra("android.speech.extra.MAX_RESULTS", r102);
        if (r02 == null) goto L25;
        r6 = r02.flattenToShortString();
    L25:
        r33.putExtra("calling_package", r6);
        r33.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", r13);
        r33.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", r22);
        return r33;
    L20:
        r102 = 1;
        goto L21
    L16:
        r93 = null;
        goto L18
    L12:
        r52 = null;
        goto L14
    L8:
        r42 = "free_form";
        goto L9
    }

    public final void m() {
        int r02 = Build.VERSION.SDK_INT;
        SearchAutoComplete r22 = this.f8864u;
        if (r02 < 29) goto L5;
        c.a(r22);
        return;
    L5:
        c1 r03 = f8832l0;
        r03.getClass();
        c1.a();
        Method r32 = r03.f13774a;
        if (r32 != null) goto L14;
    L8:
        r03.getClass();
        c1.a();
        Method r04 = r03.f13775b;
        if (r04 == null) goto L19;
        r04.invoke(r22, new Object[0]);     // Catch: Exception -> L12
        return;
    L20:
        return;
    L19:
        return;
    L14:
        r32.invoke(r22, new Object[0]);     // Catch: Exception -> L13
        goto L8
    }

    public final void n() {
        SearchAutoComplete r02 = this.f8864u;
        if (TextUtils.isEmpty(r02.getText()) == true) goto L5;
        r02.setText("");
        r02.requestFocus();
        r02.setImeVisibility(true);
        return;
    L5:
        if (this.f8847R == false) goto L9;
        clearFocus();
        x(true);
        return;
    }

    public final void o(int r7) {
        Cursor r12 = this.f8849T.f250c;
        if (r12 != null) goto L5;
    L36:
        SearchAutoComplete r02 = this.f8864u;
        r02.setImeVisibility(false);
        r02.dismissDropDown();
        return;
    L5:
        if (r12.moveToPosition(r7) == false) goto L36;
        Intent r72 = null;
        int r22 = g1.f13794C;     // Catch: RuntimeException -> L10
        String r23 = g1.h(r12, r12.getColumnIndex("suggest_intent_action"));     // Catch: RuntimeException -> L10
        if (r23 != null) goto L12;
        r23 = this.f8859g0.getSuggestIntentAction();     // Catch: RuntimeException -> L10
    L12:
        if (r23 != null) goto L14;
        r23 = "android.intent.action.SEARCH";
    L14:
        String r32 = g1.h(r12, r12.getColumnIndex("suggest_intent_data"));     // Catch: RuntimeException -> L10
        if (r32 != null) goto L17;
        r32 = this.f8859g0.getSuggestIntentData();     // Catch: RuntimeException -> L10
    L17:
        if (r32 == null) goto L21;
        String r42 = g1.h(r12, r12.getColumnIndex("suggest_intent_data_id"));     // Catch: RuntimeException -> L10
        if (r42 == null) goto L21;
        r32 = r32 + "/" + Uri.encode(r42);     // Catch: RuntimeException -> L10
    L21:
        if (r32 != null) goto L23;
        Uri r33 = null;
    L24:
        r72 = k(r33, r23, g1.h(r12, r12.getColumnIndex("suggest_intent_extra_data")), g1.h(r12, r12.getColumnIndex("suggest_intent_query")));     // Catch: RuntimeException -> L10
    L30:
        if (r72 == null) goto L36;
        getContext().startActivity(r72);     // Catch: RuntimeException -> L34
    L34:
        e = move-exception;
        Log.e("SearchView", "Failed launch activity: " + r72, e);
        goto L36
    L23:
        r33 = Uri.parse(r32);     // Catch: RuntimeException -> L10
    L10:
        e = move-exception;
        int r13 = r12.getPosition();     // Catch: RuntimeException -> L28
    L29:
        Log.w("SearchView", "Search suggestions cursor at row " + r13 + " returned exception.", e);
    L28:
        r13 = -1;
        goto L29
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f8861i0);
        post(this.f8862j0);
        super.onDetachedFromWindow();
    }

    @Override // o.A0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r52, int r6, int r7, int r8, int r9) {
        super.onLayout(r52, r6, r7, r8, r9);
        if (r52 == false) goto L9;
        int[] r53 = this.f8839G;
        SearchAutoComplete r62 = this.f8864u;
        r62.getLocationInWindow(r53);
        int[] r82 = this.f8840H;
        getLocationInWindow(r82);
        int r12 = r53[1] - r82[1];
        int r54 = r53[0] - r82[0];
        int r83 = r62.getWidth() + r54;
        int r22 = r62.getHeight() + r12;
        Rect r32 = this.f8837E;
        r32.set(r54, r12, r83, r22);
        int r55 = r32.left;
        int r84 = r32.right;
        int r92 = r9 - r7;
        Rect r72 = this.f8838F;
        r72.set(r55, 0, r84, r92);
        e1 r56 = this.f8836D;
        if (r56 != null) goto L7;
        e1 r57 = new e1(r72, r32, r62);
        this.f8836D = r57;
        setTouchDelegate(r57);
        return;
    L7:
        r56.f13781b.set(r72);
        Rect r63 = r56.f13783d;
        r63.set(r72);
        int r73 = -r56.f13784e;
        r63.inset(r73, r73);
        r56.f13782c.set(r32);
        return;
    }

    @Override // o.A0, android.view.View
    public final void onMeasure(int r42, int r52) {
        if (this.f8848S == false) goto L6;
        super.onMeasure(r42, r52);
        return;
    L6:
        int r02 = View.MeasureSpec.getMode(r42);
        int r43 = View.MeasureSpec.getSize(r42);
        if (r02 == Integer.MIN_VALUE) goto L18;
        if (r02 == 0) goto L14;
        if (r02 != 1073741824) goto L22;
        int r03 = this.f8854b0;
        if (r03 <= 0) goto L22;
        r43 = Math.min(r03, r43);
    L22:
        int r04 = View.MeasureSpec.getMode(r52);
        int r53 = View.MeasureSpec.getSize(r52);
        if (r04 == Integer.MIN_VALUE) goto L27;
        if (r04 != 0) goto L28;
        r53 = getPreferredHeight();
    L28:
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r43, 1073741824), View.MeasureSpec.makeMeasureSpec(r53, 1073741824));
        return;
    L27:
        r53 = Math.min(getPreferredHeight(), r53);
        goto L28
    L14:
        r43 = this.f8854b0;
        if (r43 > 0) goto L22;
        r43 = getPreferredWidth();
        goto L22
    L18:
        int r05 = this.f8854b0;
        if (r05 <= 0) goto L21;
        r43 = Math.min(r05, r43);
        goto L22
    L21:
        r43 = Math.min(getPreferredWidth(), r43);
        goto L22
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable r22) {
        if ((r22 instanceof d1) == true) goto L6;
        super.onRestoreInstanceState(r22);
        return;
    L6:
        d1 r23 = (d1) r22;
        super.onRestoreInstanceState(r23.f891a);
        x(r23.f13777c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        d1 r12 = new d1(super.onSaveInstanceState());
        r12.f13777c = this.f8848S;
        return r12;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean r12) {
        super.onWindowFocusChanged(r12);
        post(this.f8861i0);
    }

    public final void p(int r32) {
        Editable r02 = this.f8864u.getText();
        Cursor r12 = this.f8849T.f250c;
        if (r12 != null) goto L6;
        return;
    L6:
        if (r12.moveToPosition(r32) == false) goto L11;
        String r33 = this.f8849T.c(r12);
        if (r33 == null) goto L10;
        setQuery(r33);
        return;
    L10:
        setQuery(r02);
        return;
    L11:
        setQuery(r02);
    }

    public final void q(CharSequence r12) {
        setQuery(r12);
    }

    public final void r() {
        SearchAutoComplete r02 = this.f8864u;
        Editable r12 = r02.getText();
        if (r12 != null) goto L5;
        return;
    L5:
        if (TextUtils.getTrimmedLength(r12) > 0) goto L7;
        return;
    L7:
        if (this.f8859g0 == null) goto L9;
        Intent r13 = k(null, "android.intent.action.SEARCH", null, r12.toString());
        getContext().startActivity(r13);
    L9:
        r02.setImeVisibility(false);
        r02.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int r32, Rect r42) {
        if (this.f8853a0 == false) goto L6;
        return false;
    L6:
        if (isFocusable() == true) goto L9;
        return false;
    L9:
        if (this.f8848S == true) goto L15;
        boolean r33 = this.f8864u.requestFocus(r32, r42);
        if (r33 == false) goto L13;
        x(false);
    L13:
        return r33;
    L15:
        return super.requestFocus(r32, r42);
    }

    public final void s() {
        boolean r02 = TextUtils.isEmpty(this.f8864u.getText());
        if (r02 == true) goto L5;
    L10:
        int r12 = 0;
    L11:
        ImageView r22 = this.f8833A;
        r22.setVisibility(r12);
        Drawable r13 = r22.getDrawable();
        if (r13 == null) goto L18;
        if (r02 == true) goto L15;
        int[] r03 = ViewGroup.ENABLED_STATE_SET;
    L16:
        r13.setState(r03);
        return;
    L15:
        r03 = ViewGroup.EMPTY_STATE_SET;
        goto L16
    L18:
        return;
    L5:
        if (this.f8847R == true) goto L7;
    L9:
        r12 = 8;
        goto L11
    L7:
        if (this.f8857e0 == true) goto L9;
        goto L9
    }

    public void setAppSearchData(Bundle r12) {
        this.f8860h0 = r12;
    }

    public void setIconified(boolean r22) {
        if (r22 == false) goto L4;
        n();
        return;
    L4:
        x(false);
        SearchAutoComplete r23 = this.f8864u;
        r23.requestFocus();
        r23.setImeVisibility(true);
        View.OnClickListener r24 = this.f8846Q;
        if (r24 == null) goto L9;
        r24.onClick(this);
        return;
    }

    public void setIconifiedByDefault(boolean r22) {
        if (this.f8847R != r22) goto L5;
        return;
    L5:
        this.f8847R = r22;
        x(r22);
        u();
    }

    public void setImeOptions(int r22) {
        this.f8864u.setImeOptions(r22);
    }

    public void setInputType(int r22) {
        this.f8864u.setInputType(r22);
    }

    public void setMaxWidth(int r12) {
        this.f8854b0 = r12;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener r12) {
        this.f8845P = r12;
    }

    public void setOnSearchClickListener(View.OnClickListener r12) {
        this.f8846Q = r12;
    }

    public void setQueryHint(CharSequence r12) {
        this.f8851V = r12;
        u();
    }

    public void setQueryRefinementEnabled(boolean r32) {
        this.f8852W = r32;
        A1.c r02 = this.f8849T;
        if ((r02 instanceof g1) == false) goto L10;
        g1 r03 = (g1) r02;
        if (r32 == false) goto L7;
        int r33 = 2;
    L8:
        r03.f13805u = r33;
        return;
    L7:
        r33 = 1;
        goto L8
    }

    public void setSearchableInfo(SearchableInfo r7) {
        this.f8859g0 = r7;
        Intent r02 = null;
        boolean r12 = true;
        SearchAutoComplete r22 = this.f8864u;
        if (r7 == null) goto L20;
        r22.setThreshold(r7.getSuggestThreshold());
        r22.setImeOptions(this.f8859g0.getImeOptions());
        int r72 = this.f8859g0.getInputType();
        if ((r72 & 15) != 1) goto L9;
        r72 = r72 & (-65537);
        if (this.f8859g0.getSuggestAuthority() == null) goto L9;
        r72 = r72 | 589824;
    L9:
        r22.setInputType(r72);
        A1.c r73 = this.f8849T;
        if (r73 == null) goto L13;
        r73.b(null);
    L13:
        if (this.f8859g0.getSuggestAuthority() == null) goto L19;
        g1 r74 = new g1(getContext(), this, this.f8859g0, this.f8863k0);
        this.f8849T = r74;
        r22.setAdapter(r74);
        g1 r75 = (g1) this.f8849T;
        if (this.f8852W == false) goto L17;
        int r32 = 2;
    L18:
        r75.f13805u = r32;
        goto L19
    L17:
        r32 = 1;
    L19:
        u();
    L20:
        SearchableInfo r76 = this.f8859g0;
        boolean r33 = false;
        if (r76 != null) goto L23;
    L36:
        this.f8855c0 = r33;
        if (r33 == false) goto L39;
        r22.setPrivateImeOptions("nm");
    L39:
        x(this.f8848S);
        return;
    L23:
        if (r76.getVoiceSearchEnabled() == false) goto L36;
        if (this.f8859g0.getVoiceSearchLaunchWebSearch() == false) goto L28;
        r02 = this.M;
    L30:
        if (r02 == null) goto L36;
        if (getContext().getPackageManager().resolveActivity(r02, 65536) != null) goto L35;
        r12 = false;
    L35:
        r33 = r12;
        goto L36
    L28:
        if (this.f8859g0.getVoiceSearchLaunchRecognizer() == false) goto L30;
        r02 = this.N;
        goto L30
    }

    public void setSubmitButtonEnabled(boolean r12) {
        this.f8850U = r12;
        x(this.f8848S);
    }

    public void setSuggestionsAdapter(A1.c r22) {
        this.f8849T = r22;
        this.f8864u.setAdapter(r22);
    }

    public final void t() {
        if (this.f8864u.hasFocus() == false) goto L5;
        int[] r02 = ViewGroup.FOCUSED_STATE_SET;
    L6:
        Drawable r12 = this.f8866w.getBackground();
        if (r12 == null) goto L9;
        r12.setState(r02);
    L9:
        Drawable r13 = this.f8867x.getBackground();
        if (r13 == null) goto L12;
        r13.setState(r02);
    L12:
        invalidate();
        return;
    L5:
        r02 = ViewGroup.EMPTY_STATE_SET;
        goto L6
    }

    public final void u() {
        CharSequence r02 = getQueryHint();
        if (r02 != null) goto L5;
        r02 = "";
    L5:
        boolean r12 = this.f8847R;
        SearchAutoComplete r22 = this.f8864u;
        if (r12 == false) goto L11;
        Drawable r13 = this.f8842J;
        if (r13 == null) goto L11;
        int r32 = (int) (r22.getTextSize() * 1.25d);
        r13.setBounds(0, 0, r32, r32);
        SpannableStringBuilder r33 = new SpannableStringBuilder("   ");
        r33.setSpan(new ImageSpan(r13), 1, 2, 33);
        r33.append(r02);
        r02 = r33;
    L11:
        r22.setHint(r02);
    }

    public final void v() {
        if (this.f8850U == true) goto L7;
        if (this.f8855c0 == true) goto L7;
    L13:
        int r02 = 8;
    L14:
        this.f8867x.setVisibility(r02);
        return;
    L7:
        if (this.f8848S == true) goto L13;
        if (this.f8869z.getVisibility() != 0) goto L11;
    L12:
        r02 = 0;
        goto L14
    L11:
        if (this.f8834B.getVisibility() != 0) goto L13;
        goto L12
    }

    public final void w(boolean r22) {
        boolean r02 = this.f8850U;
        if (r02 == false) goto L15;
        if (r02 == true) goto L8;
        if (this.f8855c0 == false) goto L15;
    L8:
        if (this.f8848S == true) goto L15;
        if (hasFocus() == false) goto L15;
        if (r22 == false) goto L13;
    L14:
        int r23 = 0;
    L16:
        this.f8869z.setVisibility(r23);
        return;
    L13:
        if (this.f8855c0 == false) goto L14;
    L15:
        r23 = 8;
        goto L16
    }

    public final void x(boolean r7) {
        this.f8848S = r7;
        int r02 = 8;
        if (r7 == false) goto L5;
        int r22 = 0;
    L6:
        boolean r32 = TextUtils.isEmpty(this.f8864u.getText());
        this.f8868y.setVisibility(r22);
        w(!r32);
        if (r7 == false) goto L9;
        int r72 = 8;
    L10:
        this.f8865v.setVisibility(r72);
        ImageView r73 = this.f8841I;
        if (r73.getDrawable() != null) goto L13;
    L16:
        int r23 = 8;
    L17:
        r73.setVisibility(r23);
        s();
        if (this.f8855c0 == true) goto L20;
    L23:
        this.f8834B.setVisibility(r02);
        v();
        return;
    L20:
        if (this.f8848S == true) goto L23;
        if (r32 == false) goto L23;
        this.f8869z.setVisibility(8);
        r02 = 0;
        goto L23
    L13:
        if (this.f8847R == true) goto L16;
        r23 = 0;
        goto L17
    L9:
        r72 = 0;
        goto L10
    L5:
        r22 = 8;
        goto L6
    }

    public SearchView(Context r22, AttributeSet r32) {
        this(r22, r32, R.attr.searchViewStyle);
    }

    public SearchView(Context r20, AttributeSet r21, int r22) {
        super(r20, r21, r22);
        this.f8837E = new Rect();
        this.f8838F = new Rect();
        this.f8839G = new int[2];
        this.f8840H = new int[2];
        this.f8861i0 = new V0(this, 0);
        this.f8862j0 = new V0(this, 1);
        this.f8863k0 = new WeakHashMap();
        a r9 = new a(this);
        b r10 = new b(this);
        Y0 r11 = new Y0(this);
        C1418L r12 = new C1418L(this, 1);
        B0 r13 = new B0(this, 1);
        U0 r14 = new U0(this);
        int[] r23 = AbstractC1133a.f12223u;
        TypedArray r15 = r20.obtainStyledAttributes(r21, r23, r22, 0);
        C1278f r152 = new C1278f(r20, r15);
        N.g(this, r20, r23, r21, r15, r22);
        LayoutInflater.from(r20).inflate(r15.getResourceId(9, R.layout.abc_search_view), this, true);
        SearchAutoComplete r02 = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f8864u = r02;
        r02.setSearchView(this);
        this.f8865v = findViewById(R.id.search_edit_frame);
        View r16 = findViewById(R.id.search_plate);
        this.f8866w = r16;
        View r42 = findViewById(R.id.submit_area);
        this.f8867x = r42;
        ImageView r52 = (ImageView) findViewById(R.id.search_button);
        this.f8868y = r52;
        ImageView r7 = (ImageView) findViewById(R.id.search_go_btn);
        this.f8869z = r7;
        ImageView r24 = (ImageView) findViewById(R.id.search_close_btn);
        this.f8833A = r24;
        ImageView r8 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f8834B = r8;
        ImageView r102 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f8841I = r102;
        r16.setBackground(r152.t(10));
        r42.setBackground(r152.t(14));
        r52.setImageDrawable(r152.t(13));
        r7.setImageDrawable(r152.t(7));
        r24.setImageDrawable(r152.t(4));
        r8.setImageDrawable(r152.t(16));
        r102.setImageDrawable(r152.t(13));
        this.f8842J = r152.t(12);
        AbstractC1693g.P(r52, getResources().getString(R.string.abc_searchview_description_search));
        this.f8843K = r15.getResourceId(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.L = r15.getResourceId(5, 0);
        r52.setOnClickListener(r9);
        r24.setOnClickListener(r9);
        r7.setOnClickListener(r9);
        r8.setOnClickListener(r9);
        r02.setOnClickListener(r9);
        r02.addTextChangedListener(r14);
        r02.setOnEditorActionListener(r11);
        r02.setOnItemClickListener(r12);
        r02.setOnItemSelectedListener(r13);
        r02.setOnKeyListener(r10);
        r02.setOnFocusChangeListener(new W0(this));
        setIconifiedByDefault(r15.getBoolean(8, true));
        int r43 = r15.getDimensionPixelSize(1, -1);
        if (r43 == (-1)) goto L5;
        setMaxWidth(r43);
    L5:
        this.f8844O = r15.getText(6);
        this.f8851V = r15.getText(11);
        int r25 = r15.getInt(3, -1);
        if (r25 == (-1)) goto L8;
        setImeOptions(r25);
    L8:
        int r26 = r15.getInt(2, -1);
        if (r26 == (-1)) goto L11;
        setInputType(r26);
    L11:
        setFocusable(r15.getBoolean(0, true));
        r152.G();
        Intent r17 = new Intent("android.speech.action.WEB_SEARCH");
        this.M = r17;
        r17.addFlags(268435456);
        r17.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent r18 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.N = r18;
        r18.addFlags(268435456);
        View r03 = findViewById(r02.getDropDownAnchor());
        this.f8835C = r03;
        if (r03 == null) goto L14;
        r03.addOnLayoutChangeListener(new X0(this));
    L14:
        x(this.f8847R);
        u();
    }

    public void setOnCloseListener(Z0 r12) {
    }

    public void setOnQueryTextListener(a1 r12) {
    }

    public void setOnSuggestionListener(b1 r12) {
    }
}
