package com.mapbox.maps.attribution;

import B3.AbstractC0083h;
import H4.a;
import K5.m;
import android.content.Context;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import com.mapbox.maps.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.C1553s;

/* loaded from: classes.dex */
public class AttributionParser {
    private static final String COPYRIGHT = "© ";
    public static final Companion Companion = null;
    private static final String EMPTY_STRING = "";
    private static final List<String> IMPROVE_MAP_URLS = null;
    private static final String IMPROVE_THIS_MAP = "Improve this map";
    private final String attributionData;
    private final Set<a> attributions;
    private final WeakReference<Context> context;
    private final List<a> extraAttributions;
    private final boolean withCopyrightSign;
    private final boolean withImproveMap;
    private final boolean withMapboxAttribution;
    private final boolean withMapboxGeofencingConsent;
    private final boolean withMapboxPrivacyPolicy;
    private final boolean withTelemetryAttribution;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static final /* synthetic */ Spanned access$fromHtml(Companion r02, String r12) {
            return r02.fromHtml(r12);
        }

        private final Spanned fromHtml(String r32) {
            if (Build.VERSION.SDK_INT < 24) goto L5;
            Spanned r33 = AbstractC0083h.h(r32);
            l.f(r33, "{\n        Html.fromHtml(…HTML_MODE_LEGACY)\n      }");
            return r33;
        L5:
            Spanned r34 = Html.fromHtml(r32);
            l.f(r34, "{\n        @Suppress(\"DEP…ml.fromHtml(html)\n      }");
            return r34;
        }

        public final List<String> getIMPROVE_MAP_URLS() {
            return AttributionParser.access$getIMPROVE_MAP_URLS$cp();
        }

