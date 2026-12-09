package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vxa implements wxa {
    public final String a;
    public final String b;

    public vxa(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vxa)) {
            return false;
        }
        vxa vxaVar = (vxa) obj;
        return e77.i(this.a, vxaVar.a) && e77.i(this.b, vxaVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("Photo(path=", this.a, ", recipe=", this.b, ")");
    }
}
