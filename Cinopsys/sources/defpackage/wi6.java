package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wi6 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ml7 t;

    public /* synthetic */ wi6(ml7 ml7Var, byte b) {
        this.q = b;
        this.t = ml7Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        Object next;
        int iH;
        int iH2;
        byte b = this.q;
        ml7 ml7Var = this.t;
        switch (b) {
            case 0:
                int i = ((int) (ml7Var.h().i() & 4294967295L)) / 2;
                List list = ml7Var.h().p;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    int i2 = ((yk7) obj).a % 10;
                    if (i2 == 0 || i2 == 9) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        yk7 yk7Var = (yk7) next;
                        int iAbs = Math.abs(((((int) (yk7Var.v & 4294967295L)) / 2) + ((int) (yk7Var.w & 4294967295L))) - i);
                        do {
                            Object next2 = it.next();
                            yk7 yk7Var2 = (yk7) next2;
                            int iAbs2 = Math.abs(((((int) (yk7Var2.v & 4294967295L)) / 2) + ((int) (yk7Var2.w & 4294967295L))) - i);
                            if (iAbs > iAbs2) {
                                next = next2;
                                iAbs = iAbs2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                yk7 yk7Var3 = (yk7) next;
                if (yk7Var3 != null) {
                    return Integer.valueOf(yk7Var3.a);
                }
                return null;
            case 1:
                if (ml7Var != null) {
                    vx vxVar = ml7Var.c;
                    iH2 = ((c4b) vxVar.b).h();
                    iH = ((c4b) vxVar.c).h();
                } else {
                    iH = 0;
                    iH2 = 0;
                }
                return Boolean.valueOf(iH2 > 0 || iH > 50);
            default:
                xk7 xk7VarH = ml7Var.h();
                yk7 yk7Var4 = (yk7) ql2.T0(xk7VarH.p);
                return new k3b(Integer.valueOf(yk7Var4 != null ? yk7Var4.a : -1), Integer.valueOf(xk7VarH.s));
        }
    }
}
