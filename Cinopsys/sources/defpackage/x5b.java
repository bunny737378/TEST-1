package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class x5b implements c5b {
    public static final w5b Companion = new w5b();
    public final Boolean a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final cbh e;
    public final xsf f;
    public final l1b g;
    public final l1b h;

    public /* synthetic */ x5b(int i, Boolean bool, Integer num, Integer num2, Integer num3, cbh cbhVar, xsf xsfVar, l1b l1bVar, l1b l1bVar2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = cbhVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = xsfVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l1bVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = l1bVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5b)) {
            return false;
        }
        x5b x5bVar = (x5b) obj;
        return e77.i(this.a, x5bVar.a) && e77.i(this.b, x5bVar.b) && e77.i(this.c, x5bVar.c) && e77.i(this.d, x5bVar.d) && this.e == x5bVar.e && e77.i(this.f, x5bVar.f) && e77.i(this.g, x5bVar.g) && e77.i(this.h, x5bVar.h);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        cbh cbhVar = this.e;
        int iHashCode5 = (iHashCode4 + (cbhVar == null ? 0 : cbhVar.hashCode())) * 31;
        xsf xsfVar = this.f;
        int iHashCode6 = (iHashCode5 + (xsfVar == null ? 0 : xsfVar.hashCode())) * 31;
        l1b l1bVar = this.g;
        int iHashCode7 = (iHashCode6 + (l1bVar == null ? 0 : l1bVar.hashCode())) * 31;
        l1b l1bVar2 = this.h;
        return iHashCode7 + (l1bVar2 != null ? l1bVar2.hashCode() : 0);
    }

    public final String toString() {
        return "PartialTimelineComponent(visible=" + this.a + ", itemSpacing=" + this.b + ", textSpacing=" + this.c + ", columnGutter=" + this.d + ", iconAlignment=" + this.e + ", size=" + this.f + ", padding=" + this.g + ", margin=" + this.h + ')';
    }
}
