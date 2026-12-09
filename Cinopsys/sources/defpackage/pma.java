package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pma extends qma {
    public final Object a;

    public pma(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pma) && e77.i(this.a, ((pma) obj).a);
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
