package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iwa {
    public final int a;
    public final int b;
    public final int c;
    public final ybb d;
    public final ybb e;
    public final int f;
    public final mx6 g;

    public iwa(int i, int i2, int i3, ybb ybbVar, ybb ybbVar2, int i4, mx6 mx6Var) {
        mx6Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = ybbVar;
        this.e = ybbVar2;
        this.f = i4;
        this.g = mx6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwa)) {
            return false;
        }
        iwa iwaVar = (iwa) obj;
        return this.a == iwaVar.a && this.b == iwaVar.b && this.c == iwaVar.c && this.d.equals(iwaVar.d) && this.e.equals(iwaVar.e) && this.f == iwaVar.f && e77.i(this.g, iwaVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + bjb.b(this.f, (this.e.hashCode() + ((this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "OverviewStats(totalMinutes=", ", movieMinutes=", ", tvMinutes=");
        sbS.append(this.c);
        sbS.append(", month=");
        sbS.append(this.d);
        sbS.append(", year=");
        sbS.append(this.e);
        sbS.append(", activeDays=");
        sbS.append(this.f);
        sbS.append(", calendar=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
