package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class yrj {
    public static final yrj q;
    public static final yrj t;
    public static final yrj u;
    public static final /* synthetic */ yrj[] v;

    static {
        yrj yrjVar = new yrj("Refreshed", 0);
        q = yrjVar;
        yrj yrjVar2 = new yrj("Skipped", 1);
        t = yrjVar2;
        yrj yrjVar3 = new yrj("Failed", 2);
        u = yrjVar3;
        v = new yrj[]{yrjVar, yrjVar2, yrjVar3};
    }

    public static yrj valueOf(String str) {
        return (yrj) Enum.valueOf(yrj.class, str);
    }

    public static yrj[] values() {
        return (yrj[]) v.clone();
    }
}
