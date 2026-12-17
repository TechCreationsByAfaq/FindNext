package com.google.android.recaptcha.internal;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
final class zzqa extends ThreadLocal {
    public zzqa() {
    }

    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        SimpleDateFormat r02 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
        GregorianCalendar r12 = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        r12.setGregorianChange(new Date(Long.MIN_VALUE));
        r02.setCalendar(r12);
        return r02;
    }
}
