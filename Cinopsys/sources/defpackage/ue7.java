package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ue7 {
    public static final te7 Companion = new te7();
    public final String a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ ue7(int i, Integer num, Integer num2, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue7)) {
            return false;
        }
        ue7 ue7Var = (ue7) obj;
        return e77.i(this.a, ue7Var.a) && e77.i(this.b, ue7Var.b) && e77.i(this.c, ue7Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(b3.o("KlipyMedia(url=", this.a, ", width=", this.b, ", height="), this.c, ")");
    }
}
