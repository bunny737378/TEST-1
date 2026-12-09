package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class afi {
    public static final zei Companion = new zei();
    public final xei a;
    public final vsh b;
    public final kzh c;
    public final e3i d;
    public final eai e;

    public /* synthetic */ afi(int i, xei xeiVar, vsh vshVar, kzh kzhVar, e3i e3iVar, eai eaiVar) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, yei.a.e());
            throw null;
        }
        this.a = xeiVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vshVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = kzhVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = e3iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = eaiVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afi)) {
            return false;
        }
        afi afiVar = (afi) obj;
        return e77.i(this.a, afiVar.a) && e77.i(this.b, afiVar.b) && e77.i(this.c, afiVar.c) && e77.i(this.d, afiVar.d) && e77.i(this.e, afiVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vsh vshVar = this.b;
        int iHashCode2 = (iHashCode + (vshVar == null ? 0 : vshVar.hashCode())) * 31;
        kzh kzhVar = this.c;
        int iHashCode3 = (iHashCode2 + (kzhVar == null ? 0 : kzhVar.hashCode())) * 31;
        e3i e3iVar = this.d;
        int iHashCode4 = (iHashCode3 + (e3iVar == null ? 0 : e3iVar.hashCode())) * 31;
        eai eaiVar = this.e;
        return iHashCode4 + (eaiVar != null ? eaiVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktUserSettings(user=" + this.a + ", account=" + this.b + ", limits=" + this.c + ", permissions=" + this.d + ", sharingText=" + this.e + ")";
    }
}
