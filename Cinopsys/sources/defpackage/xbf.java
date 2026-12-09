package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xbf {
    public static final wbf Companion = new wbf();
    public final acf a;
    public final String b;

    public /* synthetic */ xbf(int i, acf acfVar, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = acfVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final acf a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xbf)) {
            return false;
        }
        xbf xbfVar = (xbf) obj;
        return e77.i(this.a, xbfVar.a) && e77.i(this.b, xbfVar.b);
    }

    public final int hashCode() {
        acf acfVar = this.a;
        int iHashCode = (acfVar == null ? 0 : acfVar.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "SimklListItemRef(ids=" + this.a + ", type=" + this.b + ")";
    }
}
