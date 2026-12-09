package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dz2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ak t;

    public /* synthetic */ dz2(ak akVar, byte b) {
        this.q = b;
        this.t = akVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ak akVar = this.t;
        switch (b) {
            case 0:
                akVar.b.j(new gk(((Boolean) obj).booleanValue()));
                break;
            case 1:
                akVar.b.j(new pk(((Integer) obj).intValue()));
                break;
            case 2:
                akVar.b.j(new kk(((Boolean) obj).booleanValue()));
                break;
            case 3:
                akVar.b.j(new hk(((Boolean) obj).booleanValue()));
                break;
            case 4:
                akVar.b.j(new lk(((Boolean) obj).booleanValue()));
                break;
            case 5:
                akVar.b.j(new fk(((Boolean) obj).booleanValue()));
                break;
            case 6:
                akVar.b.j(new ik(((Boolean) obj).booleanValue()));
                break;
            case 7:
                akVar.b.j(new nk(((Boolean) obj).booleanValue()));
                break;
            case 8:
                akVar.b.j(new jk(((Boolean) obj).booleanValue()));
                break;
            case 9:
                akVar.b.j(new mk(((Boolean) obj).booleanValue()));
                break;
            default:
                akVar.b.j(new ok(((Boolean) obj).booleanValue()));
                break;
        }
        return woiVar;
    }
}
