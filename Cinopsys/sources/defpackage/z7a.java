package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z7a implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yk0 t;
    public final /* synthetic */ l8a u;

    public z7a(yk0 yk0Var, l8a l8aVar) {
        this.q = (byte) 1;
        this.t = yk0Var;
        this.u = l8aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        Object value;
        Object value2;
        w73 w73Var;
        Object value3;
        dvf dvfVar;
        Object value4;
        c8a c8aVar;
        byte b = this.q;
        yk0 yk0Var = this.t;
        l8a l8aVar = this.u;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                l8aVar.n(yk0Var);
                break;
            case 1:
                yk0 yk0Var2 = this.t;
                un9 un9Var = yk0Var2.g;
                String str = yk0Var2.d;
                String str2 = yk0Var2.q;
                l8a l8aVar2 = this.u;
                un9 un9Var2 = un9.u;
                if (un9Var == un9Var2 && !yk0Var2.c && str2 != null && yk0Var2.s) {
                    l8aVar2.getClass();
                    if (str2 != null && (w73Var = (w73) l8aVar2.d.get(l8aVar2.g)) != null) {
                        l8aVar2.v.clear();
                        n5g n5gVar = l8aVar2.h;
                        do {
                            value3 = n5gVar.getValue();
                            dvfVar = dvf.t;
                        } while (!n5gVar.i(value3, c8a.a((c8a) value3, null, null, null, null, null, new wib(yk0Var2, dvfVar, true, false, null, dvfVar, null, dvfVar, false, false, dvfVar, false), 0, 0, 223)));
                        p4g p4gVar = l8aVar2.u;
                        if (p4gVar != null) {
                            p4gVar.l(null);
                        }
                        l8aVar2.u = i53.A(e9e.r(l8aVar2), null, null, new f8a(yk0Var2, w73Var, null, l8aVar2, str2), 3);
                    }
                } else if (yk0Var2.a()) {
                    l8aVar2.j(yk0Var2);
                } else if (yk0Var2.g == un9Var2) {
                    l8aVar2.getClass();
                    n5g n5gVar2 = l8aVar2.h;
                    qfg qfgVar = (qfg) ((c8a) n5gVar2.getValue()).c.get(yk0Var2.a);
                    List list = qfgVar instanceof mfg ? ((mfg) qfgVar).b : qfgVar instanceof pfg ? ((pfg) qfgVar).a : null;
                    if (list == null) {
                        do {
                            value = n5gVar2.getValue();
                        } while (!n5gVar2.i(value, c8a.a((c8a) value, null, null, null, new ll8(yk0Var2, str, null, 28), null, null, 0, 0, 247)));
                        l8aVar2.r(str);
                    } else {
                        do {
                            value2 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value2, c8a.a((c8a) value2, null, null, null, new ll8(yk0Var2, str, ayc.h0(r7a.a(list, str, yk0Var2.e)), 16), null, null, 0, 0, 247)));
                    }
                }
                break;
            case 2:
                l8aVar.getClass();
                yk0Var.getClass();
                Object obj = ((c8a) l8aVar.h.getValue()).c.get(yk0Var.a);
                mfg mfgVar = obj instanceof mfg ? (mfg) obj : null;
                if (mfgVar != null) {
                    l8aVar.e(yk0Var, mfgVar.a);
                }
                break;
            case 3:
                l8aVar.getClass();
                yk0Var.getClass();
                l8aVar.q(yk0Var.o);
                break;
            case 4:
                l8aVar.n(yk0Var);
                break;
            case 5:
                l8aVar.getClass();
                yk0Var.getClass();
                n5g n5gVar3 = l8aVar.h;
                do {
                    value4 = n5gVar3.getValue();
                    c8aVar = (c8a) value4;
                } while (!n5gVar3.i(value4, c8a.a(c8aVar, null, null, c8aVar.c.e(yk0Var.a), null, null, null, 0, 0, 251)));
                l8aVar.v(bn1.N(yk0Var));
                break;
            default:
                l8aVar.n(yk0Var);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ z7a(l8a l8aVar, yk0 yk0Var, byte b) {
        this.q = b;
        this.u = l8aVar;
        this.t = yk0Var;
    }
}
