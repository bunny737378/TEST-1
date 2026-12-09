package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class y8b {
    public static final x8b Companion = new x8b();
    public final e8b a;
    public final e8b b;
    public final e8b c;
    public final e8b d;
    public final e8b e;
    public final e8b f;
    public final e8b g;
    public final e8b h;
    public final e8b i;
    public final e8b j;
    public final e8b k;
    public final e8b l;
    public final e8b m;
    public final e8b n;
    public final e8b o;

    public /* synthetic */ y8b(int i, e8b e8bVar, e8b e8bVar2, e8b e8bVar3, e8b e8bVar4, e8b e8bVar5, e8b e8bVar6, e8b e8bVar7, e8b e8bVar8, e8b e8bVar9, e8b e8bVar10, e8b e8bVar11, e8b e8bVar12, e8b e8bVar13, e8b e8bVar14, e8b e8bVar15) {
        if (51 != (i & 51)) {
            n7b.c0(i, 51, w8b.a.e());
            throw null;
        }
        this.a = e8bVar;
        this.b = e8bVar2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = e8bVar3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = e8bVar4;
        }
        this.e = e8bVar5;
        this.f = e8bVar6;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = e8bVar7;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = e8bVar8;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = e8bVar9;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = e8bVar10;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = e8bVar11;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = e8bVar12;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = e8bVar13;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = e8bVar14;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = e8bVar15;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y8b)) {
            return false;
        }
        y8b y8bVar = (y8b) obj;
        return e77.i(this.a, y8bVar.a) && e77.i(this.b, y8bVar.b) && e77.i(this.c, y8bVar.c) && e77.i(this.d, y8bVar.d) && e77.i(this.e, y8bVar.e) && e77.i(this.f, y8bVar.f) && e77.i(this.g, y8bVar.g) && e77.i(this.h, y8bVar.h) && e77.i(this.i, y8bVar.i) && e77.i(this.j, y8bVar.j) && e77.i(this.k, y8bVar.k) && e77.i(this.l, y8bVar.l) && e77.i(this.m, y8bVar.m) && e77.i(this.n, y8bVar.n) && e77.i(this.o, y8bVar.o);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        e8b e8bVar = this.c;
        int iHashCode2 = (iHashCode + (e8bVar == null ? 0 : e8bVar.hashCode())) * 31;
        e8b e8bVar2 = this.d;
        int iHashCode3 = (this.f.hashCode() + ((this.e.hashCode() + ((iHashCode2 + (e8bVar2 == null ? 0 : e8bVar2.hashCode())) * 31)) * 31)) * 31;
        e8b e8bVar3 = this.g;
        int iHashCode4 = (iHashCode3 + (e8bVar3 == null ? 0 : e8bVar3.hashCode())) * 31;
        e8b e8bVar4 = this.h;
        int iHashCode5 = (iHashCode4 + (e8bVar4 == null ? 0 : e8bVar4.hashCode())) * 31;
        e8b e8bVar5 = this.i;
        int iHashCode6 = (iHashCode5 + (e8bVar5 == null ? 0 : e8bVar5.hashCode())) * 31;
        e8b e8bVar6 = this.j;
        int iHashCode7 = (iHashCode6 + (e8bVar6 == null ? 0 : e8bVar6.hashCode())) * 31;
        e8b e8bVar7 = this.k;
        int iHashCode8 = (iHashCode7 + (e8bVar7 == null ? 0 : e8bVar7.hashCode())) * 31;
        e8b e8bVar8 = this.l;
        int iHashCode9 = (iHashCode8 + (e8bVar8 == null ? 0 : e8bVar8.hashCode())) * 31;
        e8b e8bVar9 = this.m;
        int iHashCode10 = (iHashCode9 + (e8bVar9 == null ? 0 : e8bVar9.hashCode())) * 31;
        e8b e8bVar10 = this.n;
        int iHashCode11 = (iHashCode10 + (e8bVar10 == null ? 0 : e8bVar10.hashCode())) * 31;
        e8b e8bVar11 = this.o;
        return iHashCode11 + (e8bVar11 != null ? e8bVar11.hashCode() : 0);
    }

    public final String toString() {
        return "Colors(background=" + this.a + ", text1=" + this.b + ", text2=" + this.c + ", text3=" + this.d + ", callToActionBackground=" + this.e + ", callToActionForeground=" + this.f + ", callToActionSecondaryBackground=" + this.g + ", accent1=" + this.h + ", accent2=" + this.i + ", accent3=" + this.j + ", closeButton=" + this.k + ", tierControlBackground=" + this.l + ", tierControlForeground=" + this.m + ", tierControlSelectedBackground=" + this.n + ", tierControlSelectedForeground=" + this.o + ')';
    }
}
