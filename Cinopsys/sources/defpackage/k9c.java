package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k9c {
    public final d0e a;
    public final int b;
    public final int c;

    public k9c(d0e d0eVar, int i, int i2) {
        this.a = d0eVar;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9c)) {
            return false;
        }
        k9c k9cVar = (k9c) obj;
        return this.a.equals(k9cVar.a) && this.b == k9cVar.b && this.c == k9cVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressSheetSeason(season=");
        sb.append(this.a);
        sb.append(", watched=");
        sb.append(this.b);
        sb.append(", aired=");
        return bjb.r(sb, this.c, ")");
    }
}
