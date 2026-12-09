package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class pji {
    public static final pji q;
    public static final pji t;
    public static final pji u;
    public static final pji v;
    public static final /* synthetic */ pji[] w;

    static {
        pji pjiVar = new pji("SUCCESSFUL", 0);
        q = pjiVar;
        pji pjiVar2 = new pji("REREGISTER", 1);
        t = pjiVar2;
        pji pjiVar3 = new pji("CANCELLED", 2);
        u = pjiVar3;
        pji pjiVar4 = new pji("ALREADY_SELECTED", 3);
        v = pjiVar4;
        w = new pji[]{pjiVar, pjiVar2, pjiVar3, pjiVar4};
    }

    public static pji valueOf(String str) {
        return (pji) Enum.valueOf(pji.class, str);
    }

    public static pji[] values() {
        return (pji[]) w.clone();
    }
}
