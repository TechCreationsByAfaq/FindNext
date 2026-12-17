package com.mapbox.common;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public interface PersistentStorageInterface {
    Expected<PersistentStorageError, PersistentStorageData> get(String r12);

    Expected<PersistentStorageError, List<PersistentStorageData>> getAll();

    Expected<PersistentStorageError, List<PersistentStorageData>> getMulti(List<String> r12);

    Expected<PersistentStorageError, Long> getStorageSize();

    Expected<PersistentStorageError, Date> put(String r12, DataRef r22);

    Expected<PersistentStorageError, Date> putMulti(List<PersistentStorageKeyValue> r12);

    Expected<PersistentStorageError, None> remove(String r12);

    Expected<PersistentStorageError, Long> removeAll();

    Expected<PersistentStorageError, Long> removeMulti(List<String> r12, boolean r22);

    Expected<PersistentStorageError, None> shrinkToFit();
}
