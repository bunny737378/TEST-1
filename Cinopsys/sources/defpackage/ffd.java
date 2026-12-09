package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ffd {
    public static final ffd i = new ffd(null, 255);
    public final f2g a;
    public final f2g b;
    public final f2g c;
    public final f2g d;
    public final f2g e;
    public final f2g f;
    public final f2g g;
    public final a5h h;

    public ffd(f2g f2gVar, f2g f2gVar2, f2g f2gVar3, f2g f2gVar4, f2g f2gVar5, f2g f2gVar6, f2g f2gVar7, a5h a5hVar) {
        this.a = f2gVar;
        this.b = f2gVar2;
        this.c = f2gVar3;
        this.d = f2gVar4;
        this.e = f2gVar5;
        this.f = f2gVar6;
        this.g = f2gVar7;
        this.h = a5hVar;
    }

    public final ffd a() {
        f2g f2gVar = this.a;
        if (f2gVar == null) {
            ved vedVar = ved.d;
            f2gVar = ved.e;
        }
        f2g f2gVar2 = this.b;
        if (f2gVar2 == null) {
            xed xedVar = xed.d;
            f2gVar2 = xed.e;
        }
        f2g f2gVar3 = this.c;
        if (f2gVar3 == null) {
            cfd cfdVar = cfd.d;
            f2gVar3 = cfd.e;
        }
        f2g f2gVar4 = this.d;
        if (f2gVar4 == null) {
            zed zedVar = zed.d;
            f2gVar4 = zed.e;
        }
        f2g f2gVar5 = this.e;
        if (f2gVar5 == null) {
            afd afdVar = afd.d;
            f2gVar5 = afd.e;
        }
        f2g f2gVar6 = this.f;
        if (f2gVar6 == null) {
            bfd bfdVar = bfd.d;
            f2gVar6 = bfd.e;
        }
        f2g f2gVar7 = this.g;
        if (f2gVar7 == null) {
            wed wedVar = wed.d;
            f2gVar7 = wed.e;
        }
        a5h a5hVar = this.h;
        if (a5hVar == null) {
            a5h a5hVar2 = yed.e;
            a5hVar = yed.e;
        }
        return new ffd(f2gVar, f2gVar2, f2gVar3, f2gVar4, f2gVar5, f2gVar6, f2gVar7, a5hVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffd)) {
            return false;
        }
        ffd ffdVar = (ffd) obj;
        return e77.i(this.a, ffdVar.a) && e77.i(this.b, ffdVar.b) && e77.i(this.c, ffdVar.c) && e77.i(this.d, ffdVar.d) && e77.i(this.e, ffdVar.e) && e77.i(this.f, ffdVar.f) && e77.i(this.g, ffdVar.g) && e77.i(this.h, ffdVar.h);
    }

    public final int hashCode() {
        f2g f2gVar = this.a;
        int iHashCode = (f2gVar != null ? f2gVar.hashCode() : 0) * 31;
        f2g f2gVar2 = this.b;
        int iHashCode2 = (iHashCode + (f2gVar2 != null ? f2gVar2.hashCode() : 0)) * 31;
        f2g f2gVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (f2gVar3 != null ? f2gVar3.hashCode() : 0)) * 31;
        f2g f2gVar4 = this.d;
        int iHashCode4 = (iHashCode3 + (f2gVar4 != null ? f2gVar4.hashCode() : 0)) * 31;
        f2g f2gVar5 = this.e;
        int iHashCode5 = (iHashCode4 + (f2gVar5 != null ? f2gVar5.hashCode() : 0)) * 31;
        f2g f2gVar6 = this.f;
        int iHashCode6 = (iHashCode5 + (f2gVar6 != null ? f2gVar6.hashCode() : 0)) * 31;
        f2g f2gVar7 = this.g;
        int iHashCode7 = (iHashCode6 + (f2gVar7 != null ? f2gVar7.hashCode() : 0)) * 31;
        a5h a5hVar = this.h;
        return iHashCode7 + (a5hVar != null ? a5hVar.hashCode() : 0);
    }

    public final String toString() {
        return "RichTextStringStyle(boldStyle=" + this.a + ", italicStyle=" + this.b + ", underlineStyle=" + this.c + ", strikethroughStyle=" + this.d + ", subscriptStyle=" + this.e + ", superscriptStyle=" + this.f + ", codeStyle=" + this.g + ", linkStyle=" + this.h + ")";
    }

    public /* synthetic */ ffd(a5h a5hVar, int i2) {
        this(null, null, null, null, null, null, null, (i2 & 128) != 0 ? null : a5hVar);
    }
}
