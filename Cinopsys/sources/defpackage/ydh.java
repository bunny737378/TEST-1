package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ydh implements zdh {
    public static final xdh Companion = new xdh();
    public final Integer a;
    public final Integer b;
    public final boolean c;

    public /* synthetic */ ydh(int i, Integer num, Integer num2, boolean z) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ydh)) {
            return false;
        }
        ydh ydhVar = (ydh) obj;
        return e77.i(this.a, ydhVar.a) && e77.i(this.b, ydhVar.b) && this.c == ydhVar.c;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return lra.r(bvc.m("Show(firstYear=", this.a, ", lastYear=", this.b, ", ended="), this.c, ")");
    }

    public ydh(Integer num, Integer num2, boolean z) {
        this.a = num;
        this.b = num2;
        this.c = z;
    }
}
