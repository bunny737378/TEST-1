package defpackage;

import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dm7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ j56 t;
    public final /* synthetic */ fm7 u;

    public /* synthetic */ dm7(j56 j56Var, fm7 fm7Var, byte b) {
        this.q = b;
        this.t = j56Var;
        this.u = fm7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws JSONException, InterruptedException {
        byte b = this.q;
        woi woiVar = woi.a;
        fm7 fm7Var = this.u;
        j56 j56Var = this.t;
        yz yzVar = (yz) obj;
        switch (b) {
            case 0:
                j56Var.g(((Number) yzVar.d()).floatValue());
                fm7Var.c.b();
                break;
            default:
                j56Var.g(((Number) yzVar.d()).floatValue());
                fm7Var.c.b();
                break;
        }
        return woiVar;
    }
}
