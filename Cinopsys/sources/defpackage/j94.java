package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j94 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xw1 t;

    public /* synthetic */ j94(xw1 xw1Var, byte b) {
        this.q = b;
        this.t = xw1Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        xw1 xw1Var = this.t;
        switch (b) {
            case 0:
                ev1 ev1Var = (ev1) obj;
                ev1Var.getClass();
                String strName = xw1Var.a.name();
                String str = ev1Var.a;
                int i = ev1Var.i;
                int i2 = ev1Var.j;
                StringBuilder sbT = tb2.t("episode_", strName, "_", str, "_");
                sbT.append(i);
                sbT.append("_");
                sbT.append(i2);
                return sbT.toString();
            case 1:
                cw1 cw1Var = (cw1) obj;
                cw1Var.getClass();
                String strName2 = xw1Var.a.name();
                String str2 = cw1Var.a;
                String str3 = cw1Var.i;
                StringBuilder sbT2 = tb2.t("movie_", strName2, "_", str2, "_");
                sbT2.append(str3);
                return sbT2.toString();
            case 2:
                ev1 ev1Var2 = (ev1) obj;
                ev1Var2.getClass();
                String strName3 = xw1Var.a.name();
                String str4 = ev1Var2.a;
                int i3 = ev1Var2.i;
                int i4 = ev1Var2.j;
                StringBuilder sbT3 = tb2.t("episode_", strName3, "_", str4, "_");
                sbT3.append(i3);
                sbT3.append("_");
                sbT3.append(i4);
                return sbT3.toString();
            default:
                cw1 cw1Var2 = (cw1) obj;
                cw1Var2.getClass();
                String strName4 = xw1Var.a.name();
                String str5 = cw1Var2.a;
                String str6 = cw1Var2.i;
                StringBuilder sbT4 = tb2.t("movie_", strName4, "_", str5, "_");
                sbT4.append(str6);
                return sbT4.toString();
        }
    }
}
