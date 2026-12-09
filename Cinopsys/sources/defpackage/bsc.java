package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bsc {
    public static final bsc q;
    public static final bsc t;
    public static final bsc u;
    public static final bsc v;
    public static final /* synthetic */ bsc[] w;
    public static final /* synthetic */ ws4 x;

    static {
        bsc bscVar = new bsc("MOVIE", 0);
        q = bscVar;
        bsc bscVar2 = new bsc("SHOW", 1);
        t = bscVar2;
        bsc bscVar3 = new bsc("SEASON", 2);
        u = bscVar3;
        bsc bscVar4 = new bsc("EPISODE", 3);
        v = bscVar4;
        bsc[] bscVarArr = {bscVar, bscVar2, bscVar3, bscVar4};
        w = bscVarArr;
        x = new ws4(bscVarArr);
    }

    public static ws4 a() {
        return x;
    }

    public static bsc valueOf(String str) {
        return (bsc) Enum.valueOf(bsc.class, str);
    }

    public static bsc[] values() {
        return (bsc[]) w.clone();
    }
}
