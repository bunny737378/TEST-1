package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tm5 implements et5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ String t;
    public final /* synthetic */ an5 u;
    public final /* synthetic */ e4a v;

    public tm5(an5 an5Var, String str, e4a e4aVar) {
        this.u = an5Var;
        this.t = str;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        an5 an5Var = this.u;
        String str = this.t;
        e4a e4aVar = this.v;
        switch (b) {
            case 0:
                String str2 = an5Var.b;
                if (str2 != null) {
                    str = str2;
                }
                e4aVar.setValue(new pgb(str, an5Var.c, null, Integer.valueOf(an5Var.a)));
                break;
            default:
                e4aVar.setValue(new pgb(str, an5Var.c, null, Integer.valueOf(an5Var.a)));
                break;
        }
        return woiVar;
    }

    public tm5(String str, an5 an5Var, e4a e4aVar) {
        this.t = str;
        this.u = an5Var;
        this.v = e4aVar;
    }
}
