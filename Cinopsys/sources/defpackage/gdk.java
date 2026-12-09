package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gdk {
    public final ugd a;
    public final e14 b = new e14(4);

    public gdk(ugd ugdVar) {
        this.a = ugdVar;
    }

    public final void a(bjd bjdVar, ve0 ve0Var) throws Exception {
        qe0 qe0Var = (qe0) ve0Var.keySet();
        ve0 ve0Var2 = qe0Var.q;
        if (ve0Var2.isEmpty()) {
            return;
        }
        byte b = 0;
        if (ve0Var.u > 999) {
            vbb.F0(ve0Var, new fdk(this, bjdVar, b));
            return;
        }
        StringBuilder sbH = q8k.h("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        qt.b(ve0Var2.u, sbH);
        sbH.append(")");
        jjd jjdVarF0 = bjdVar.f0(sbH.toString());
        Iterator it = qe0Var.iterator();
        int i = 1;
        while (true) {
            kz6 kz6Var = (kz6) it;
            if (!kz6Var.hasNext()) {
                try {
                    break;
                } finally {
                    jjdVarF0.close();
                }
            } else {
                jjdVarF0.A(i, (String) kz6Var.next());
                i++;
            }
        }
        jjdVarF0.getClass();
        int iD = qgl.D(jjdVarF0, "work_spec_id");
        if (iD != -1) {
            while (jjdVarF0.Z()) {
                List list = (List) ve0Var.get(jjdVarF0.L(iD));
                if (list != null) {
                    byte[] blob = jjdVarF0.getBlob(0);
                    ln3 ln3Var = ln3.b;
                    list.add(ick.U(blob));
                }
            }
        }
    }

    public final void b(bjd bjdVar, ve0 ve0Var) throws Exception {
        qe0 qe0Var = (qe0) ve0Var.keySet();
        ve0 ve0Var2 = qe0Var.q;
        if (ve0Var2.isEmpty()) {
            return;
        }
        byte b = 1;
        if (ve0Var.u > 999) {
            vbb.F0(ve0Var, new fdk(this, bjdVar, b));
            return;
        }
        StringBuilder sbH = q8k.h("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        qt.b(ve0Var2.u, sbH);
        sbH.append(")");
        jjd jjdVarF0 = bjdVar.f0(sbH.toString());
        Iterator it = qe0Var.iterator();
        int i = 1;
        while (true) {
            kz6 kz6Var = (kz6) it;
            if (!kz6Var.hasNext()) {
                try {
                    break;
                } finally {
                    jjdVarF0.close();
                }
            } else {
                jjdVarF0.A(i, (String) kz6Var.next());
                i++;
            }
        }
        jjdVarF0.getClass();
        int iD = qgl.D(jjdVarF0, "work_spec_id");
        if (iD != -1) {
            while (jjdVarF0.Z()) {
                List list = (List) ve0Var.get(jjdVarF0.L(iD));
                if (list != null) {
                    list.add(jjdVarF0.L(0));
                }
            }
        }
    }

    public final void c(String str) {
        str.getClass();
        bki.P(this.a, false, true, new e60(str, (byte) 13));
    }

    public final dck d(String str) {
        str.getClass();
        return (dck) bki.P(this.a, true, false, new e60(str, (byte) 12));
    }

    public final bdk e(String str) {
        str.getClass();
        return (bdk) bki.P(this.a, true, false, new e60(str, (byte) 16));
    }

    public final List f(String str) {
        str.getClass();
        return (List) bki.P(this.a, true, false, new e60(str, (byte) 14));
    }

    public final void g(String str, long j) {
        str.getClass();
        ((Number) bki.P(this.a, false, true, new ddk((byte) 0, j, str))).intValue();
    }

    public final void h(int i, String str) {
        str.getClass();
        bki.P(this.a, false, true, new xn8(str, i, (byte) 20));
    }

    public final void i(String str, long j) {
        str.getClass();
        bki.P(this.a, false, true, new ddk((byte) 1, j, str));
    }

    public final void j(dck dckVar, String str) {
        str.getClass();
        ((Number) bki.P(this.a, false, true, new i2b(dckVar, str, (byte) 22))).intValue();
    }

    public final void k(int i, String str) {
        str.getClass();
        bki.P(this.a, false, true, new nvg(i, str, (byte) 2));
    }
}
