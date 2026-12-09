package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lfg implements pv6 {
    public final qt6 a;
    public final kv6 b;
    public final bo3 c;
    public final hj9 d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public lfg(qt6 qt6Var, kv6 kv6Var, bo3 bo3Var, hj9 hj9Var, String str, boolean z, boolean z2) {
        this.a = qt6Var;
        this.b = kv6Var;
        this.c = bo3Var;
        this.d = hj9Var;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    @Override // defpackage.pv6
    public final qt6 a() {
        return this.a;
    }

    @Override // defpackage.pv6
    public final kv6 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lfg)) {
            return false;
        }
        lfg lfgVar = (lfg) obj;
        return e77.i(this.a, lfgVar.a) && this.b.equals(lfgVar.b) && this.c == lfgVar.c && e77.i(this.d, lfgVar.d) && e77.i(this.e, lfgVar.e) && this.f == lfgVar.f && this.g == lfgVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        hj9 hj9Var = this.d;
        int iHashCode2 = (iHashCode + (hj9Var == null ? 0 : hj9Var.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + tb2.d((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuccessResult(image=");
        sb.append(this.a);
        sb.append(", request=");
        sb.append(this.b);
        sb.append(", dataSource=");
        sb.append(this.c);
        sb.append(", memoryCacheKey=");
        sb.append(this.d);
        sb.append(", diskCacheKey=");
        bvc.x(this.e, ", isSampled=", ", isPlaceholderCached=", sb, this.f);
        return lra.r(sb, this.g, ")");
    }
}
