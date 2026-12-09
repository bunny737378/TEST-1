package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uxa implements wxa {
    public final eub a;
    public final String b;
    public final qub c;

    public uxa(eub eubVar, String str, qub qubVar) {
        this.a = eubVar;
        this.b = str;
        this.c = qubVar;
    }

    public final eub a() {
        return this.a;
    }

    public final qub b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uxa)) {
            return false;
        }
        uxa uxaVar = (uxa) obj;
        return this.a == uxaVar.a && e77.i(this.b, uxaVar.b) && this.c == uxaVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "Cover(mode=" + this.a + ", url=" + this.b + ", rule=" + this.c + ")";
    }

    public /* synthetic */ uxa(eub eubVar, String str) {
        this(eubVar, str, qub.q);
    }
}
