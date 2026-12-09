package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vkf {
    public static final tkf Companion = new tkf();
    public final Double a;
    public final Integer b;

    public /* synthetic */ vkf(int i, Double d, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final Double a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vkf)) {
            return false;
        }
        vkf vkfVar = (vkf) obj;
        return e77.i(this.a, vkfVar.a) && e77.i(this.b, vkfVar.b);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "SimklRatingValue(rating=" + this.a + ", votes=" + this.b + ")";
    }
}
