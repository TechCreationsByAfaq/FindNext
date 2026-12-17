package N3;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: h, reason: collision with root package name */
    public static final Date f4160h = null;

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f4161a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f4162b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f4163c;

    /* renamed from: d, reason: collision with root package name */
    public final JSONArray f4164d;

    /* renamed from: e, reason: collision with root package name */
    public final JSONObject f4165e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4166f;
    public final JSONArray g;

    static {
        f4160h = new Date(0);
    }

    public g(JSONObject r52, Date r6, JSONArray r7, JSONObject r8, long r9, JSONArray r11) {
        JSONObject r02 = new JSONObject();
        r02.put("configs_key", r52);
        r02.put("fetch_time_key", r6.getTime());
        r02.put("abt_experiments_key", r7);
        r02.put("personalization_metadata_key", r8);
        r02.put("template_version_number_key", r9);
        r02.put("rollout_metadata_key", r11);
        this.f4162b = r52;
        this.f4163c = r6;
        this.f4164d = r7;
        this.f4165e = r8;
        this.f4166f = r9;
        this.g = r11;
        this.f4161a = r02;
    }

    public static g a(JSONObject r9) {
        JSONObject r02 = r9.optJSONObject("personalization_metadata_key");
        if (r02 != null) goto L5;
        r02 = new JSONObject();
    L5:
        JSONObject r52 = r02;
        JSONArray r03 = r9.optJSONArray("rollout_metadata_key");
        if (r03 != null) goto L8;
        r03 = new JSONArray();
    L8:
        JSONObject r22 = r9.getJSONObject("configs_key");
        Date r32 = new Date(r9.getLong("fetch_time_key"));
        JSONArray r42 = r9.getJSONArray("abt_experiments_key");
        long r6 = r9.optLong("template_version_number_key");
        return new g(r22, r32, r42, r52, r6, r03);
    }

    public static f c() {
        f r02 = new f();
        r02.f4154a = new JSONObject();
        r02.f4155b = f4160h;
        r02.f4156c = new JSONArray();
        r02.f4157d = new JSONObject();
        r02.f4158e = 0;
        r02.f4159f = new JSONArray();
        return r02;
    }

    public final HashMap b() {
        HashMap r02 = new HashMap();
        int r22 = 0;
    L3:
        JSONArray r32 = this.g;
        if (r22 >= r32.length()) goto L16;
        JSONObject r33 = r32.getJSONObject(r22);
        String r42 = r33.getString("rolloutId");
        String r52 = r33.getString("variantId");
        JSONArray r34 = r33.getJSONArray("affectedParameterKeys");
        int r6 = 0;
    L7:
        if (r6 >= r34.length()) goto L15;
        String r7 = r34.getString(r6);
        if (r02.containsKey(r7) == true) goto L11;
        r02.put(r7, new HashMap());
    L11:
        Map r72 = (Map) r02.get(r7);
        if (r72 == null) goto L14;
        r72.put(r42, r52);
    L14:
        r6 = r6 + 1;
        goto L7
    L15:
        r22 = r22 + 1;
        goto L3
    L16:
        return r02;
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof g) == true) goto L10;
        return false;
    L10:
        return this.f4161a.toString().equals(((g) r22).f4161a.toString());
    }

    public final int hashCode() {
        return this.f4161a.hashCode();
    }

    public final String toString() {
        return this.f4161a.toString();
    }
}
