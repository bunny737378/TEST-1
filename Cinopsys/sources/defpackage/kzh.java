package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kzh {
    public static final jzh Companion = new jzh();
    public final g0i a;
    public final g0i b;
    public final g0i c;
    public final g0i d;
    public final g0i e;

    public /* synthetic */ kzh(int i, g0i g0iVar, g0i g0iVar2, g0i g0iVar3, g0i g0iVar4, g0i g0iVar5) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = g0iVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = g0iVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = g0iVar3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = g0iVar4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = g0iVar5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kzh)) {
            return false;
        }
        kzh kzhVar = (kzh) obj;
        return e77.i(this.a, kzhVar.a) && e77.i(this.b, kzhVar.b) && e77.i(this.c, kzhVar.c) && e77.i(this.d, kzhVar.d) && e77.i(this.e, kzhVar.e);
    }

    public final int hashCode() {
        g0i g0iVar = this.a;
        int iHashCode = (g0iVar == null ? 0 : g0iVar.hashCode()) * 31;
        g0i g0iVar2 = this.b;
        int iHashCode2 = (iHashCode + (g0iVar2 == null ? 0 : g0iVar2.hashCode())) * 31;
        g0i g0iVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (g0iVar3 == null ? 0 : g0iVar3.hashCode())) * 31;
        g0i g0iVar4 = this.d;
        int iHashCode4 = (iHashCode3 + (g0iVar4 == null ? 0 : g0iVar4.hashCode())) * 31;
        g0i g0iVar5 = this.e;
        return iHashCode4 + (g0iVar5 != null ? g0iVar5.hashCode() : 0);
    }

    public final String toString() {
        return "TraktLimits(list=" + this.a + ", watchlist=" + this.b + ", favorites=" + this.c + ", collection=" + this.d + ", notes=" + this.e + ")";
    }
}
