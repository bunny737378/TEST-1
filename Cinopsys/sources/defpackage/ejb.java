package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ejb {
    public final String a;
    public final String b;

    public ejb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ejb)) {
            return false;
        }
        ejb ejbVar = (ejb) obj;
        return this.a.equals(ejbVar.a) && e77.i(this.b, ejbVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformInfo(flavor=");
        sb.append(this.a);
        sb.append(", version=");
        return tb2.p(sb, this.b, ')');
    }
}
