package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qkf {
    public final cze a;
    public final rb9 b;

    public qkf(cze czeVar, rb9 rb9Var) {
        this.a = czeVar;
        this.b = rb9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qkf)) {
            return false;
        }
        qkf qkfVar = (qkf) obj;
        return this.a.equals(qkfVar.a) && this.b.equals(qkfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SimklRatingShowIngestion(show=" + this.a + ", mediaCache=" + this.b + ")";
    }
}
