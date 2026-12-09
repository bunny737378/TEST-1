package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bxd {
    public final fy6 a;
    public final fpc b;
    public final ce5 c;

    public bxd(fy6 fy6Var, fpc fpcVar, ce5 ce5Var) {
        this.a = fy6Var;
        this.b = fpcVar;
        this.c = ce5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bxd) {
            bxd bxdVar = (bxd) obj;
            if (this.a.equals(bxdVar.a) && this.b == bxdVar.b && this.c.equals(bxdVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SeasonDetailEngagement(inAppReviewManager=" + this.a + ", quickRateManager=" + this.b + ", analyticsTracker=" + this.c + ")";
    }
}
