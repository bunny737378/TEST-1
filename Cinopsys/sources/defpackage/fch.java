package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class fch {
    public static final fch A;
    public static final fch B;
    public static final /* synthetic */ fch[] C;
    public static final fch q;
    public static final fch t;
    public static final fch u;
    public static final fch v;
    public static final fch w;
    public static final fch x;
    public static final fch y;
    public static final fch z;

    static {
        fch fchVar = new fch("SHOW_ROWS", 0);
        q = fchVar;
        fch fchVar2 = new fch("WATCHLIST_ROWS", 1);
        t = fchVar2;
        fch fchVar3 = new fch("ANY_CONTENT", 2);
        u = fchVar3;
        fch fchVar4 = new fch("HISTORY", 3);
        v = fchVar4;
        fch fchVar5 = new fch("LOADED", 4);
        w = fchVar5;
        fch fchVar6 = new fch("SEASON_ROWS", 5);
        x = fchVar6;
        fch fchVar7 = new fch("CAST_VISIBLE", 6);
        y = fchVar7;
        fch fchVar8 = new fch("EPISODE_ROWS", 7);
        z = fchVar8;
        fch fchVar9 = new fch("COMMENTS_VISIBLE", 8);
        A = fchVar9;
        fch fchVar10 = new fch("OWN_LIST_TITLES", 9);
        B = fchVar10;
        C = new fch[]{fchVar, fchVar2, fchVar3, fchVar4, fchVar5, fchVar6, fchVar7, fchVar8, fchVar9, fchVar10};
    }

    public static fch valueOf(String str) {
        return (fch) Enum.valueOf(fch.class, str);
    }

    public static fch[] values() {
        return (fch[]) C.clone();
    }
}
