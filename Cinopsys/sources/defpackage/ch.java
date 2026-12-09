package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ch implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ch(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.jd4
    public final void a() throws Exception {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zg zgVar = ((ug) obj).a;
                if (zgVar == null) {
                    ds.r("Launcher has not been initialized");
                } else {
                    zgVar.k0();
                }
                break;
            case 1:
                ((jm7) obj).d = null;
                break;
            case 2:
                ym7 ym7Var = (ym7) obj;
                bc4 bc4Var = ym7Var.c;
                if (bc4Var != null) {
                    bc4Var.a = false;
                }
                ym7Var.c = null;
                break;
            case 3:
                um7 um7Var = (um7) obj;
                um7Var.f = true;
                um7Var.d = 0;
                um7Var.b.q.remove(um7Var);
                um7 um7Var2 = um7Var.e;
                if (um7Var2 != null) {
                    um7Var2.b();
                }
                um7Var.e = null;
                break;
            case 4:
                bvc.w((zzi) obj);
                break;
            case 5:
                ((r9d) obj).c();
                break;
            case 6:
                ((o5e) ((znk) obj)).j0(null);
                break;
            case 7:
                qgi qgiVar = (qgi) obj;
                qgiVar.j();
                qgiVar.a.z();
                break;
            default:
                rgi rgiVar = (rgi) obj;
                rgiVar.j();
                rgiVar.a.z();
                break;
        }
    }
}
