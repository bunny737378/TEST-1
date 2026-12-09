package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bjh {
    public static final bjh q;
    public static final bjh t;
    public static final bjh u;
    public static final /* synthetic */ bjh[] v;

    static {
        bjh bjhVar = new bjh("DIRECT", 0);
        q = bjhVar;
        bjh bjhVar2 = new bjh("TVDB", 1);
        t = bjhVar2;
        bjh bjhVar3 = new bjh("IMDB", 2);
        u = bjhVar3;
        v = new bjh[]{bjhVar, bjhVar2, bjhVar3};
    }

    public static bjh valueOf(String str) {
        return (bjh) Enum.valueOf(bjh.class, str);
    }

    public static bjh[] values() {
        return (bjh[]) v.clone();
    }
}
