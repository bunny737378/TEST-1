package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class erf {
    public static final drf Companion = new drf();
    public final hrf a;
    public final nrf b;

    public /* synthetic */ erf(int i, hrf hrfVar, nrf nrfVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = hrfVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = nrfVar;
        }
    }

    public final hrf a() {
        return this.a;
    }

    public final nrf b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof erf)) {
            return false;
        }
        erf erfVar = (erf) obj;
        return e77.i(this.a, erfVar.a) && e77.i(this.b, erfVar.b);
    }

    public final int hashCode() {
        hrf hrfVar = this.a;
        int iHashCode = (hrfVar == null ? 0 : hrfVar.hashCode()) * 31;
        nrf nrfVar = this.b;
        return iHashCode + (nrfVar != null ? nrfVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimklWriteAddResponse(added=" + this.a + ", notFound=" + this.b + ")";
    }
}
