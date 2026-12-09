package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class rgd {
    public static final rgd q;
    public static final rgd t;
    public static final /* synthetic */ rgd[] u;

    /* JADX INFO: Fake field, exist only in values array */
    rgd EF0;

    static {
        rgd rgdVar = new rgd("AUTOMATIC", 0);
        rgd rgdVar2 = new rgd("TRUNCATE", 1);
        q = rgdVar2;
        rgd rgdVar3 = new rgd("WRITE_AHEAD_LOGGING", 2);
        t = rgdVar3;
        u = new rgd[]{rgdVar, rgdVar2, rgdVar3};
    }

    public static rgd valueOf(String str) {
        return (rgd) Enum.valueOf(rgd.class, str);
    }

    public static rgd[] values() {
        return (rgd[]) u.clone();
    }
}
