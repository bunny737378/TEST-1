package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gxd {
    public final ff9 a;
    public final lxc b;
    public final w6j c;
    public final vd6 d;
    public final kfa e;
    public final k65 f;
    public final nma g;
    public final jlb h;

    public gxd(ff9 ff9Var, lxc lxcVar, w6j w6jVar, vd6 vd6Var, kfa kfaVar, k65 k65Var, nma nmaVar, jlb jlbVar) {
        this.a = ff9Var;
        this.b = lxcVar;
        this.c = w6jVar;
        this.d = vd6Var;
        this.e = kfaVar;
        this.f = k65Var;
        this.g = nmaVar;
        this.h = jlbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gxd)) {
            return false;
        }
        gxd gxdVar = (gxd) obj;
        return this.a == gxdVar.a && this.b == gxdVar.b && this.c == gxdVar.c && this.d == gxdVar.d && this.e == gxdVar.e && this.f == gxdVar.f && this.g == gxdVar.g && this.h == gxdVar.h;
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SeasonDetailRepositories(mediaMetadataRepository=" + this.a + ", ratingsRepository=" + this.b + ", watchedStatusRepository=" + this.c + ", hiddenItemsRepository=" + this.d + ", noteRepository=" + this.e + ", favouritesRepository=" + this.f + ", customListRepository=" + this.g + ", plexRepository=" + this.h + ")";
    }
}
