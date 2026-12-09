package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a5h {
    public final f2g a;
    public final f2g b;
    public final f2g c;
    public final f2g d;

    public a5h(f2g f2gVar, f2g f2gVar2, f2g f2gVar3, f2g f2gVar4) {
        this.a = f2gVar;
        this.b = f2gVar2;
        this.c = f2gVar3;
        this.d = f2gVar4;
    }

    public final f2g a() {
        return this.b;
    }

    public final f2g b() {
        return this.c;
    }

    public final f2g c() {
        return this.d;
    }

    public final f2g d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a5h)) {
            return false;
        }
        a5h a5hVar = (a5h) obj;
        return e77.i(this.a, a5hVar.a) && e77.i(this.b, a5hVar.b) && e77.i(this.c, a5hVar.c) && e77.i(this.d, a5hVar.d);
    }

    public final int hashCode() {
        f2g f2gVar = this.a;
        int iHashCode = (f2gVar != null ? f2gVar.hashCode() : 0) * 31;
        f2g f2gVar2 = this.b;
        int iHashCode2 = (iHashCode + (f2gVar2 != null ? f2gVar2.hashCode() : 0)) * 31;
        f2g f2gVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (f2gVar3 != null ? f2gVar3.hashCode() : 0)) * 31;
        f2g f2gVar4 = this.d;
        return iHashCode3 + (f2gVar4 != null ? f2gVar4.hashCode() : 0);
    }

    public /* synthetic */ a5h(f2g f2gVar, f2g f2gVar2, int i) {
        this(f2gVar, null, (i & 4) != 0 ? null : f2gVar2, null);
    }
}
