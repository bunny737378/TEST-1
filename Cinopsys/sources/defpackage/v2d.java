package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v2d implements ls7 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ v2d(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                e03 e03Var = (e03) obj;
                e03Var.getClass();
                e03Var.t = cs7Var.a();
                e03Var.a();
                break;
            default:
                bnd bndVar = (bnd) obj;
                if (cs7Var == cs7.ON_START) {
                    bndVar.h = true;
                } else if (cs7Var == cs7.ON_STOP) {
                    bndVar.h = false;
                }
                break;
        }
    }
}
