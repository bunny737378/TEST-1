package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class tub {
    public static final /* synthetic */ ws4 A;
    public static final tub q;
    public static final tub t;
    public static final tub u;
    public static final tub v;
    public static final tub w;
    public static final tub x;
    public static final tub y;
    public static final /* synthetic */ tub[] z;

    static {
        tub tubVar = new tub("TILES", 0);
        q = tubVar;
        tub tubVar2 = new tub("BIG_NUMBER", 1);
        t = tubVar2;
        tub tubVar3 = new tub("YEAR_IN_DAYS", 2);
        u = tubVar3;
        tub tubVar4 = new tub("MONTH", 3);
        v = tubVar4;
        tub tubVar5 = new tub("LATELY", 4);
        w = tubVar5;
        tub tubVar6 = new tub("RECEIPT", 5);
        x = tubVar6;
        tub tubVar7 = new tub("WEEK", 6);
        y = tubVar7;
        tub[] tubVarArr = {tubVar, tubVar2, tubVar3, tubVar4, tubVar5, tubVar6, tubVar7};
        z = tubVarArr;
        A = new ws4(tubVarArr);
    }

    public static tub valueOf(String str) {
        return (tub) Enum.valueOf(tub.class, str);
    }

    public static tub[] values() {
        return (tub[]) z.clone();
    }
}
