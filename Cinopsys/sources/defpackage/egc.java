package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class egc {
    public final kp7 a;

    public egc(et5 et5Var) {
        this.a = new kp7(et5Var);
    }

    public ggc a(Object obj) {
        return new ggc(this, obj, obj == null, null, null, true);
    }

    public nwi b() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[PHI: r4
      0x0041: PHI (r4v2 nwi) = (r4v6 nwi), (r4v7 nwi) binds: [B:21:0x003f, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public final nwi c(ggc ggcVar, nwi nwiVar) {
        nwi nwiVar2;
        nwi nwiVar3 = null;
        nwiVar3 = null;
        nwiVar3 = null;
        nwiVar3 = null;
        nwiVar3 = null;
        nwiVar3 = null;
        if (nwiVar instanceof bl4) {
            if (ggcVar.e) {
                bl4 bl4Var = (bl4) nwiVar;
                bl4Var.a.setValue(ggcVar.a());
                nwiVar3 = bl4Var;
            }
        } else if (nwiVar instanceof s6g) {
            if ((ggcVar.b || ggcVar.f != null) && !ggcVar.e) {
                s6g s6gVar = (s6g) nwiVar;
                boolean zI = e77.i(ggcVar.a(), s6gVar.a);
                nwiVar2 = s6gVar;
                if (zI) {
                    nwiVar3 = nwiVar2;
                }
            }
        } else if (nwiVar instanceof a23) {
            gt5 gt5Var = ggcVar.d;
            a23 a23Var = (a23) nwiVar;
            gt5 gt5Var2 = a23Var.a;
            nwiVar2 = a23Var;
            if (gt5Var == gt5Var2) {
                nwiVar3 = nwiVar2;
            }
        }
        if (nwiVar3 != null) {
            return nwiVar3;
        }
        if (!ggcVar.e) {
            gt5 gt5Var3 = ggcVar.d;
            return gt5Var3 != null ? new a23(gt5Var3) : new s6g(ggcVar.a());
        }
        Object obj = ggcVar.f;
        fzf fzfVar = ggcVar.c;
        if (fzfVar == null) {
            fzfVar = ya6.L;
        }
        return new bl4(new f4b(obj, fzfVar));
    }
}
