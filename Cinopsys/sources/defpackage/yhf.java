package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yhf implements aif {
    public final String a;
    public final String b;

    public yhf(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yhf)) {
            return false;
        }
        yhf yhfVar = (yhf) obj;
        return e77.i(this.a, yhfVar.a) && e77.i(this.b, yhfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("Failure(type=", this.a, ", error=", this.b, ")");
    }
}
