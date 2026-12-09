package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d1e {
    public final mv9 a;
    public final ate b;
    public final rud c;
    public final w1j d;

    public d1e(mv9 mv9Var, ate ateVar, rud rudVar, w1j w1jVar) {
        this.a = mv9Var;
        this.b = ateVar;
        this.c = rudVar;
        this.d = w1jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1e)) {
            return false;
        }
        d1e d1eVar = (d1e) obj;
        return this.a.equals(d1eVar.a) && this.b.equals(d1eVar.b) && this.c.equals(d1eVar.c) && this.d.equals(d1eVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SeeAllDaos(movieDao=" + this.a + ", showDao=" + this.b + ", seasonDao=" + this.c + ", watchHistoryDao=" + this.d + ")";
    }
}
