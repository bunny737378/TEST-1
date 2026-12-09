package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h52 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ do7 t;

    public /* synthetic */ h52(do7 do7Var, byte b) {
        this.q = b;
        this.t = do7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        wn7 wn7Var;
        byte b = this.q;
        do7 do7Var = this.t;
        switch (b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                Object obj2 = list.get(0);
                obj2.getClass();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                List listG0 = ql2.G0(list, 1);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : listG0) {
                    if (obj3 instanceof String) {
                        arrayList.add(obj3);
                    }
                }
                return new s7g(do7Var, zBooleanValue, arrayList);
            default:
                vjk vjkVar = do7Var.p;
                boolean z = do7Var.j;
                float f = -((Float) obj).floatValue();
                if ((f >= 0.0f || do7Var.d()) && (f <= 0.0f || do7Var.c())) {
                    if (Math.abs(do7Var.g) > 0.5f) {
                        m17.c("entered drag with non-zero pending scroll");
                    }
                    do7Var.c = true;
                    float f2 = do7Var.g + f;
                    do7Var.g = f2;
                    if (Math.abs(f2) > 0.5f) {
                        float f3 = do7Var.g;
                        int iRound = Math.round(f3);
                        wn7 wn7VarH = ((wn7) do7Var.e.getValue()).h(iRound, !do7Var.a);
                        if (wn7VarH != null && (wn7Var = do7Var.b) != null) {
                            wn7 wn7VarH2 = wn7Var.h(iRound, true);
                            if (wn7VarH2 != null) {
                                do7Var.b = wn7VarH2;
                            } else {
                                wn7VarH = null;
                            }
                        }
                        if (wn7VarH != null) {
                            do7Var.g(wn7VarH, do7Var.a, true);
                            nal.x(do7Var.u);
                            float f4 = f3 - do7Var.g;
                            jn7 jn7VarI = do7Var.i();
                            if (jn7VarI != null && z) {
                                jn7VarI.b(vjkVar, f4, wn7VarH);
                            }
                        } else {
                            ci7 ci7Var = do7Var.k;
                            if (ci7Var != null) {
                                ci7Var.l();
                            }
                            float f5 = f3 - do7Var.g;
                            wn7 wn7VarH3 = do7Var.h();
                            jn7 jn7VarI2 = do7Var.i();
                            if (jn7VarI2 != null && z) {
                                jn7VarI2.b(vjkVar, f5, wn7VarH3);
                            }
                        }
                    }
                    if (Math.abs(do7Var.g) > 0.5f) {
                        f -= do7Var.g;
                        do7Var.g = 0.0f;
                    }
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(-f);
        }
    }
}
