package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m08 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ d28 t;

    public /* synthetic */ m08(d28 d28Var, byte b) {
        this.q = b;
        this.t = d28Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        d28 d28Var = this.t;
        switch (b) {
            case 0:
                c18 c18Var = (c18) obj;
                c18Var.getClass();
                d28Var.q(new ny7(c18Var));
                break;
            case 1:
                v9g v9gVar = (v9g) obj;
                v9gVar.getClass();
                d28Var.q(new ez7(v9gVar));
                break;
            case 2:
                za8 za8Var = (za8) obj;
                za8Var.getClass();
                d28Var.q(new zx7(za8Var.b));
                break;
            case 3:
                d28Var.q(new ty7(((Integer) obj).intValue()));
                break;
            case 4:
                d28Var.q(new sy7(((Integer) obj).intValue()));
                break;
            case 5:
                d28Var.q(new fy7(((Integer) obj).intValue()));
                break;
            case 6:
                d28Var.q(new yy7(((Integer) obj).intValue()));
                break;
            case 7:
                d28Var.q(new ry7(((Integer) obj).intValue()));
                break;
            case 8:
                d28Var.q(new wx7(((Integer) obj).intValue()));
                break;
            case 9:
                String str = (String) obj;
                str.getClass();
                d28Var.q(new fz7(str));
                break;
            case 10:
                pz7 pz7Var = (pz7) obj;
                pz7Var.getClass();
                d28Var.q(new cy7(pz7Var));
                break;
            case 11:
                z68 z68Var = (z68) obj;
                z68Var.getClass();
                d28Var.q(new oy7(z68Var));
                break;
            case 12:
                pz7 pz7Var2 = (pz7) obj;
                pz7Var2.getClass();
                d28Var.q(new wy7(pz7Var2));
                break;
            default:
                z68 z68Var2 = (z68) obj;
                z68Var2.getClass();
                d28Var.q(new hy7(z68Var2));
                break;
        }
        return woiVar;
    }
}
