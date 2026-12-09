package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iqf {
    public static final hqf Companion = new hqf();
    public final wkf a;
    public final wkf b;
    public final wkf c;

    public /* synthetic */ iqf(int i, wkf wkfVar, wkf wkfVar2, wkf wkfVar3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = wkfVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = wkfVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = wkfVar3;
        }
    }

    public final wkf a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqf)) {
            return false;
        }
        iqf iqfVar = (iqf) obj;
        return e77.i(this.a, iqfVar.a) && e77.i(this.b, iqfVar.b) && e77.i(this.c, iqfVar.c);
    }

    public final int hashCode() {
        wkf wkfVar = this.a;
        int iHashCode = (wkfVar == null ? 0 : wkfVar.hashCode()) * 31;
        wkf wkfVar2 = this.b;
        int iHashCode2 = (iHashCode + (wkfVar2 == null ? 0 : wkfVar2.hashCode())) * 31;
        wkf wkfVar3 = this.c;
        return iHashCode2 + (wkfVar3 != null ? wkfVar3.hashCode() : 0);
    }

    public final String toString() {
        return "SimklTrendingRatings(simkl=" + this.a + ", imdb=" + this.b + ", mal=" + this.c + ")";
    }
}
