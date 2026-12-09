package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class rxa {
    public static final rxa q;
    public static final rxa t;
    public static final rxa u;
    public static final /* synthetic */ rxa[] v;
    public static final /* synthetic */ ws4 w;

    static {
        rxa rxaVar = new rxa("WATCHED", 0);
        q = rxaVar;
        rxa rxaVar2 = new rxa("COLLECTION", 1);
        t = rxaVar2;
        rxa rxaVar3 = new rxa("FAVOURITES", 2);
        u = rxaVar3;
        rxa[] rxaVarArr = {rxaVar, rxaVar2, rxaVar3};
        v = rxaVarArr;
        w = new ws4(rxaVarArr);
    }

    public static ws4 a() {
        return w;
    }

    public static rxa valueOf(String str) {
        return (rxa) Enum.valueOf(rxa.class, str);
    }

    public static rxa[] values() {
        return (rxa[]) v.clone();
    }
}
