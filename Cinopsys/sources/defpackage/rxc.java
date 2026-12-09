package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class rxc {
    public static final rxc q;
    public static final rxc t;
    public static final rxc u;
    public static final /* synthetic */ rxc[] v;
    public static final /* synthetic */ ws4 w;

    static {
        rxc rxcVar = new rxc("BOTH", 0);
        q = rxcVar;
        rxc rxcVar2 = new rxc("GRID", 1);
        t = rxcVar2;
        rxc rxcVar3 = new rxc("GRAPH", 2);
        u = rxcVar3;
        rxc[] rxcVarArr = {rxcVar, rxcVar2, rxcVar3};
        v = rxcVarArr;
        w = new ws4(rxcVarArr);
    }

    public static rxc valueOf(String str) {
        return (rxc) Enum.valueOf(rxc.class, str);
    }

    public static rxc[] values() {
        return (rxc[]) v.clone();
    }
}
