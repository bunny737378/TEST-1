package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class hjg {
    public static final hjg q;
    public static final hjg t;
    public static final hjg u;
    public static final /* synthetic */ hjg[] v;

    static {
        hjg hjgVar = new hjg("Circle", 0);
        q = hjgVar;
        hjg hjgVar2 = new hjg("Squircle", 1);
        t = hjgVar2;
        hjg hjgVar3 = new hjg("Concave", 2);
        hjg hjgVar4 = new hjg("Lip", 3);
        u = hjgVar4;
        v = new hjg[]{hjgVar, hjgVar2, hjgVar3, hjgVar4};
    }

    public static hjg valueOf(String str) {
        return (hjg) Enum.valueOf(hjg.class, str);
    }

    public static hjg[] values() {
        return (hjg[]) v.clone();
    }
}
