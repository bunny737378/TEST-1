package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lxh {
    public static final kxh Companion = new kxh();
    public final j7i a;
    public final vci b;
    public final vci c;
    public final i1i d;
    public final e8i e;
    public final vci f;
    public final vci g;

    public /* synthetic */ lxh(int i, j7i j7iVar, vci vciVar, vci vciVar2, i1i i1iVar, e8i e8iVar, vci vciVar3, vci vciVar4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = j7iVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vciVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = vciVar2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = i1iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = e8iVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = vciVar3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = vciVar4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lxh)) {
            return false;
        }
        lxh lxhVar = (lxh) obj;
        return e77.i(this.a, lxhVar.a) && e77.i(this.b, lxhVar.b) && e77.i(this.c, lxhVar.c) && e77.i(this.d, lxhVar.d) && e77.i(this.e, lxhVar.e) && e77.i(this.f, lxhVar.f) && e77.i(this.g, lxhVar.g);
    }

    public final int hashCode() {
        j7i j7iVar = this.a;
        int iHashCode = (j7iVar == null ? 0 : j7iVar.hashCode()) * 31;
        vci vciVar = this.b;
        int iHashCode2 = (iHashCode + (vciVar == null ? 0 : vciVar.hashCode())) * 31;
        vci vciVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (vciVar2 == null ? 0 : vciVar2.hashCode())) * 31;
        i1i i1iVar = this.d;
        int iHashCode4 = (iHashCode3 + (i1iVar == null ? 0 : i1iVar.hashCode())) * 31;
        e8i e8iVar = this.e;
        int iHashCode5 = (iHashCode4 + (e8iVar == null ? 0 : e8iVar.hashCode())) * 31;
        vci vciVar3 = this.f;
        int iHashCode6 = (iHashCode5 + (vciVar3 == null ? 0 : vciVar3.hashCode())) * 31;
        vci vciVar4 = this.g;
        return iHashCode6 + (vciVar4 != null ? vciVar4.hashCode() : 0);
    }

    public final String toString() {
        return "TraktExtendedRatings(trakt=" + this.a + ", tmdb=" + this.b + ", imdb=" + this.c + ", metascore=" + this.d + ", rottenTomatoes=" + this.e + ", mal=" + this.f + ", letterboxd=" + this.g + ")";
    }
}
