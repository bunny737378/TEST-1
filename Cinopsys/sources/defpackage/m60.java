package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m60 extends n60 {
    public final Object a;

    public m60(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m60) && e77.i(this.a, ((m60) obj).a);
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
