package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dub {
    public final eub a;
    public final String b;
    public final qub c;

    public dub(eub eubVar, String str, qub qubVar) {
        this.a = eubVar;
        this.b = str;
        this.c = qubVar;
    }

    public final eub a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dub)) {
            return false;
        }
        dub dubVar = (dub) obj;
        return this.a == dubVar.a && e77.i(this.b, dubVar.b) && this.c == dubVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "ProfileBackdropChoice(mode=" + this.a + ", url=" + this.b + ", rule=" + this.c + ")";
    }

    public /* synthetic */ dub() {
        this(eub.q, null, qub.q);
    }
}
