package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q7g {
    public final r7g a;
    public final int b;

    public q7g(r7g r7gVar, int i) {
        this.a = r7gVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7g)) {
            return false;
        }
        q7g q7gVar = (q7g) obj;
        return this.a == q7gVar.a && this.b == q7gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StatsDurationPart(unit=" + this.a + ", value=" + this.b + ")";
    }
}
