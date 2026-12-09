package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c1e {
    public static final c1e A;
    public static final c1e B;
    public static final c1e C;
    public static final b1e Companion;
    public static final c1e D;
    public static final /* synthetic */ c1e[] E;
    public static final zj7 q;
    public static final c1e t;
    public static final c1e u;
    public static final c1e v;
    public static final c1e w;
    public static final c1e x;
    public static final c1e y;
    public static final c1e z;

    static {
        c1e c1eVar = new c1e("WATCHED_SHOWS", 0);
        t = c1eVar;
        c1e c1eVar2 = new c1e("WATCHED_MOVIES", 1);
        u = c1eVar2;
        c1e c1eVar3 = new c1e("WATCHLIST_MOVIES", 2);
        v = c1eVar3;
        c1e c1eVar4 = new c1e("WATCHLIST_SHOWS", 3);
        w = c1eVar4;
        c1e c1eVar5 = new c1e("COLLECTION", 4);
        x = c1eVar5;
        c1e c1eVar6 = new c1e("CUSTOM_LISTS", 5);
        y = c1eVar6;
        c1e c1eVar7 = new c1e("HISTORY", 6);
        z = c1eVar7;
        c1e c1eVar8 = new c1e("WATCHED", 7);
        A = c1eVar8;
        c1e c1eVar9 = new c1e("WATCHLIST", 8);
        B = c1eVar9;
        c1e c1eVar10 = new c1e("WATCHED_ANIME", 9);
        C = c1eVar10;
        c1e c1eVar11 = new c1e("WATCHLIST_ANIME", 10);
        D = c1eVar11;
        E = new c1e[]{c1eVar, c1eVar2, c1eVar3, c1eVar4, c1eVar5, c1eVar6, c1eVar7, c1eVar8, c1eVar9, c1eVar10, c1eVar11};
        Companion = new b1e();
        q = e77.H(ip7.t, new noc((byte) 28));
    }

    public static c1e valueOf(String str) {
        return (c1e) Enum.valueOf(c1e.class, str);
    }

    public static c1e[] values() {
        return (c1e[]) E.clone();
    }
}
