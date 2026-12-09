package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nvg implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ nvg(int i, String str, byte b) {
        this.q = b;
        this.t = i;
        this.u = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        mvg mvgVar;
        byte b = this.q;
        int i = this.t;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                String str = (String) obj2;
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.e(2, i);
                    int iP = nal.p(jjdVarF0, "work_spec_id");
                    int iP2 = nal.p(jjdVarF0, "generation");
                    int iP3 = nal.p(jjdVarF0, "system_id");
                    if (jjdVarF0.Z()) {
                        mvgVar = new mvg((int) jjdVarF0.getLong(iP2), (int) jjdVarF0.getLong(iP3), jjdVarF0.L(iP));
                        break;
                    } else {
                        mvgVar = null;
                    }
                    return mvgVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                kad kadVar = (kad) obj;
                kadVar.e(cg5.h(kadVar, i, "page", false, 30), "limit", false);
                kadVar.e("images", "extended", false);
                kadVar.c("Cache-Control", (String) obj2);
                return woiVar;
            case 2:
                String str2 = (String) obj2;
                bjd bjdVar2 = (bjd) obj;
                bjdVar2.getClass();
                jjd jjdVarF1 = bjdVar2.f0("UPDATE workspec SET stop_reason=? WHERE id=?");
                try {
                    jjdVarF1.e(1, i);
                    jjdVarF1.A(2, str2);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            default:
                c96 c96Var = (c96) obj2;
                et5 et5Var = (et5) obj;
                et5Var.getClass();
                i53.A(c96Var.h1(), null, null, new b96(c96Var, this.t, et5Var, null, (byte) 0), 3);
                return woiVar;
        }
    }

    public /* synthetic */ nvg(Object obj, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
    }
}
