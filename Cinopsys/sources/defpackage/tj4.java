package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class tj4 {
    public static final tj4 q;
    public static final tj4 t;
    public static final tj4 u;
    public static final tj4 v;
    public static final tj4 w;
    public static final tj4 x;
    public static final /* synthetic */ tj4[] y;

    static {
        tj4 tj4Var = new tj4("Downloaded", 0);
        q = tj4Var;
        tj4 tj4Var2 = new tj4("DownloadFailed", 1);
        t = tj4Var2;
        tj4 tj4Var3 = new tj4("Restored", 2);
        u = tj4Var3;
        tj4 tj4Var4 = new tj4("RestoreFailed", 3);
        v = tj4Var4;
        tj4 tj4Var5 = new tj4("DeleteFailed", 4);
        w = tj4Var5;
        tj4 tj4Var6 = new tj4("Busy", 5);
        x = tj4Var6;
        y = new tj4[]{tj4Var, tj4Var2, tj4Var3, tj4Var4, tj4Var5, tj4Var6};
    }

    public static tj4 valueOf(String str) {
        return (tj4) Enum.valueOf(tj4.class, str);
    }

    public static tj4[] values() {
        return (tj4[]) y.clone();
    }
}
