package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vtc {
    public static final vtc q;
    public static final vtc t;
    public static final vtc u;
    public static final /* synthetic */ vtc[] v;
    public static final /* synthetic */ ws4 w;

    static {
        vtc vtcVar = new vtc("PRIMARY", 0);
        q = vtcVar;
        vtc vtcVar2 = new vtc("ALTERNATE", 1);
        t = vtcVar2;
        vtc vtcVar3 = new vtc("USER", 2);
        u = vtcVar3;
        vtc[] vtcVarArr = {vtcVar, vtcVar2, vtcVar3};
        v = vtcVarArr;
        w = new ws4(vtcVarArr);
    }

    public static vtc valueOf(String str) {
        return (vtc) Enum.valueOf(vtc.class, str);
    }

    public static vtc[] values() {
        return (vtc[]) v.clone();
    }
}
