package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zad extends bbd {
    public final int a;
    public final bjh b;

    public zad(int i, bjh bjhVar) {
        this.a = i;
        this.b = bjhVar;
    }

    public final bjh a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zad)) {
            return false;
        }
        zad zadVar = (zad) obj;
        return this.a == zadVar.a && this.b == zadVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Resolved(tmdbId=" + this.a + ", source=" + this.b + ")";
    }
}
