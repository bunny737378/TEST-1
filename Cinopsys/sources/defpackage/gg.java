package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class gg {
    public static final gg q;
    public static final gg t;
    public static final gg u;
    public static final /* synthetic */ gg[] v;

    static {
        gg ggVar = new gg("MOVIE", 0);
        q = ggVar;
        gg ggVar2 = new gg("SHOW", 1);
        t = ggVar2;
        gg ggVar3 = new gg("EPISODE", 2);
        u = ggVar3;
        v = new gg[]{ggVar, ggVar2, ggVar3};
    }

    public static gg valueOf(String str) {
        return (gg) Enum.valueOf(gg.class, str);
    }

    public static gg[] values() {
        return (gg[]) v.clone();
    }
}
