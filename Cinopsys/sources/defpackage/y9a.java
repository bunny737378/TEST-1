package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y9a implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ oqc t;
    public final /* synthetic */ ryh u;

    public /* synthetic */ y9a(ryh ryhVar, oqc oqcVar) {
        this.q = (byte) 0;
        this.u = ryhVar;
        this.t = oqcVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ryh ryhVar = this.u;
        oqc oqcVar = this.t;
        switch (b) {
            case 0:
                nn6 nn6Var = (nn6) obj;
                nn6Var.getClass();
                nn6Var.a(v4i.b, new y9a(oqcVar, ryhVar, (byte) 1));
                nn6Var.a(v4i.d, new qz4((byte) 29));
                break;
            case 1:
                y7i y7iVar = (y7i) obj;
                y7iVar.getClass();
                y7iVar.a = oqcVar;
                y7iVar.b = ryhVar;
                break;
            default:
                y7i y7iVar2 = (y7i) obj;
                y7iVar2.getClass();
                y7iVar2.a = oqcVar;
                y7iVar2.b = ryhVar;
                break;
        }
        return woiVar;
    }

    public /* synthetic */ y9a(oqc oqcVar, ryh ryhVar, byte b) {
        this.q = b;
        this.t = oqcVar;
        this.u = ryhVar;
    }
}
