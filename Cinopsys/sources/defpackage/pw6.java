package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pw6 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ pw6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = i;
        this.w = obj3;
    }

    @Override // defpackage.et5
    public final Object b() {
        u47 u47VarB0;
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj = this.v;
        Object obj2 = this.u;
        Object obj3 = this.w;
        switch (b) {
            case 0:
                ((vt5) obj2).g((dw6) obj, Integer.valueOf(i), ((ejh) obj3).a("w500"));
                break;
            default:
                e4a e4aVar = (e4a) obj3;
                String str = (String) obj2;
                List list = (List) obj;
                u47 u47Var = (u47) e4aVar.getValue();
                str.getClass();
                list.getClass();
                if (u47Var != null) {
                    int i2 = u47Var.q;
                    int i3 = u47Var.t;
                    if (i2 == i && i3 == i) {
                        u47Var = null;
                    } else if (i == i2 - 1) {
                        u47VarB0 = new u47(i, i3, 1);
                    } else if (i == i3 + 1) {
                        u47VarB0 = new u47(i2, i, 1);
                    } else if (i == i2) {
                        u47VarB0 = new u47(i + 1, i3, 1);
                    } else {
                        u47VarB0 = i == i3 ? zsk.b0(i2, i) : new u47(i, i, 1);
                    }
                    e4aVar.setValue(u47Var);
                } else {
                    u47VarB0 = new u47(i, i, 1);
                }
                if (wj7.b0(str, list, u47VarB0).length() <= 280) {
                    u47Var = u47VarB0;
                }
                e4aVar.setValue(u47Var);
                break;
        }
        return woiVar;
    }
}
