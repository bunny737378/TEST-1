package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fl3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ fl3(e4a e4aVar, gt5 gt5Var) {
        this.q = (byte) 1;
        this.t = e4aVar;
        this.u = gt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        gt5 gt5Var = this.u;
        switch (b) {
            case 0:
                gt5Var.j(xcg.y1((String) e4aVar.getValue()).toString());
                break;
            case 1:
                lh lhVarB = ((d18) e4aVar.getValue()).b();
                if (lhVarB != null && gt5Var != null) {
                    gt5Var.j(lhVarB);
                }
                break;
            case 2:
                lh lhVarB2 = ((d18) e4aVar.getValue()).b();
                if (lhVarB2 != null) {
                    gt5Var.j(lhVarB2);
                }
                break;
            case 3:
                e4aVar.setValue(Boolean.TRUE);
                gt5Var.j(nw9.a);
                break;
            case 4:
                gt5Var.j((String) e4aVar.getValue());
                break;
            case 5:
                gt5Var.j(xcg.y1(((c4h) e4aVar.getValue()).a.t).toString());
                break;
            case 6:
                e4aVar.setValue(Boolean.FALSE);
                gt5Var.j(xbg.INSTANCE);
                break;
            case 7:
                gt5Var.j((Set) e4aVar.getValue());
                break;
            case 8:
                gt5Var.j(((ald) e4aVar.getValue()).a);
                break;
            case 9:
                Boolean bool = (Boolean) e4aVar.getValue();
                bool.booleanValue();
                gt5Var.j(bool);
                break;
            default:
                e4aVar.setValue(Boolean.TRUE);
                gt5Var.j(oue.a);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fl3(gt5 gt5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.u = gt5Var;
        this.t = e4aVar;
    }
}
