package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum e2l {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(rzk.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);

    public final Class q;

    static {
        tzk tzkVar = rzk.t;
    }

    e2l(Class cls) {
        this.q = cls;
    }
}
