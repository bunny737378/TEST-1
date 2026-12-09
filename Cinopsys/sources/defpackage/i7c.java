package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i7c implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;

    public /* synthetic */ i7c(mx6 mx6Var, byte b) {
        this.q = b;
        this.t = mx6Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strName;
        String strName2;
        String strC;
        byte b = this.q;
        mx6 mx6Var = this.t;
        int iIntValue = ((Integer) obj).intValue();
        switch (b) {
            case 0:
                a1a a1aVar = (a1a) ql2.N0(iIntValue, mx6Var);
                return (a1aVar == null || (strName = a1aVar.name()) == null) ? bjb.C(iIntValue, "movie_subtab_") : strName;
            case 1:
                i1f i1fVar = (i1f) ql2.N0(iIntValue, mx6Var);
                return (i1fVar == null || (strName2 = i1fVar.name()) == null) ? bjb.C(iIntValue, "show_subtab_") : strName2;
            case 2:
                i1f i1fVar2 = (i1f) ql2.N0(iIntValue, mx6Var);
                if (i1fVar2 == null || (strC = i1fVar2.name()) == null) {
                    strC = bjb.C(iIntValue, "subtab_");
                }
                return "anime_".concat(strC);
            default:
                return mx6Var.get(iIntValue);
        }
    }
}
