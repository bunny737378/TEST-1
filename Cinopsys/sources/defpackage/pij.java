package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pij extends uij {
    public final int a;
    public final String b;

    public pij(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.uij
    public final String a() {
        return this.b;
    }

    @Override // defpackage.uij
    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pij)) {
            return false;
        }
        pij pijVar = (pij) obj;
        return this.a == pijVar.a && e77.i(this.b, pijVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("PlanLimit(status=", this.a, ", code=", this.b, ")");
    }
}
