package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class rh2 extends i0 {
    public jmb c0;
    public vz6 d0;

    @Override // defpackage.d07
    public final void B0() {
        J1(true);
    }

    @Override // defpackage.d07
    public final void I(iv ivVar, cmb cmbVar) {
        D1();
        if (this.N && this.R == null) {
            jw5 jw5VarD = cs4.D(this);
            t1(jw5VarD);
            this.R = jw5VarD;
        }
        if (cmbVar != cmb.t) {
            if (cmbVar == cmb.u) {
                if (this.d0 != null) {
                    ArrayList arrayList = (ArrayList) ivVar.g();
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        vz6 vz6Var = (vz6) arrayList.get(i);
                        if (vz6Var.f() && vz6Var != this.d0) {
                            J1(true);
                            break;
                        }
                    }
                }
                if (e77.i(this.S, "recognized")) {
                    this.S = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.d0 == null) {
            ArrayList arrayList2 = (ArrayList) ivVar.g();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (zr4.y((vz6) arrayList2.get(i2))) {
                    vz6 vz6Var2 = (vz6) ((ArrayList) ivVar.g()).get(0);
                    vz6Var2.a();
                    this.d0 = vz6Var2;
                    if (this.N) {
                        this.S = "waiting";
                        B1(vz6Var2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ArrayList arrayList3 = (ArrayList) ivVar.g();
        int size3 = arrayList3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            vz6 vz6Var3 = (vz6) arrayList3.get(i3);
            if (vz6Var3.f() || !vz6Var3.d() || vz6Var3.c()) {
                float fG = ((fzi) bki.p(this, x13.p)).g();
                ArrayList arrayList4 = (ArrayList) ivVar.g();
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    vz6 vz6Var4 = (vz6) arrayList4.get(i4);
                    long jB = vz6Var4.b();
                    vz6 vz6Var5 = this.d0;
                    vz6Var5.getClass();
                    boolean z = Math.abs(rma.d(rma.h(jB, vz6Var5.b()))) > fG;
                    if (vz6Var4.f() || z) {
                        J1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((vz6) ((ArrayList) ivVar.g()).get(0)).a();
        if (this.N) {
            this.S = "recognized";
            vz6 vz6Var6 = this.d0;
            vz6Var6.getClass();
            A1(vz6Var6.b(), true);
            H1();
        }
        this.d0 = null;
    }

    public final void J1(boolean z) {
        if (z) {
            this.d0 = null;
        } else {
            this.c0 = null;
        }
        z1(z);
        this.S = "idle";
    }

    @Override // defpackage.i0, defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        super.M(bmbVar, cmbVar, j);
        if (cmbVar != cmb.t) {
            if (cmbVar == cmb.u) {
                if (this.c0 != null) {
                    List list = bmbVar.a;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        jmb jmbVar = (jmb) list.get(i);
                        if (jmbVar.q() && jmbVar != this.c0) {
                            J1(false);
                            break;
                        }
                    }
                }
                if (e77.i(this.S, "recognized")) {
                    this.S = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.c0 == null) {
            if (ayg.f(bmbVar)) {
                jmb jmbVar2 = (jmb) bmbVar.a.get(0);
                jmbVar2.a();
                this.c0 = jmbVar2;
                if (this.N) {
                    this.S = "waiting";
                    C1(jmbVar2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = bmbVar.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!q7b.D((jmb) list2.get(i2))) {
                long jY1 = y1(j);
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    jmb jmbVar3 = (jmb) list2.get(i3);
                    if (jmbVar3.q() || q7b.U(jmbVar3, j, jY1)) {
                        J1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((jmb) list2.get(0)).a();
        if (this.N) {
            this.S = "recognized";
            jmb jmbVar4 = this.c0;
            jmbVar4.getClass();
            A1(jmbVar4.g(), false);
            H1();
        }
        this.c0 = null;
    }

    @Override // defpackage.nmb
    public final void W() {
        jl6 jl6Var;
        c3a c3aVar = this.I;
        if (c3aVar != null && (jl6Var = this.V) != null) {
            c3aVar.c(new kl6(jl6Var));
        }
        this.V = null;
        J1(false);
    }
}
