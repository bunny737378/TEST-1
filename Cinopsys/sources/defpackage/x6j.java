package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class x6j {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;

    public x6j(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
        this.d = arrayList4;
        this.e = arrayList5;
        this.f = arrayList6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6j)) {
            return false;
        }
        x6j x6jVar = (x6j) obj;
        return this.a.equals(x6jVar.a) && this.b.equals(x6jVar.b) && this.c.equals(x6jVar.c) && this.d.equals(x6jVar.d) && this.e.equals(x6jVar.e) && this.f.equals(x6jVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ee6.g(this.e, ee6.g(this.d, ee6.g(this.c, ee6.g(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "WatchingPatterns(hourly=" + this.a + ", dayOfWeek=" + this.b + ", movieHourly=" + this.c + ", movieDayOfWeek=" + this.d + ", showHourly=" + this.e + ", showDayOfWeek=" + this.f + ")";
    }
}
