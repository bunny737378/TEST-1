package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wu1 {
    public final t4h a;

    public wu1(t4h t4hVar) {
        this.a = t4hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu1)) {
            return false;
        }
        t4h t4hVar = this.a;
        b40 b40Var = t4hVar.a;
        t4h t4hVar2 = ((wu1) obj).a;
        return e77.i(b40Var, t4hVar2.a) && t4hVar.b.d(t4hVar2.b) && e77.i(t4hVar.c, t4hVar2.c) && t4hVar.d == t4hVar2.d && t4hVar.e == t4hVar2.e && t4hVar.f == t4hVar2.f && e77.i(t4hVar.g, t4hVar2.g) && t4hVar.h == t4hVar2.h && t4hVar.i == t4hVar2.i && e77.i(t4hVar.j, t4hVar2.j) && g63.b(t4hVar.k, t4hVar2.k);
    }

    public final int hashCode() {
        t4h t4hVar = this.a;
        int iHashCode = t4hVar.a.hashCode() * 31;
        t5h t5hVar = t4hVar.b;
        f2g f2gVar = t5hVar.a;
        int iHashCode2 = Long.hashCode(f2gVar.c) * 31;
        po5 po5Var = f2gVar.d;
        int i = (iHashCode2 + (po5Var != null ? po5Var.q : 0)) * 31;
        fo5 fo5Var = f2gVar.e;
        int iHashCode3 = (i + (fo5Var != null ? Integer.hashCode(fo5Var.a) : 0)) * 31;
        io5 io5Var = f2gVar.f;
        int iHashCode4 = (iHashCode3 + (io5Var != null ? Integer.hashCode(io5Var.a) : 0)) * 31;
        gn5 gn5Var = f2gVar.g;
        int iHashCode5 = (iHashCode4 + (gn5Var != null ? gn5Var.hashCode() : 0)) * 31;
        String str = f2gVar.h;
        int iD = bjb.d((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, f2gVar.i);
        ge1 ge1Var = f2gVar.j;
        int iHashCode6 = (iD + (ge1Var != null ? Float.hashCode(ge1Var.a) : 0)) * 31;
        f4h f4hVar = f2gVar.k;
        int iHashCode7 = (iHashCode6 + (f4hVar != null ? f4hVar.hashCode() : 0)) * 31;
        pd8 pd8Var = f2gVar.l;
        int iD2 = bjb.d((iHashCode7 + (pd8Var != null ? pd8Var.q.hashCode() : 0)) * 31, 31, f2gVar.m);
        dkb dkbVar = f2gVar.p;
        int iHashCode8 = (t5hVar.b.hashCode() + ((iD2 + (dkbVar != null ? dkbVar.hashCode() : 0)) * 31)) * 31;
        kkb kkbVar = t5hVar.c;
        return Long.hashCode(t4hVar.k) + bjb.f((t4hVar.i.hashCode() + ((t4hVar.h.hashCode() + ((t4hVar.g.hashCode() + bjb.b(t4hVar.f, tb2.d((bjb.f((iHashCode8 + (kkbVar != null ? kkbVar.hashCode() : 0) + iHashCode) * 31, 31, t4hVar.c) + t4hVar.d) * 31, 31, t4hVar.e), 31)) * 31)) * 31)) * 31, 31, t4hVar.j.q);
    }
}
