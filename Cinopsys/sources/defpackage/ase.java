package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ase {
    public final String a;
    public final Integer b;

    public ase(Integer num, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ase)) {
            return false;
        }
        ase aseVar = (ase) obj;
        return e77.i(this.a, aseVar.a) && e77.i(this.b, aseVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ShowIdMapping(backendId=" + this.a + ", tmdbId=" + this.b + ")";
    }
}
