package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class eub {
    public static final eub q;
    public static final eub t;
    public static final eub u;
    public static final eub v;
    public static final /* synthetic */ eub[] w;
    public static final /* synthetic */ ws4 x;

    static {
        eub eubVar = new eub("AUTO", 0);
        q = eubVar;
        eub eubVar2 = new eub("TITLE", 1);
        t = eubVar2;
        eub eubVar3 = new eub("COVER", 2);
        u = eubVar3;
        eub eubVar4 = new eub("NONE", 3);
        eub eubVar5 = new eub("CUSTOM", 4);
        v = eubVar5;
        eub[] eubVarArr = {eubVar, eubVar2, eubVar3, eubVar4, eubVar5};
        w = eubVarArr;
        x = new ws4(eubVarArr);
    }

    public static ws4 a() {
        return x;
    }

    public static eub valueOf(String str) {
        return (eub) Enum.valueOf(eub.class, str);
    }

    public static eub[] values() {
        return (eub[]) w.clone();
    }
}
