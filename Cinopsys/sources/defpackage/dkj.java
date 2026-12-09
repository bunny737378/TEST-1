package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dkj {
    public static final ckj Companion = new ckj();
    public final Integer a;
    public final String b;

    public /* synthetic */ dkj(int i, String str, Integer num) {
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
        if (!(obj instanceof dkj)) {
            return false;
        }
        dkj dkjVar = (dkj) obj;
        return e77.i(this.a, dkjVar.a) && e77.i(this.b, dkjVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrGenre(id=" + this.a + ", name=" + this.b + ")";
    }
}
