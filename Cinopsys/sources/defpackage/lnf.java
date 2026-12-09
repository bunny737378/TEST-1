package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lnf {
    public static final knf Companion = new knf();
    public final Integer a;
    public final String b;

    public /* synthetic */ lnf(int i, String str, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lnf)) {
            return false;
        }
        lnf lnfVar = (lnf) obj;
        return e77.i(this.a, lnfVar.a) && e77.i(this.b, lnfVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "SimklStudio(id=" + this.a + ", name=" + this.b + ")";
    }
}
