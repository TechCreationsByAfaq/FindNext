package com.mapbox.common;

import S0.r;
import android.content.SharedPreferences;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.bindgen.None;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class SettingsServiceHelper {
    public static final Companion Companion = null;
    private static final String MAPBOX_PREFERENCES_NAME = "mapbox_settings";
    private static final InterfaceC1505e preferences$delegate = null;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private final SharedPreferences getPreferences() {
            return (SharedPreferences) SettingsServiceHelper.access$getPreferences$delegate$cp().getValue();
        }

        public final void clear$common_release() {
            SharedPreferences.Editor r02 = getPreferences().edit();
            r02.clear();
            r02.apply();
        }

        public final Expected<String, None> erase(String r22) {
            l.g(r22, "key");
            SharedPreferences.Editor r02 = getPreferences().edit();     // Catch: Exception -> L5
            r02.remove(r22);     // Catch: Exception -> L5
            r02.apply();     // Catch: Exception -> L5
            Expected<String, None> r23 = ExpectedFactory.createNone();     // Catch: Exception -> L5
            l.f(r23, "createNone()");     // Catch: Exception -> L5
            return r23;
        L5:
            e = move-exception;
            String r24 = e.getMessage();
            if (r24 != null) goto L9;
            r24 = "Unknown error";
        L9:
            Expected<String, None> r25 = ExpectedFactory.createError(r24);
            l.f(r25, "createError(exception.message ?: \"Unknown error\")");
            return r25;
        }

        public final Expected<String, String> get(String r42) {
            l.g(r42, "key");
            Expected<String, String> r12 = null;
            String r43 = getPreferences().getString(r42, null);     // Catch: Exception -> L9 ClassCastException -> L11
            if (r43 == null) goto L6;
            r12 = ExpectedFactory.createValue(r43);
        L6:
            if (r12 != null) goto L22;
            Expected<String, String> r13 = ExpectedFactory.createError("Key is not found");
            l.f(r13, "createError(\"Key is not found\")");
            return r13;
        L22:
            return r12;
        L11:
            e = move-exception;
            StringBuilder r44 = r.v("Unable to get a value for ", r42, ": ");
            r44.append(e.getMessage());
            String r45 = r44.toString();
            Log.error(r45, "settings");
            Expected<String, String> r46 = ExpectedFactory.createError(r45);
            l.f(r46, "createError(errorMessage)");
            return r46;
        L9:
            e = move-exception;
            String r47 = e.getMessage();
            if (r47 != null) goto L16;
            r47 = "Unknown error";
        L16:
            Expected<String, String> r48 = ExpectedFactory.createError(r47);
            l.f(r48, "createError(exception.message ?: \"Unknown error\")");
            return r48;
        }

        public final boolean has(String r22) {
            l.g(r22, "key");
            return getPreferences().contains(r22);
        L5:
            return false;
        }

        public final Expected<String, List<String>> set(String r42, String r52) {
            l.g(r42, "key");
            l.g(r52, "value");
            Expected<String, String> r02 = get(r42);
            if (r02.isError() == false) goto L9;
            if (l.c(r02.getError(), "Key is not found") == true) goto L9;
            String r43 = r02.getError();
            l.d(r43);
            Expected<String, List<String>> r44 = ExpectedFactory.createError(r43);
            l.f(r44, "createError(existingValue.error!!)");
            return r44;
        L9:
            if (r02.isValue() == false) goto L15;
            if (l.c(r02.getValue(), r52) == false) goto L15;
            Expected<String, List<String>> r45 = ExpectedFactory.createValue(v0.c.W(r52));
            l.f(r45, "createValue(listOf(value))");
            return r45;
        L15:
            if (r02.isValue() == false) goto L17;
            String r03 = r02.getValue();
        L26:
            SharedPreferences.Editor r12 = getPreferences().edit();     // Catch: Exception -> L20
            r12.putString(r42, r52);     // Catch: Exception -> L20
            r12.apply();     // Catch: Exception -> L20
            Expected<String, List<String>> r46 = ExpectedFactory.createValue(v0.c.W(r03));     // Catch: Exception -> L20
            l.f(r46, "createValue(listOf(oldValue))");     // Catch: Exception -> L20
            return r46;
        L20:
            e = move-exception;
            String r47 = e.getMessage();
            if (r47 != null) goto L24;
            r47 = "Unknown error";
        L24:
            Expected<String, List<String>> r48 = ExpectedFactory.createError(r47);
            l.f(r48, "createError(exception.message ?: \"Unknown error\")");
            return r48;
        L17:
            r03 = null;
            goto L26
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        preferences$delegate = I2.b.L(SettingsServiceHelper$Companion$preferences$2.INSTANCE);
    }

    public SettingsServiceHelper() {
    }

    public static final /* synthetic */ InterfaceC1505e access$getPreferences$delegate$cp() {
        return preferences$delegate;
    }

    public static final Expected<String, None> erase(String r12) {
        return Companion.erase(r12);
    }

    public static final Expected<String, String> get(String r12) {
        return Companion.get(r12);
    }

    public static final boolean has(String r12) {
        return Companion.has(r12);
    }

    public static final Expected<String, List<String>> set(String r12, String r22) {
        return Companion.set(r12, r22);
    }
}
