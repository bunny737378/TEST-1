package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fp2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ fp2(gt5 gt5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                c4h c4hVar = (c4h) obj;
                c4hVar.getClass();
                e4aVar.setValue(c4hVar);
                gt5Var.j(c4hVar.a.t);
                break;
            case 1:
                br2 br2Var = (br2) obj;
                br2Var.getClass();
                e4aVar.setValue(Boolean.FALSE);
                gt5Var.j(new ds2(br2Var));
                break;
            case 2:
                e4aVar.setValue(Boolean.FALSE);
                gt5Var.j(new es2((String) obj));
                break;
            case 3:
                gt5Var.j(new g34(((Integer) obj).intValue()));
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 4:
                bu0 bu0Var = (bu0) obj;
                bu0Var.getClass();
                e4aVar.setValue(Boolean.FALSE);
                gt5Var.j(bu0Var);
                break;
            case 5:
                qub qubVar = (qub) obj;
                qubVar.getClass();
                e4aVar.setValue(Boolean.FALSE);
                gt5Var.j(qubVar);
                break;
            case 6:
                String str = (String) obj;
                str.getClass();
                e4aVar.setValue(Boolean.FALSE);
                gt5Var.j(str);
                break;
            case 7:
                Double d = (Double) obj;
                d.getClass();
                gt5Var.j(d);
                e4aVar.setValue(Boolean.FALSE);
                break;
            case 8:
                vtc vtcVar = (vtc) obj;
                vtcVar.getClass();
                e4aVar.setValue(vtcVar);
                gt5Var.j(vtcVar.name());
                break;
            case 9:
                rxc rxcVar = (rxc) obj;
                rxcVar.getClass();
                e4aVar.setValue(rxcVar);
                gt5Var.j(rxcVar.name());
                break;
            case 10:
                c4h c4hVar2 = (c4h) obj;
                c4hVar2.getClass();
                e4aVar.setValue(c4hVar2);
                gt5Var.j(c4hVar2.a.t);
                break;
            case 11:
                c4h c4hVar3 = (c4h) obj;
                c4hVar3.getClass();
                e4aVar.setValue(c4hVar3);
                gt5Var.j(c4hVar3.a.t);
                break;
            case 12:
                c4h c4hVar4 = (c4h) obj;
                c4hVar4.getClass();
                e4aVar.setValue(c4hVar4);
                gt5Var.j(c4hVar4.a.t);
                break;
            default:
                e4aVar.setValue(Boolean.TRUE);
                gt5Var.j(obj);
                break;
        }
        return woiVar;
    }
}
