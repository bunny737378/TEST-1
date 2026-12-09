package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class mkb {
    public static final mkb q;
    public static final mkb t;
    public static final /* synthetic */ mkb[] u;

    static {
        mkb mkbVar = new mkb("ANDROID", 0);
        q = mkbVar;
        mkb mkbVar2 = new mkb("JVM", 1);
        mkb mkbVar3 = new mkb("NATIVE", 2);
        mkb mkbVar4 = new mkb("WEB", 3);
        t = mkbVar4;
        u = new mkb[]{mkbVar, mkbVar2, mkbVar3, mkbVar4};
    }

    public static mkb valueOf(String str) {
        return (mkb) Enum.valueOf(mkb.class, str);
    }

    public static mkb[] values() {
        return (mkb[]) u.clone();
    }
}
