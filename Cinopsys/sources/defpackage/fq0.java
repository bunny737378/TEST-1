package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fq0 {
    public final boolean a;
    public final l9g b;

    public fq0(boolean z, l9g l9gVar) {
        this.a = z;
        this.b = l9gVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fq0)) {
            return false;
        }
        fq0 fq0Var = (fq0) obj;
        if (this.a != fq0Var.a) {
            return false;
        }
        l9g l9gVar = fq0Var.b;
        l9g l9gVar2 = this.b;
        if (l9gVar2 == null) {
            return l9gVar == null;
        }
        return l9gVar2.equals(l9gVar);
    }

    public final int hashCode() {
        int i = ((this.a ? 1231 : 1237) ^ 1000003) * 1000003;
        l9g l9gVar = this.b;
        return i ^ (l9gVar == null ? 0 : l9gVar.hashCode());
    }

    public final String toString() {
        return "EndSpanOptions{sampleToLocalSpanStore=" + this.a + ", status=" + this.b + "}";
    }
}
