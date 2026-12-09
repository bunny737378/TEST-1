package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lb6 {
    public final ArrayList a;
    public final ArrayList b;
    public final Integer c;
    public final Integer d;
    public final float e;
    public final gdg f;
    public final gdg g;
    public final long h;
    public final long i;

    public lb6(ArrayList arrayList, ArrayList arrayList2, Integer num, Integer num2, float f, gdg gdgVar, gdg gdgVar2, long j, long j2) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = num;
        this.d = num2;
        this.e = f;
        this.f = gdgVar;
        this.g = gdgVar2;
        this.h = j;
        this.i = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lb6)) {
            return false;
        }
        lb6 lb6Var = (lb6) obj;
        return this.a.equals(lb6Var.a) && this.b.equals(lb6Var.b) && e77.i(this.c, lb6Var.c) && e77.i(this.d, lb6Var.d) && Float.compare(this.e, lb6Var.e) == 0 && this.f.equals(lb6Var.f) && this.g.equals(lb6Var.g) && ili.a(this.h, lb6Var.h) && ili.a(this.i, lb6Var.i);
    }

    public final int hashCode() {
        int iG = ee6.g(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        int iHashCode = (iG + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return Long.hashCode(this.i) + bjb.d((this.g.hashCode() + ((this.f.hashCode() + fk2.b(this.e, (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31)) * 31)) * 31, 31, this.h);
    }

    public final String toString() {
        String strI = wl2.i(this.h);
        String strI2 = wl2.i(this.i);
        StringBuilder sb = new StringBuilder("HeatPaint(fills=");
        sb.append(this.a);
        sb.append(", numbers=");
        sb.append(this.b);
        sb.append(", ringIndex=");
        fk2.y(sb, this.c, ", peakIndex=", this.d, ", corner=");
        sb.append(this.e);
        sb.append(", outline=");
        sb.append(this.f);
        sb.append(", ring=");
        sb.append(this.g);
        sb.append(", track=");
        sb.append(strI);
        sb.append(", ink=");
        return tb2.q(sb, strI2, ")");
    }
}
