package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qrf {
    public static final prf Companion = new prf();
    public final hrf a;
    public final nrf b;

    public /* synthetic */ qrf(int i, hrf hrfVar, nrf nrfVar) {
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

    public final nrf a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qrf)) {
            return false;
        }
        qrf qrfVar = (qrf) obj;
        return e77.i(this.a, qrfVar.a) && e77.i(this.b, qrfVar.b);
    }

    public final int hashCode() {
        hrf hrfVar = this.a;
        int iHashCode = (hrfVar == null ? 0 : hrfVar.hashCode()) * 31;
        nrf nrfVar = this.b;
        return iHashCode + (nrfVar != null ? nrfVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimklWriteRemoveResponse(deleted=" + this.a + ", notFound=" + this.b + ")";
    }
}
