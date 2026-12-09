package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class yh7 {
    public static final yh7 q;
    public static final yh7 t;
    public static final yh7 u;
    public static final yh7 v;
    public static final yh7 w;
    public static final /* synthetic */ yh7[] x;

    static {
        yh7 yh7Var = new yh7("Measuring", 0);
        q = yh7Var;
        yh7 yh7Var2 = new yh7("LookaheadMeasuring", 1);
        t = yh7Var2;
        yh7 yh7Var3 = new yh7("LayingOut", 2);
        u = yh7Var3;
        yh7 yh7Var4 = new yh7("LookaheadLayingOut", 3);
        v = yh7Var4;
        yh7 yh7Var5 = new yh7("Idle", 4);
        w = yh7Var5;
        x = new yh7[]{yh7Var, yh7Var2, yh7Var3, yh7Var4, yh7Var5};
    }

    public static yh7 valueOf(String str) {
        return (yh7) Enum.valueOf(yh7.class, str);
    }

    public static yh7[] values() {
        return (yh7[]) x.clone();
    }
}
