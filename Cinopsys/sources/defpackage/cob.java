package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cob implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ wl3 t;

    public /* synthetic */ cob(wl3 wl3Var, byte b) {
        this.q = b;
        this.t = wl3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        wl3 wl3Var = this.t;
        switch (b) {
            case 0:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                if (wl3Var != null) {
                    wl3Var.j(new ang(pl3Var));
                }
                break;
            case 1:
                pl3 pl3Var2 = (pl3) obj;
                pl3Var2.getClass();
                if (wl3Var != null) {
                    wl3Var.j(new ang(pl3Var2));
                }
                break;
            case 2:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                if (wl3Var != null) {
                    wl3Var.j(new ymg(ujcVar));
                }
                break;
            case 3:
                pl3 pl3Var3 = (pl3) obj;
                pl3Var3.getClass();
                if (wl3Var != null) {
                    wl3Var.j(new ang(pl3Var3));
                }
                break;
            default:
                ujc ujcVar2 = (ujc) obj;
                ujcVar2.getClass();
                if (wl3Var != null) {
                    wl3Var.j(new ymg(ujcVar2));
                }
                break;
        }
        return woiVar;
    }
}
