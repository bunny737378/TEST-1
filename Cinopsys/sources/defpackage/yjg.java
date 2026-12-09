package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class yjg {
    public static final yjg q;
    public static final yjg t;
    public static final yjg u;
    public static final /* synthetic */ yjg[] v;

    static {
        yjg yjgVar = new yjg("StartToEnd", 0);
        q = yjgVar;
        yjg yjgVar2 = new yjg("EndToStart", 1);
        t = yjgVar2;
        yjg yjgVar3 = new yjg("Settled", 2);
        u = yjgVar3;
        v = new yjg[]{yjgVar, yjgVar2, yjgVar3};
    }

    public static yjg valueOf(String str) {
        return (yjg) Enum.valueOf(yjg.class, str);
    }

    public static yjg[] values() {
        return (yjg[]) v.clone();
    }
}
