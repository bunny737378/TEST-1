package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e8c implements et5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ v58 t;
    public final /* synthetic */ lcc u;

    public /* synthetic */ e8c(v58 v58Var, lcc lccVar) {
        this.t = v58Var;
        this.u = lccVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        List list = mp4.q;
        lcc lccVar = this.u;
        v58 v58Var = this.t;
        switch (b) {
            case 0:
                ArrayList arrayListP = ncc.p(v58Var, lccVar);
                if (arrayListP != null) {
                    list = arrayListP;
                }
                y78 y78VarB = ncc.b(lccVar.R0, v58Var);
                String str = y78VarB.c;
                if (!xcg.X0(str)) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        String lowerCase2 = ((i38) obj).d.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (xcg.K0(lowerCase2, lowerCase, false)) {
                            arrayList.add(obj);
                        }
                    }
                    list = arrayList;
                }
                boolean z = y78VarB.b == i1g.q;
                int iOrdinal = y78VarB.a.ordinal();
                if (iOrdinal == 0) {
                    return z ? ql2.n1(list, new c49((byte) 25)) : ql2.n1(list, new mcc((byte) 0));
                }
                if (iOrdinal == 1) {
                    return z ? ql2.n1(list, new c49((byte) 26)) : ql2.n1(list, new mcc((byte) 1));
                }
                if (iOrdinal == 2) {
                    return z ? ql2.n1(list, new c49((byte) 27)) : ql2.n1(list, new mcc((byte) 2));
                }
                if (iOrdinal == 3) {
                    return z ? ql2.n1(list, new c49((byte) 28)) : ql2.n1(list, new mcc((byte) 3));
                }
                if (iOrdinal != 4) {
                    qp3.c();
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list) {
                    if (((i38) obj2).n != null) {
                        arrayList2.add(obj2);
                    } else {
                        arrayList3.add(obj2);
                    }
                }
                return ql2.f1(z ? ql2.n1(arrayList2, new c49((byte) 29)) : ql2.n1(arrayList2, new mcc((byte) 4)), arrayList3);
            default:
                int iOrdinal2 = v58Var.ordinal();
                if (iOrdinal2 == 6) {
                    mx6 mx6Var = lccVar.V;
                    if (mx6Var != null) {
                        list = mx6Var;
                    }
                    return ncc.a(list, lccVar.T);
                }
                if (iOrdinal2 != 8) {
                    mx6 mx6Var2 = lccVar.S;
                    if (mx6Var2 != null) {
                        list = mx6Var2;
                    }
                    return ncc.a(list, lccVar.T);
                }
                mx6 mx6Var3 = lccVar.W;
                if (mx6Var3 != null) {
                    list = mx6Var3;
                }
                return ncc.a(list, lccVar.T);
        }
    }

    public /* synthetic */ e8c(lcc lccVar, v58 v58Var) {
        this.u = lccVar;
        this.t = v58Var;
    }
}
