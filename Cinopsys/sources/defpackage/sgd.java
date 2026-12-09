package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class sgd {
    public static final sgd q;
    public static final sgd t;
    public static final /* synthetic */ sgd[] u;

    /* JADX INFO: Fake field, exist only in values array */
    sgd EF0;

    static {
        sgd sgdVar = new sgd("AUTOMATIC", 0);
        sgd sgdVar2 = new sgd("TRUNCATE", 1);
        q = sgdVar2;
        sgd sgdVar3 = new sgd("WRITE_AHEAD_LOGGING", 2);
        t = sgdVar3;
        u = new sgd[]{sgdVar, sgdVar2, sgdVar3};
    }

    public static sgd valueOf(String str) {
        return (sgd) Enum.valueOf(sgd.class, str);
    }

    public static sgd[] values() {
        return (sgd[]) u.clone();
    }
}
