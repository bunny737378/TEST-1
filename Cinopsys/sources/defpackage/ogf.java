package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ogf {
    public final n0a a;
    public final rb9 b;
    public final cea c;
    public final boolean d;

    public ogf(n0a n0aVar, rb9 rb9Var, cea ceaVar, boolean z) {
        this.a = n0aVar;
        this.b = rb9Var;
        this.c = ceaVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ogf)) {
            return false;
        }
        ogf ogfVar = (ogf) obj;
        return this.a.equals(ogfVar.a) && this.b.equals(ogfVar.b) && e77.i(this.c, ogfVar.c) && this.d == ogfVar.d;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        cea ceaVar = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode + (ceaVar == null ? 0 : ceaVar.hashCode())) * 31);
    }

    public final String toString() {
        return "SimklMovieIngestion(movie=" + this.a + ", mediaCache=" + this.b + ", note=" + this.c + ", hasMemoResponse=" + this.d + ")";
    }
}
