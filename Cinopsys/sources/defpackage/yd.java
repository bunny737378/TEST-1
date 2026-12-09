package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yd {
    public final uc a;
    public final jw6 b;
    public final String c;
    public final et5 d;
    public final et5 e;
    public final List f;
    public final boolean g;
    public final String h;
    public final boolean i;
    public final Integer j;

    public yd(uc ucVar, jw6 jw6Var, String str, et5 et5Var, et5 et5Var2, List list, boolean z, String str2, boolean z2, Integer num, int i) {
        ucVar = (i & 1) != 0 ? null : ucVar;
        et5Var2 = (i & 16) != 0 ? null : et5Var2;
        list = (i & 32) != 0 ? bn1.N(str) : list;
        z = (i & 64) != 0 ? false : z;
        str2 = (i & 128) != 0 ? null : str2;
        z2 = (i & 512) != 0 ? true : z2;
        num = (i & 1024) != 0 ? null : num;
        jw6Var.getClass();
        str.getClass();
        et5Var.getClass();
        this.a = ucVar;
        this.b = jw6Var;
        this.c = str;
        this.d = et5Var;
        this.e = et5Var2;
        this.f = list;
        this.g = z;
        this.h = str2;
        this.i = z2;
        this.j = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd)) {
            return false;
        }
        yd ydVar = (yd) obj;
        return this.a == ydVar.a && e77.i(this.b, ydVar.b) && e77.i(this.c, ydVar.c) && e77.i(this.d, ydVar.d) && e77.i(this.e, ydVar.e) && this.f.equals(ydVar.f) && this.g == ydVar.g && e77.i(this.h, ydVar.h) && this.i == ydVar.i && e77.i(this.j, ydVar.j);
    }

    public final int hashCode() {
        uc ucVar = this.a;
        int iC = fk2.c(bjb.e((this.b.hashCode() + ((ucVar == null ? 0 : ucVar.hashCode()) * 31)) * 31, 31, this.c), 31, this.d);
        et5 et5Var = this.e;
        int iD = tb2.d(bjb.f((iC + (et5Var == null ? 0 : et5Var.hashCode())) * 31, 31, this.f), 31, this.g);
        String str = this.h;
        int iD2 = tb2.d((((iD + (str == null ? 0 : str.hashCode())) * 31) + 1237) * 31, 31, this.i);
        Integer num = this.j;
        return iD2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionItem(id=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", label=");
        sb.append(this.c);
        sb.append(", onClick=");
        sb.append(this.d);
        sb.append(", onLongClick=");
        sb.append(this.e);
        sb.append(", labelVariants=");
        sb.append(this.f);
        sb.append(", isActive=");
        bjb.A(", activeText=", this.h, ", isLoading=false, enabled=", sb, this.g);
        sb.append(this.i);
        sb.append(", badgeCount=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
