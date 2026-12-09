package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class dlc {
    public static final dlc q;
    public static final dlc t;
    public static final dlc u;
    public static final dlc v;
    public static final dlc w;
    public static final dlc x;
    public static final dlc y;
    public static final /* synthetic */ dlc[] z;

    static {
        dlc dlcVar = new dlc("WATCHLIST", 0);
        q = dlcVar;
        dlc dlcVar2 = new dlc("RATING", 1);
        t = dlcVar2;
        dlc dlcVar3 = new dlc("COLLECTION", 2);
        u = dlcVar3;
        dlc dlcVar4 = new dlc("HIDDEN", 3);
        v = dlcVar4;
        dlc dlcVar5 = new dlc("FAVOURITE", 4);
        w = dlcVar5;
        dlc dlcVar6 = new dlc("HISTORY", 5);
        x = dlcVar6;
        dlc dlcVar7 = new dlc("HISTORY_PLAY", 6);
        y = dlcVar7;
        z = new dlc[]{dlcVar, dlcVar2, dlcVar3, dlcVar4, dlcVar5, dlcVar6, dlcVar7};
    }

    public static dlc valueOf(String str) {
        return (dlc) Enum.valueOf(dlc.class, str);
    }

    public static dlc[] values() {
        return (dlc[]) z.clone();
    }
}
