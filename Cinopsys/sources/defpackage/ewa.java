package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class ewa extends wr9 {
    @Override // defpackage.wr9
    public final rr9 b() {
        fwa fwaVar = new fwa();
        fwaVar.I = null;
        return fwaVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        fwa fwaVar = (fwa) rr9Var;
        pz3 pz3Var = fwaVar.I;
        if (pz3Var != null) {
            fwaVar.u1(pz3Var);
        }
        fwaVar.I = null;
        fwaVar.I = null;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ewa);
    }

    public final int hashCode() {
        return 0;
    }
}
