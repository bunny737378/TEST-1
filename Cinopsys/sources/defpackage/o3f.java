package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o3f {
    public static final n3f Companion = new n3f();
    public final i3f a;
    public final nrf b;

    public /* synthetic */ o3f(int i, i3f i3fVar, nrf nrfVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = i3fVar;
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
        if (!(obj instanceof o3f)) {
            return false;
        }
        o3f o3fVar = (o3f) obj;
        return e77.i(this.a, o3fVar.a) && e77.i(this.b, o3fVar.b);
    }

    public final int hashCode() {
        i3f i3fVar = this.a;
        int iHashCode = (i3fVar == null ? 0 : i3fVar.hashCode()) * 31;
        nrf nrfVar = this.b;
        return iHashCode + (nrfVar != null ? nrfVar.hashCode() : 0);
    }

    public final String toString() {
        return "SimklAddToListResponse(added=" + this.a + ", notFound=" + this.b + ")";
    }
}
