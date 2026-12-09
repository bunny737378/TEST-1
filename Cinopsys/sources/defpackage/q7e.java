package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q7e {
    public final g9j a;
    public final g9j b;

    public q7e(g9j g9jVar, g9j g9jVar2) {
        this.a = g9jVar;
        this.b = g9jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7e)) {
            return false;
        }
        q7e q7eVar = (q7e) obj;
        return this.a == q7eVar.a && this.b == q7eVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.a + ", endAffinity=" + this.b + ")";
    }
}