        private Companion() {
        }
    }

    public static final class Options {
        private static final Companion Companion = null;

        @Deprecated
        public static final String HTML_STYLE_REGEX = "<(\"[^\"]*\"|'[^']*'|[^'\">])*>";
        private String[] attributionDataStringArray;
        private final WeakReference<Context> context;
        private List<a> extraAttributions;
        private List<String> stringLiteralArray;
        private boolean withCopyrightSign;
        private boolean withImproveMap;
        private boolean withMapboxAttribution;
        private boolean withMapboxGeofencingConsent;
        private boolean withMapboxPrivacyPolicy;
        private boolean withTelemetryAttribution;

        public static final class Companion {
            public /* synthetic */ Companion(f r12) {
                this();
            }

            private Companion() {
            }
        }

        static {
            Companion = new Companion(null);
        }

        public Options(Context r22) {
            l.g(r22, "context");
            this.context = new WeakReference(r22);
            this.withImproveMap = true;
            this.withCopyrightSign = true;
            this.withMapboxAttribution = true;
            this.withMapboxPrivacyPolicy = true;
            this.withMapboxGeofencingConsent = true;
            this.stringLiteralArray = new ArrayList();
            this.extraAttributions = C1553s.f14914a;
        }

        private final boolean hasValidHTMLTag(String r22) {
            return Pattern.compile(HTML_STYLE_REGEX).matcher(r22).find();
        }

        private final String parseAttribution(String[] r6) {
            StringBuilder r02 = new StringBuilder();
            int r12 = r6.length;
            int r22 = 0;
        L3:
            if (r22 >= r12) goto L11;
            String r32 = r6[r22];
            if (r32.length() <= 0) goto L10;
            if (hasValidHTMLTag(r32) == false) goto L9;
            r02.append(r32);
            goto L10
        L9:
            this.stringLiteralArray.add(r32);
        L10:
            r22 = r22 + 1;
            goto L3
        L11:
            String r62 = r02.toString();
            l.f(r62, "builder.toString()");
            return r62;
        }

        public final AttributionParser build() {
            String[] r02 = this.attributionDataStringArray;
            if (r02 == null) goto L7;
            l.d(r02);
            String r32 = parseAttribution(r02);
            AttributionParser r03 = new AttributionParser(this.context, r32, this.withImproveMap, this.withCopyrightSign, this.withTelemetryAttribution, this.withMapboxAttribution, this.withMapboxPrivacyPolicy, this.withMapboxGeofencingConsent, this.extraAttributions);
            r03.parse();
            AttributionParser.access$parseStringLiteralToAttributions(r03, this.stringLiteralArray);
            return r03;
        L7:
            throw new IllegalStateException("Using builder without providing attribution data");
        }

        public final Options withAttributionData(String... r22) {
            l.g(r22, "attributionData");
            this.attributionDataStringArray = (String[]) Arrays.copyOf(r22, r22.length);
            return this;
        }

        public final Options withCopyrightSign(boolean r12) {
            this.withCopyrightSign = r12;
            return this;
        }

        public final Options withExtraAttributions(List<a> r22) {
            l.g(r22, "attributions");
            this.extraAttributions = r22;
            return this;
        }

        public final Options withImproveMap(boolean r12) {
            this.withImproveMap = r12;
            return this;
        }

        public final Options withMapboxAttribution(boolean r12) {
            this.withMapboxAttribution = r12;
            return this;
        }

        public final Options withMapboxGeofencingConsent(boolean r12) {
            this.withMapboxGeofencingConsent = r12;
            return this;
        }

        public final Options withMapboxPrivacyPolicy(boolean r12) {
            this.withMapboxPrivacyPolicy = r12;
            return this;
        }

        public final Options withTelemetryAttribution(boolean r12) {
            this.withTelemetryAttribution = r12;
            return this;
        }
    }

    static {
        Companion = new Companion(null);
        ArrayList r02 = new ArrayList();
        IMPROVE_MAP_URLS = r02;
        r02.add("https://www.mapbox.com/feedback/");
        r02.add("https://www.mapbox.com/map-feedback/");
        r02.add("https://apps.mapbox.com/feedback/");
    }

    public AttributionParser(WeakReference<Context> r22, String r32, boolean r42, boolean r52, boolean r6, boolean r7, boolean r8, boolean r9, List<a> r10) {
        l.g(r22, "context");
        l.g(r32, "attributionData");
        l.g(r10, "extraAttributions");
        this.context = r22;
        this.attributionData = r32;
        this.withImproveMap = r42;
        this.withCopyrightSign = r52;
        this.withTelemetryAttribution = r6;
        this.withMapboxAttribution = r7;
        this.withMapboxPrivacyPolicy = r8;
        this.withMapboxGeofencingConsent = r9;
        this.extraAttributions = r10;
        this.attributions = new LinkedHashSet();
    }

    public static final /* synthetic */ List access$getIMPROVE_MAP_URLS$cp() {
        return IMPROVE_MAP_URLS;
    }

    public static final /* synthetic */ void access$parseStringLiteralToAttributions(AttributionParser r02, List r12) {
        r02.parseStringLiteralToAttributions(r12);
    }

    private final void addAdditionalAttributions() {
        Context r02 = this.context.get();
        if (this.withTelemetryAttribution == false) goto L11;
        Set<a> r12 = this.attributions;
        if (r02 == null) goto L8;
        String r32 = r02.getString(R.string.mapbox_telemetrySettings);
        if (r32 == null) goto L8;
    L9:
        r12.add(new a(r32, "https://www.mapbox.com/telemetry/"));
    L8:
        r32 = "Mapbox Telemetry";
    L11:
        if (this.withMapboxGeofencingConsent == false) goto L19;
        Set<a> r13 = this.attributions;
        if (r02 == null) goto L16;
        String r33 = r02.getString(R.string.mapbox_geofencing_consent);
        if (r33 == null) goto L16;
    L17:
        r13.add(new a(r33, "geofencing_url_marker"));
    L16:
        r33 = "Mapbox Geofencing";
    L19:
        if (this.withMapboxPrivacyPolicy == false) goto L26;
        Set<a> r14 = this.attributions;
        if (r02 == null) goto L24;
        String r03 = r02.getString(R.string.mapbox_privacy_policy);
        if (r03 == null) goto L24;
    L25:
        r14.add(new a(r03, "https://www.mapbox.com/legal/privacy#product-privacy-policy/"));
    L24:
        r03 = "Mapbox Privacy Policy";
    L26:
        this.attributions.addAll(this.extraAttributions);
    }

    public static /* synthetic */ String createAttributionString$default(AttributionParser r02, boolean r12, int r22, Object r32) {
        if (r32 != null) goto L9;
        if ((r22 & 1) == 0) goto L7;
        r12 = false;
    L7:
        return r02.createAttributionString(r12);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAttributionString");
    }

    private final boolean isImproveThisMapAnchor(String r22) {
        return l.c(r22, IMPROVE_THIS_MAP);
    }

    private final boolean isUrlValid(String r22) {
        if (isValidForImproveThisMap(r22) == true) goto L5;
    L7:
        return false;
    L5:
        if (isValidForMapbox(r22) == false) goto L7;
        return true;
    }

    private final boolean isValidForImproveThisMap(String r22) {
        if (this.withImproveMap == false) goto L5;
    L8:
        return true;
    L5:
        if (IMPROVE_MAP_URLS.contains(r22) == false) goto L8;
        return false;
    }

    private final boolean isValidForMapbox(String r22) {
        if (this.withMapboxAttribution == false) goto L5;
    L8:
        return true;
    L5:
        if (l.c(r22, "https://www.mapbox.com/about/maps/") == false) goto L8;
        return false;
    }

    private final String parseAnchorValue(SpannableStringBuilder r42, URLSpan r52) {
        int r02 = r42.getSpanStart(r52);
        int r53 = r42.getSpanEnd(r52);
        char[] r12 = new char[r53 - r02];
        r42.getChars(r02, r53, r12, 0);
        return stripCopyright(new String(r12));
    }

    private final void parseAttributions() {
        Spanned r02 = Companion.access$fromHtml(Companion, this.attributionData);
        l.e(r02, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
        SpannableStringBuilder r03 = (SpannableStringBuilder) r02;
        int r32 = 0;
        URLSpan[] r12 = (URLSpan[]) r03.getSpans(0, r03.length(), URLSpan.class);
        l.f(r12, "urlSpans");
        int r22 = r12.length;
    L3:
        if (r32 >= r22) goto L5;
        URLSpan r42 = r12[r32];
        l.f(r42, "urlSpan");
        parseUrlSpan(r03, r42);
        r32 = r32 + 1;
        goto L3
    }

    private final void parseStringLiteralToAttributions(List<String> r52) {
        Iterator<String> r53 = r52.iterator();
    L4:
        if (r53.hasNext() == false) goto L9;
        String r02 = r53.next();
        String r03 = Companion.access$fromHtml(Companion, r02).toString();
        if (this.withCopyrightSign == true) goto L8;
        r03 = stripCopyright(r03);
    L8:
        this.attributions.add(new a(r03, EMPTY_STRING));
        goto L4
    }

    private final void parseUrlSpan(SpannableStringBuilder r32, URLSpan r42) {
        String r02 = r42.getURL();
        l.f(r02, "url");
        if (isUrlValid(r02) == false) goto L12;
        String r33 = parseAnchorValue(r32, r42);
        if (isImproveThisMapAnchor(r33) == true) goto L7;
    L10:
        this.attributions.add(new a(r33, r02));
        return;
    L7:
        if (this.withImproveMap == true) goto L9;
        return;
    L9:
        r33 = translateImproveThisMapAnchor(r33);
        goto L10
    }

    private final String stripCopyright(String r32) {
        if (this.withCopyrightSign == false) goto L5;
        return r32;
    L5:
        if (m.i0(r32, COPYRIGHT, false) == false) goto L9;
        String r33 = r32.substring(2, r32.length());
        l.f(r33, "this as java.lang.String…ing(startIndex, endIndex)");
        return r33;
    L9:
        return r32;
    }

    private final String translateImproveThisMapAnchor(String r22) {
        Context r02 = this.context.get();
        if (r02 == null) goto L6;
        String r23 = r02.getString(R.string.mapbox_telemetryImproveMap);
        l.f(r23, "context.getString(R.stri…pbox_telemetryImproveMap)");
        return r23;
    L6:
        return r22;
    }

    public final String createAttributionString() {
        return createAttributionString$default(this, false, 1, null);
    }

    public final Set<a> getAttributions() {
        return this.attributions;
    }

    public final void parse() {
        parseAttributions();
        addAdditionalAttributions();
    }

    public final String createAttributionString(boolean r6) {
        boolean r02 = this.attributions.isEmpty();
        String r12 = EMPTY_STRING;
        if (r02 == false) goto L6;
        return EMPTY_STRING;
    L6:
        if (this.withCopyrightSign == true) goto L9;
        r12 = COPYRIGHT;
    L9:
        StringBuilder r03 = new StringBuilder(r12);
        Iterator<a> r13 = this.attributions.iterator();
        int r22 = 0;
    L11:
        if (r13.hasNext() == false) goto L21;
        a r32 = r13.next();
        r22 = r22 + 1;
        if (r6 == true) goto L15;
        String r33 = r32.f2797a;
    L18:
        r03.append(r33);
        if (r22 == this.attributions.size()) goto L11;
        r03.append(" / ");
        goto L11
    L15:
        r33 = r32.f2797a;
        if (l.c(r33, "OpenStreetMap") == false) goto L18;
        r33 = "OSM";
        goto L18
    L21:
        String r62 = r03.toString();
        l.f(r62, "stringBuilder.toString()");
        return r62;
    }
}
