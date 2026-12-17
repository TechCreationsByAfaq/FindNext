package com.mapbox.common;

import com.mapbox.bindgen.Expected;

/* loaded from: classes.dex */
public interface ReadStream {
    boolean isExhausted();

    boolean isReadable();

    Expected<String, Long> read(Buffer r12);

    long readBytes();
}
