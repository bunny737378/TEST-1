package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aqc {
    public final v2 a;
    public final String b;
    public final boolean c;

    public aqc(v2 v2Var, String str, boolean z) {
        v2Var.getClass();
        this.a = v2Var;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aqc)) {
            return false;
        }
        aqc aqcVar = (aqc) obj;
        return e77.i(this.a, aqcVar.a) && e77.i(this.b, aqcVar.b) && this.c == aqcVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RailProviders(watchProviders=");
        sb.append(this.a);
        sb.append(", link=");
        sb.append(this.b);
        sb.append(", loading=");
        return lra.r(sb, this.c, ")");
    }
}
