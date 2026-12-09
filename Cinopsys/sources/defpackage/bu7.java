package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bu7 extends pzi {
    public final ixb b;
    public final String c;
    public final ef8 d = new ef8("LikedListsVM");
    public final n5g e;
    public final oyc f;
    public int g;
    public p4g h;

    public bu7(tt7 tt7Var, ixb ixbVar) {
        this.b = ixbVar;
        this.c = tt7Var.a;
        n5g n5gVarA = o5g.a(new xt7(dvf.t, true, false, true, false, false, false));
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
        this.g = 1;
        e(true);
    }

    public final void e(boolean z) {
        p4g p4gVar = this.h;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.h = i53.A(e9e.r(this), null, null, new au7(z, this, null), 3);
    }
}
