package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fdk implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gdk t;
    public final /* synthetic */ bjd u;

    public /* synthetic */ fdk(gdk gdkVar, bjd bjdVar, byte b) {
        this.q = b;
        this.t = gdkVar;
        this.u = bjdVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Exception {
        byte b = this.q;
        woi woiVar = woi.a;
        bjd bjdVar = this.u;
        gdk gdkVar = this.t;
        ve0 ve0Var = (ve0) obj;
        switch (b) {
            case 0:
                ve0Var.getClass();
                gdkVar.a(bjdVar, ve0Var);
                break;
            default:
                ve0Var.getClass();
                gdkVar.b(bjdVar, ve0Var);
                break;
        }
        return woiVar;
    }
}
