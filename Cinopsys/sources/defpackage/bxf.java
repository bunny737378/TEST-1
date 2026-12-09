package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bxf {
    public static final /* synthetic */ bxf[] A;
    public static final bxf q;
    public static final bxf t;
    public static final bxf u;
    public static final bxf v;
    public static final bxf w;
    public static final bxf x;
    public static final bxf y;
    public static final bxf z;

    static {
        bxf bxfVar = new bxf("GENRES", 0);
        q = bxfVar;
        bxf bxfVar2 = new bxf("YEARS", 1);
        t = bxfVar2;
        bxf bxfVar3 = new bxf("TRAKT_RATING", 2);
        u = bxfVar3;
        bxf bxfVar4 = new bxf("IMDB_RATING", 3);
        v = bxfVar4;
        bxf bxfVar5 = new bxf("CERTIFICATIONS", 4);
        w = bxfVar5;
        bxf bxfVar6 = new bxf("STATUSES", 5);
        x = bxfVar6;
        bxf bxfVar7 = new bxf("LANGUAGES", 6);
        y = bxfVar7;
        bxf bxfVar8 = new bxf("COUNTRIES", 7);
        z = bxfVar8;
        A = new bxf[]{bxfVar, bxfVar2, bxfVar3, bxfVar4, bxfVar5, bxfVar6, bxfVar7, bxfVar8};
    }

    public static bxf valueOf(String str) {
        return (bxf) Enum.valueOf(bxf.class, str);
    }

    public static bxf[] values() {
        return (bxf[]) A.clone();
    }
}
