package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ezh {
    public static final dzh Companion = new dzh();
    public final String a;
    public final o1i b;
    public final cxh c;
    public final kai d;
    public final s8i e;
    public final buh f;
    public final qzh g;
    public final kfi h;
    public final oxh i;
    public final ysh j;
    public final y2i k;

    public /* synthetic */ ezh(int i, String str, o1i o1iVar, cxh cxhVar, kai kaiVar, s8i s8iVar, buh buhVar, qzh qzhVar, kfi kfiVar, oxh oxhVar, ysh yshVar, y2i y2iVar) {
        if (31 != (i & 31)) {
            n7b.c0(i, 31, czh.a.e());
            throw null;
        }
        this.a = str;
        this.b = o1iVar;
        this.c = cxhVar;
        this.d = kaiVar;
        this.e = s8iVar;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = buhVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = qzhVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = kfiVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = oxhVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = yshVar;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = y2iVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ezh)) {
            return false;
        }
        ezh ezhVar = (ezh) obj;
        return e77.i(this.a, ezhVar.a) && e77.i(this.b, ezhVar.b) && e77.i(this.c, ezhVar.c) && e77.i(this.d, ezhVar.d) && e77.i(this.e, ezhVar.e) && e77.i(this.f, ezhVar.f) && e77.i(this.g, ezhVar.g) && e77.i(this.h, ezhVar.h) && e77.i(this.i, ezhVar.i) && e77.i(this.j, ezhVar.j) && e77.i(this.k, ezhVar.k);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        buh buhVar = this.f;
        int iHashCode2 = (iHashCode + (buhVar == null ? 0 : buhVar.hashCode())) * 31;
        qzh qzhVar = this.g;
        int iHashCode3 = (iHashCode2 + (qzhVar == null ? 0 : qzhVar.hashCode())) * 31;
        kfi kfiVar = this.h;
        int iHashCode4 = (iHashCode3 + (kfiVar == null ? 0 : kfiVar.hashCode())) * 31;
        oxh oxhVar = this.i;
        int iHashCode5 = (iHashCode4 + (oxhVar == null ? 0 : oxhVar.hashCode())) * 31;
        ysh yshVar = this.j;
        int iHashCode6 = (iHashCode5 + (yshVar == null ? 0 : yshVar.hashCode())) * 31;
        y2i y2iVar = this.k;
        return iHashCode6 + (y2iVar != null ? y2iVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktLastActivities(all=" + this.a + ", movies=" + this.b + ", episodes=" + this.c + ", shows=" + this.d + ", seasons=" + this.e + ", comments=" + this.f + ", lists=" + this.g + ", watchlist=" + this.h + ", favorites=" + this.i + ", account=" + this.j + ", notes=" + this.k + ")";
    }
}
