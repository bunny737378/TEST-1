package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cwj {
    public final dwj a;
    public final Set b;

    public cwj(dwj dwjVar) {
        this.a = dwjVar;
        this.b = tp4.q;
    }

    public final Set a() {
        return this.b;
    }

    public final dwj b() {
        return this.a;
    }

    public final cwj c(cwj cwjVar) {
        cwjVar.getClass();
        return new cwj(this.a.g(cwjVar.a), cce.n0(this.b, cwjVar.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cwj)) {
            return false;
        }
        cwj cwjVar = (cwj) obj;
        return e77.i(this.a, cwjVar.a) && e77.i(this.b, cwjVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Outcome(totals=" + this.a + ", skip=" + this.b + ")";
    }

    public cwj(dwj dwjVar, Set set) {
        this.a = dwjVar;
        this.b = set;
    }
}
