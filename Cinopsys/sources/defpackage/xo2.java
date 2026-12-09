package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xo2 {
    public static final z1d a = new z1d("\\[/?spoiler]", a2d.t);

    public static final k3b a(so2 so2Var, int i) {
        int iU0;
        String str = so2Var.a;
        int iA1 = i >= 9 ? xcg.a1(str, "[spoiler]", i - 9, 4) : -1;
        int iA2 = i >= 10 ? xcg.a1(str, "[/spoiler]", i - 10, 4) : -1;
        if (iA1 < 0 || iA1 < iA2 || (iU0 = xcg.U0(str, "[/spoiler]", i, false, 4)) < 0) {
            return null;
        }
        int iU1 = xcg.U0(str, "[spoiler]", i, false, 4);
        if (iU1 < 0 || iU1 >= iU0) {
            return new k3b(Integer.valueOf(iA1), Integer.valueOf(iU0));
        }
        return null;
    }

    public static final so2 b(so2 so2Var, String str, String str2, String str3) {
        String str4 = so2Var.a;
        int i = so2Var.b;
        String strQ = bjb.q(str4.substring(0, i), str, str3, str2, str4.substring(so2Var.c));
        return new so2(str.length() + i, str3.length() + str.length() + i, strQ);
    }
}
