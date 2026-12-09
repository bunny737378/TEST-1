package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class lv1 {
    public static final xe8 q;
    public static final List t;
    public static final lv1 u;
    public static final lv1 v;
    public static final lv1 w;
    public static final /* synthetic */ lv1[] x;
    public static final /* synthetic */ ws4 y;

    static {
        lv1 lv1Var = new lv1("RELEASED", 0);
        u = lv1Var;
        lv1 lv1Var2 = new lv1("UPCOMING", 1);
        v = lv1Var2;
        lv1 lv1Var3 = new lv1("PREMIERES", 2);
        w = lv1Var3;
        lv1[] lv1VarArr = {lv1Var, lv1Var2, lv1Var3};
        x = lv1VarArr;
        y = new ws4(lv1VarArr);
        q = new xe8((byte) 29);
        t = bn1.O(lv1Var2, lv1Var);
    }

    public static lv1 valueOf(String str) {
        return (lv1) Enum.valueOf(lv1.class, str);
    }

    public static lv1[] values() {
        return (lv1[]) x.clone();
    }
}
