package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lq0 extends q25 {
    public final Integer a;

    public lq0(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q25)) {
            return false;
        }
        Integer num = this.a;
        lq0 lq0Var = (lq0) ((q25) obj);
        if (num == null) {
            return lq0Var.a == null;
        }
        return num.equals(lq0Var.a);
    }

    public final int hashCode() {
        Integer num = this.a;
        return 1000003 ^ (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return fk2.n(new StringBuilder("ExternalPRequestContext{originAssociatedProductId="), this.a, "}");
    }
}
