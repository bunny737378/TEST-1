package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u58 {
    public static final u58 f = new u58(null, null, null, null, null);
    public final e6h a;
    public final e6h b;
    public final e6h c;
    public final fw4 d;
    public final fw4 e;

    public u58(e6h e6hVar, e6h e6hVar2, e6h e6hVar3, fw4 fw4Var, fw4 fw4Var2) {
        this.a = e6hVar;
        this.b = e6hVar2;
        this.c = e6hVar3;
        this.d = fw4Var;
        this.e = fw4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u58)) {
            return false;
        }
        u58 u58Var = (u58) obj;
        return e77.i(this.a, u58Var.a) && e77.i(this.b, u58Var.b) && e77.i(this.c, u58Var.c) && e77.i(this.d, u58Var.d) && e77.i(this.e, u58Var.e);
    }

    public final int hashCode() {
        e6h e6hVar = this.a;
        int iHashCode = (e6hVar == null ? 0 : Long.hashCode(e6hVar.a)) * 31;
        e6h e6hVar2 = this.b;
        int iHashCode2 = (iHashCode + (e6hVar2 == null ? 0 : Long.hashCode(e6hVar2.a))) * 31;
        e6h e6hVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (e6hVar3 == null ? 0 : Long.hashCode(e6hVar3.a))) * 31;
        fw4 fw4Var = this.d;
        int iHashCode4 = (iHashCode3 + (fw4Var == null ? 0 : fw4Var.hashCode())) * 31;
        fw4 fw4Var2 = this.e;
        return iHashCode4 + (fw4Var2 != null ? fw4Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ListStyle(markerIndent=" + this.a + ", contentsIndent=" + this.b + ", itemSpacing=" + this.c + ", orderedMarkers=" + this.d + ", unorderedMarkers=" + this.e + ")";
    }
}
