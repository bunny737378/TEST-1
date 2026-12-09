package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class iy6 {
    public final h4d a;
    public final fc0 b;

    public iy6(h4d h4dVar, fc0 fc0Var) {
        h4dVar.getClass();
        fc0Var.getClass();
        this.a = h4dVar;
        this.b = fc0Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    public final xuh a(ec0 ec0Var) {
        Object next;
        h4d h4dVar = this.a;
        oe5 oe5Var = h4dVar.a;
        boolean zD = oe5Var.d("inapp_update_enabled");
        String strG = oe5Var.g("inapp_update_default_type");
        esi.q.getClass();
        ws4 ws4Var = esi.x;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!edg.x0(((esi) next).name(), strG, true));
        esi esiVar = (esi) next;
        if (esiVar == null) {
            esiVar = esi.t;
        }
        hy6 hy6Var = new hy6(zD, esiVar, (int) oe5Var.f("inapp_update_priority_threshold"), (int) oe5Var.f("inapp_update_staleness_days"), h4dVar.h(oe5Var.g("inapp_update_blocked_versions")));
        if (!hy6Var.c()) {
            vc7 vc7Var = ef8.b;
            return qri.i;
        }
        int iE = ec0Var.e();
        sri sriVar = sri.i;
        if (iE != 2) {
            vc7 vc7Var2 = ef8.b;
            return sriVar;
        }
        this.b.getClass();
        boolean zContains = hy6Var.a().contains("2.2.114");
        esi esiVarB = esi.u;
        if (zContains || ec0Var.f() >= hy6Var.d()) {
            vc7 vc7Var3 = ef8.b;
        } else if (hy6Var.e() <= 0) {
            vc7 vc7Var4 = ef8.b;
            Objects.toString(hy6Var.b());
            esiVarB = hy6Var.b();
        } else {
            Integer numB = ec0Var.b();
            if ((numB != null ? numB.intValue() : 0) >= hy6Var.e()) {
                vc7 vc7Var5 = ef8.b;
            } else {
                vc7 vc7Var6 = ef8.b;
                Objects.toString(hy6Var.b());
                esiVarB = hy6Var.b();
            }
        }
        if (esiVarB == esi.v) {
            return sriVar;
        }
        dc0 dc0Var = new dc0(ec0Var.a(), ec0Var.f(), ec0Var.b());
        Objects.toString(esiVarB);
        return new rri(esiVarB, dc0Var);
    }
}
