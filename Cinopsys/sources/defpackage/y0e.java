package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class y0e {
    public static final y0e A;
    public static final y0e B;
    public static final /* synthetic */ y0e[] C;
    public static final y0e q;
    public static final y0e t;
    public static final y0e u;
    public static final y0e v;
    public static final y0e w;
    public static final y0e x;
    public static final y0e y;
    public static final y0e z;

    static {
        y0e y0eVar = new y0e("MOVIE_WATCHED", 0);
        q = y0eVar;
        y0e y0eVar2 = new y0e("MOVIE_WATCHLIST", 1);
        t = y0eVar2;
        y0e y0eVar3 = new y0e("MOVIE_DROPPED", 2);
        u = y0eVar3;
        y0e y0eVar4 = new y0e("SHOW_WATCHING_IN_PROGRESS", 3);
        v = y0eVar4;
        y0e y0eVar5 = new y0e("SHOW_WATCHING_ON_HOLD", 4);
        w = y0eVar5;
        y0e y0eVar6 = new y0e("SHOW_WATCHLIST_UPCOMING", 5);
        x = y0eVar6;
        y0e y0eVar7 = new y0e("SHOW_WATCHLIST_ALL", 6);
        y = y0eVar7;
        y0e y0eVar8 = new y0e("SHOW_WATCHED_ALL", 7);
        z = y0eVar8;
        y0e y0eVar9 = new y0e("SHOW_DROPPED_SHOWS", 8);
        A = y0eVar9;
        y0e y0eVar10 = new y0e("SHOW_DROPPED_SEASONS", 9);
        B = y0eVar10;
        C = new y0e[]{y0eVar, y0eVar2, y0eVar3, y0eVar4, y0eVar5, y0eVar6, y0eVar7, y0eVar8, y0eVar9, y0eVar10};
    }

    public static y0e valueOf(String str) {
        return (y0e) Enum.valueOf(y0e.class, str);
    }

    public static y0e[] values() {
        return (y0e[]) C.clone();
    }
}
