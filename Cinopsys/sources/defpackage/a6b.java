package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class a6b implements c5b {
    public static final z5b Companion = new z5b();
    public final Boolean a;
    public final abh b;

    public /* synthetic */ a6b(int i, Boolean bool, abh abhVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = abhVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6b)) {
            return false;
        }
        a6b a6bVar = (a6b) obj;
        return e77.i(this.a, a6bVar.a) && e77.i(this.b, a6bVar.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        abh abhVar = this.b;
        return iHashCode + (abhVar != null ? abhVar.hashCode() : 0);
    }

    public final String toString() {
        return "PartialTimelineComponentItem(visible=" + this.a + ", connector=" + this.b + ')';
    }
}
