package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i02 {
    public static final c02 Companion = new c02();
    public final h02 a;
    public final Integer b;
    public final l1b c;
    public final l1b d;
    public final bn2 e;
    public final eje f;
    public final dl1 g;
    public final vie h;
    public final f02 i;
    public final f02 j;

    public /* synthetic */ i02(int i, h02 h02Var, Integer num, l1b l1bVar, l1b l1bVar2, bn2 bn2Var, eje ejeVar, dl1 dl1Var, vie vieVar, f02 f02Var, f02 f02Var2) {
        if (769 != (i & 769)) {
            n7b.c0(i, 769, b02.a.e());
            throw null;
        }
        this.a = h02Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        int i2 = i & 4;
        l1b l1bVar3 = l1b.e;
        if (i2 == 0) {
            l1b.Companion.getClass();
            this.c = l1bVar3;
        } else {
            this.c = l1bVar;
        }
        if ((i & 8) == 0) {
            l1b.Companion.getClass();
            this.d = l1bVar3;
        } else {
            this.d = l1bVar2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = bn2Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = ejeVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = dl1Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = vieVar;
        }
        this.i = f02Var;
        this.j = f02Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i02)) {
            return false;
        }
        i02 i02Var = (i02) obj;
        return this.a == i02Var.a && e77.i(this.b, i02Var.b) && e77.i(this.c, i02Var.c) && e77.i(this.d, i02Var.d) && e77.i(this.e, i02Var.e) && e77.i(this.f, i02Var.f) && e77.i(this.g, i02Var.g) && e77.i(this.h, i02Var.h) && e77.i(this.i, i02Var.i) && e77.i(this.j, i02Var.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31;
        bn2 bn2Var = this.e;
        int iHashCode3 = (iHashCode2 + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        eje ejeVar = this.f;
        int iHashCode4 = (iHashCode3 + (ejeVar == null ? 0 : ejeVar.hashCode())) * 31;
        dl1 dl1Var = this.g;
        int iHashCode5 = (iHashCode4 + (dl1Var == null ? 0 : dl1Var.hashCode())) * 31;
        vie vieVar = this.h;
        return this.j.hashCode() + ((this.i.hashCode() + ((iHashCode5 + (vieVar != null ? vieVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "PageControl(position=" + this.a + ", spacing=" + this.b + ", padding=" + this.c + ", margin=" + this.d + ", backgroundColor=" + this.e + ", shape=" + this.f + ", border=" + this.g + ", shadow=" + this.h + ", active=" + this.i + ", default=" + this.j + ')';
    }
}
