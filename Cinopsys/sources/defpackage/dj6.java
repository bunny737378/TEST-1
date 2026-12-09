package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dj6 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ dj6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
    }

    @Override // defpackage.et5
    public final Object b() throws IOException {
        boolean z;
        byte b = this.q;
        boolean z2 = true;
        Object obj = this.y;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                ml7 ml7Var = (ml7) obj4;
                ml7 ml7Var2 = (ml7) obj3;
                ml7 ml7Var3 = (ml7) obj2;
                ml7 ml7Var4 = (ml7) obj;
                tj6 tj6Var = (tj6) ql2.N0(((c4b) ((qx3) obj5).e.u).h(), (List) obj6);
                int i = tj6Var == null ? -1 : rj6.a[tj6Var.ordinal()];
                if (i == -1) {
                    return null;
                }
                if (i == 1) {
                    return ml7Var;
                }
                if (i == 2) {
                    return ml7Var2;
                }
                if (i == 3) {
                    return ml7Var3;
                }
                if (i == 4) {
                    return ml7Var4;
                }
                qp3.c();
                return null;
            default:
                bkd bkdVar = (bkd) obj6;
                fnd fndVar = (fnd) obj5;
                hkd hkdVar = (hkd) obj4;
                String str = (String) obj3;
                Object[] objArr = (Object[]) obj;
                if (bkdVar.t != hkdVar) {
                    bkdVar.t = hkdVar;
                    z = true;
                } else {
                    z = false;
                }
                if (e77.i(bkdVar.u, str)) {
                    z2 = z;
                } else {
                    bkdVar.u = str;
                }
                bkdVar.q = fndVar;
                bkdVar.v = obj2;
                bkdVar.w = objArr;
                gkd gkdVar = bkdVar.x;
                if (gkdVar != null && z2) {
                    ((fsc) gkdVar).t();
                    bkdVar.x = null;
                    bkdVar.b();
                }
                return woi.a;
        }
    }
}
