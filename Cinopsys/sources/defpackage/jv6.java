package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jv6 {
    public final yb3 a;
    public final yb3 b;
    public final yb3 c;
    public final ytf d;
    public final vnd e;
    public final bpb f;

    public jv6(yb3 yb3Var, yb3 yb3Var2, yb3 yb3Var3, ytf ytfVar, vnd vndVar, bpb bpbVar) {
        this.a = yb3Var;
        this.b = yb3Var2;
        this.c = yb3Var3;
        this.d = ytfVar;
        this.e = vndVar;
        this.f = bpbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jv6)) {
            return false;
        }
        jv6 jv6Var = (jv6) obj;
        return e77.i(this.a, jv6Var.a) && e77.i(this.b, jv6Var.b) && e77.i(this.c, jv6Var.c) && e77.i(this.d, jv6Var.d) && this.e == jv6Var.e && this.f == jv6Var.f;
    }

    public final int hashCode() {
        yb3 yb3Var = this.a;
        int iHashCode = (yb3Var == null ? 0 : yb3Var.hashCode()) * 31;
        yb3 yb3Var2 = this.b;
        int iHashCode2 = (iHashCode + (yb3Var2 == null ? 0 : yb3Var2.hashCode())) * 31;
        yb3 yb3Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (yb3Var3 == null ? 0 : yb3Var3.hashCode())) * 923521;
        ee2 ee2Var = ee2.P;
        int iHashCode4 = (ee2Var.hashCode() + ((ee2Var.hashCode() + ((ee2Var.hashCode() + iHashCode3) * 31)) * 31)) * 31;
        ytf ytfVar = this.d;
        int iHashCode5 = (iHashCode4 + (ytfVar == null ? 0 : ytfVar.hashCode())) * 31;
        vnd vndVar = this.e;
        int iHashCode6 = (iHashCode5 + (vndVar == null ? 0 : vndVar.hashCode())) * 31;
        bpb bpbVar = this.f;
        return iHashCode6 + (bpbVar != null ? bpbVar.hashCode() : 0);
    }

    public final String toString() {
        ee2 ee2Var = ee2.P;
        return "Defined(fileSystem=null, interceptorCoroutineContext=" + this.a + ", fetcherCoroutineContext=" + this.b + ", decoderCoroutineContext=" + this.c + ", memoryCachePolicy=null, diskCachePolicy=null, networkCachePolicy=null, placeholderFactory=" + ee2Var + ", errorFactory=" + ee2Var + ", fallbackFactory=" + ee2Var + ", sizeResolver=" + this.d + ", scale=" + this.e + ", precision=" + this.f + ")";
    }
}
