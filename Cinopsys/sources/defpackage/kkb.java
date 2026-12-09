package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kkb {
    public final dkb a;
    public final pjb b;

    public kkb() {
        this(null, new pjb());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kkb)) {
            return false;
        }
        kkb kkbVar = (kkb) obj;
        return e77.i(this.b, kkbVar.b) && e77.i(this.a, kkbVar.a);
    }

    public final int hashCode() {
        dkb dkbVar = this.a;
        int iHashCode = (dkbVar != null ? dkbVar.hashCode() : 0) * 31;
        pjb pjbVar = this.b;
        return iHashCode + (pjbVar != null ? pjbVar.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ")";
    }

    public kkb(dkb dkbVar, pjb pjbVar) {
        this.a = dkbVar;
        this.b = pjbVar;
    }
}
