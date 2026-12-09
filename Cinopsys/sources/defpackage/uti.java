package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uti {
    public static final tti Companion = new tti();
    public final String a;
    public final l1i b;
    public final hai c;
    public final b9i d;
    public final ixh e;
    public final nzh f;
    public final yth g;

    public /* synthetic */ uti(int i, String str, l1i l1iVar, hai haiVar, b9i b9iVar, ixh ixhVar, nzh nzhVar, yth ythVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l1iVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = haiVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = b9iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = ixhVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = nzhVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = ythVar;
        }
    }

    public final yth a() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uti)) {
            return false;
        }
        uti utiVar = (uti) obj;
        return e77.i(this.a, utiVar.a) && e77.i(this.b, utiVar.b) && e77.i(this.c, utiVar.c) && e77.i(this.d, utiVar.d) && e77.i(this.e, utiVar.e) && e77.i(this.f, utiVar.f) && e77.i(this.g, utiVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        l1i l1iVar = this.b;
        int iHashCode2 = (iHashCode + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.c;
        int iHashCode3 = (iHashCode2 + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        b9i b9iVar = this.d;
        int iHashCode4 = (iHashCode3 + (b9iVar == null ? 0 : b9iVar.hashCode())) * 31;
        ixh ixhVar = this.e;
        int iHashCode5 = (iHashCode4 + (ixhVar == null ? 0 : ixhVar.hashCode())) * 31;
        nzh nzhVar = this.f;
        int iHashCode6 = (iHashCode5 + (nzhVar == null ? 0 : nzhVar.hashCode())) * 31;
        yth ythVar = this.g;
        return iHashCode6 + (ythVar != null ? ythVar.hashCode() : 0);
    }

    public final String toString() {
        return "UserCommentItem(type=" + this.a + ", movie=" + this.b + ", show=" + this.c + ", season=" + this.d + ", episode=" + this.e + ", list=" + this.f + ", comment=" + this.g + ")";
    }
}
