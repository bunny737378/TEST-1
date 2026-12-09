package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sbi {
    public static final rbi Companion = new rbi();
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final hai g;

    public /* synthetic */ sbi(int i, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, hai haiVar) {
        if (64 != (i & 64)) {
            n7b.c0(i, 64, qbi.a.e());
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
        this.g = haiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sbi)) {
            return false;
        }
        sbi sbiVar = (sbi) obj;
        return e77.i(this.a, sbiVar.a) && e77.i(this.b, sbiVar.b) && e77.i(this.c, sbiVar.c) && e77.i(this.d, sbiVar.d) && e77.i(this.e, sbiVar.e) && e77.i(this.f, sbiVar.f) && e77.i(this.g, sbiVar.g);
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
        return this.g.hashCode() + ((iHashCode5 + (num6 != null ? num6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("TraktShowResponse(watchers=", this.a, ", userCount=", this.b, ", watcherCount=");
        fk2.y(sbM, this.c, ", playCount=", this.d, ", collectedCount=");
        fk2.y(sbM, this.e, ", listCount=", this.f, ", show=");
        sbM.append(this.g);
        sbM.append(")");
        return sbM.toString();
    }
}
