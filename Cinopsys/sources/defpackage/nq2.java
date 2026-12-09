package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nq2 extends oq2 {
    public final Object a;

    public nq2(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nq2) && e77.i(this.a, ((nq2) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return bjb.m(this.a, "Success(data=", ")");
    }
}
