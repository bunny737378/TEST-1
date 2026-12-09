package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public enum r97 {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(yt1.class, yt1.t),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);

    public final Class q;

    r97(Class cls, Serializable serializable) {
        this.q = cls;
    }
}
