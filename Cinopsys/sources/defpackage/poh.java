package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class poh {
    public static final poh q;
    public static final poh t;
    public static final poh u;
    public static final /* synthetic */ poh[] v;

    static {
        poh pohVar = new poh("On", 0);
        q = pohVar;
        poh pohVar2 = new poh("Off", 1);
        t = pohVar2;
        poh pohVar3 = new poh("Indeterminate", 2);
        u = pohVar3;
        v = new poh[]{pohVar, pohVar2, pohVar3};
    }

    public static poh valueOf(String str) {
        return (poh) Enum.valueOf(poh.class, str);
    }

    public static poh[] values() {
        return (poh[]) v.clone();
    }
}
