package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ai7 {
    public static final ai7 q;
    public static final ai7 t;
    public static final ai7 u;
    public static final /* synthetic */ ai7[] v;

    static {
        ai7 ai7Var = new ai7("InMeasureBlock", 0);
        q = ai7Var;
        ai7 ai7Var2 = new ai7("InLayoutBlock", 1);
        t = ai7Var2;
        ai7 ai7Var3 = new ai7("NotUsed", 2);
        u = ai7Var3;
        v = new ai7[]{ai7Var, ai7Var2, ai7Var3};
    }

    public static ai7 valueOf(String str) {
        return (ai7) Enum.valueOf(ai7.class, str);
    }

    public static ai7[] values() {
        return (ai7[]) v.clone();
    }
}
