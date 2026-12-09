package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final jsh e;

    public zzd(int i, int i2, boolean z, boolean z2, jsh jshVar) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
        this.e = jshVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzd)) {
            return false;
        }
        zzd zzdVar = (zzd) obj;
        return this.a == zzdVar.a && this.b == zzdVar.b && this.c == zzdVar.c && this.d == zzdVar.d && this.e == zzdVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + tb2.d(tb2.d(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "SeasonRowCounts(total=", ", watched=", ", isDropped=");
        ee6.t(sbS, this.c, ", isFullyWatched=", this.d, ", tracking=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
