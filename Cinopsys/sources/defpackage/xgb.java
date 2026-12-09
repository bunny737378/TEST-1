package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xgb {
    public final mhb a;
    public final String b;

    public xgb(mhb mhbVar, String str) {
        this.a = mhbVar;
        this.b = str;
    }

    public final mhb a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xgb)) {
            return false;
        }
        xgb xgbVar = (xgb) obj;
        return this.a.equals(xgbVar.a) && this.b.equals(xgbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ResolvedSeason(outcome=" + this.a + ", showTitle=" + this.b + ")";
    }
}
