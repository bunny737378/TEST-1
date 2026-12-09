package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f2i {
    public static final e2i Companion = new e2i();
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final l1i h;

    public /* synthetic */ f2i(int i, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, l1i l1iVar) {
        if (128 != (i & 128)) {
            n7b.c0(i, 128, d2i.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num6;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num7;
        }
        this.h = l1iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2i)) {
            return false;
        }
        f2i f2iVar = (f2i) obj;
        return e77.i(this.a, f2iVar.a) && e77.i(this.b, f2iVar.b) && e77.i(this.c, f2iVar.c) && e77.i(this.d, f2iVar.d) && e77.i(this.e, f2iVar.e) && e77.i(this.f, f2iVar.f) && e77.i(this.g, f2iVar.g) && e77.i(this.h, f2iVar.h);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.d;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.e;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.g;
        return this.h.hashCode() + ((iHashCode6 + (num7 != null ? num7.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("TraktMovieResponse(watchers=", this.a, ", userCount=", this.b, ", watcherCount=");
        fk2.y(sbM, this.c, ", playCount=", this.d, ", collectedCount=");
        fk2.y(sbM, this.e, ", listCount=", this.f, ", revenue=");
        sbM.append(this.g);
        sbM.append(", movie=");
        sbM.append(this.h);
        sbM.append(")");
        return sbM.toString();
    }
}
