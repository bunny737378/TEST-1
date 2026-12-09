package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rri extends xuh {
    public final esi i;
    public final dc0 j;

    public rri(esi esiVar, dc0 dc0Var) {
        esiVar.getClass();
        this.i = esiVar;
        this.j = dc0Var;
    }

    public final dc0 Y() {
        return this.j;
    }

    public final esi Z() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rri)) {
            return false;
        }
        rri rriVar = (rri) obj;
        return this.i == rriVar.i && this.j.equals(rriVar.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + (this.i.hashCode() * 31);
    }

    public final String toString() {
        return "Eligible(updateType=" + this.i + ", updateDetails=" + this.j + ")";
    }
}
