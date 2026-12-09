package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dob implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ty2 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Set w;
    public final /* synthetic */ wl3 x;

    public /* synthetic */ dob(ty2 ty2Var, String str, boolean z, Set set, wl3 wl3Var, byte b) {
        this.q = b;
        this.t = ty2Var;
        this.u = str;
        this.v = z;
        this.w = set;
        this.x = wl3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = 4;
        wl3 wl3Var = this.x;
        ty2 ty2Var = this.t;
        switch (b) {
            case 0:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                ((aca) ty2Var.z).g(this.u, this.v, this.w, new ly9((Object) wl3Var, (Object) ujcVar, (byte) 12), new xva(wl3Var, ujcVar, b2), new cob(wl3Var, (byte) 1));
                break;
            default:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                ((aca) ty2Var.z).g(this.u, this.v, this.w, new ly9((Object) wl3Var, (Object) pl3Var, (byte) 13), new cob(wl3Var, b2), new cob(wl3Var, (byte) 0));
                break;
        }
        return woiVar;
    }
}
