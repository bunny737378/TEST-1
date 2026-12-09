package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fij {
    public static final eij Companion = new eij();
    public final String a;
    public final Long b;
    public final String c;
    public final zhj d;

    public /* synthetic */ fij(int i, String str, Long l, String str2, zhj zhjVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = zhjVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fij)) {
            return false;
        }
        fij fijVar = (fij) obj;
        return e77.i(this.a, fijVar.a) && e77.i(this.b, fijVar.b) && e77.i(this.c, fijVar.c) && e77.i(this.d, fijVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        zhj zhjVar = this.d;
        return iHashCode3 + (zhjVar != null ? zhjVar.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrDynamicSource(kind=" + this.a + ", listId=" + this.b + ", slug=" + this.c + ", params=" + this.d + ")";
    }
}
