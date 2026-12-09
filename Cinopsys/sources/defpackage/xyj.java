package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xyj {
    public static final wyj Companion = new wyj();
    public final String a;
    public final Double b;

    public /* synthetic */ xyj(int i, Double d, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xyj)) {
            return false;
        }
        xyj xyjVar = (xyj) obj;
        return e77.i(this.a, xyjVar.a) && e77.i(this.b, xyjVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        return iHashCode + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrScrobbleAnswer(action=" + this.a + ", progress=" + this.b + ")";
    }
}
