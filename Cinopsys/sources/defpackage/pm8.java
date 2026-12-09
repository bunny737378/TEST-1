package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pm8 {
    public final bm2 a;

    public pm8(bm2 bm2Var) {
        this.a = bm2Var;
    }

    public static Object a(pm8 pm8Var, String str, String str2, lm8 lm8Var) {
        bm2 bm2Var = pm8Var.a;
        return bm2Var.e(qo6.c, "oauth/token/", new sq3(str, str2, (byte) 2), new df7(bm2Var, (byte) 3), lm8Var);
    }
}
