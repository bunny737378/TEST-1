package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pq2 {
    public final ln a;
    public final ln b;

    public pq2(ln lnVar, ln lnVar2) {
        this.a = lnVar;
        this.b = lnVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq2)) {
            return false;
        }
        pq2 pq2Var = (pq2) obj;
        return this.a == pq2Var.a && this.b == pq2Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CommentSafetyActions(onReport=" + this.a + ", onBlock=" + this.b + ")";
    }
}
