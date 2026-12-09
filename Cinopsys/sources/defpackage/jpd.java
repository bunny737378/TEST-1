package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jpd {
    public final ea8 a;
    public final kpd b;
    public final mx6 c;
    public final mx6 d;

    public jpd(ea8 ea8Var, kpd kpdVar, mx6 mx6Var, mx6 mx6Var2) {
        mx6Var.getClass();
        mx6Var2.getClass();
        this.a = ea8Var;
        this.b = kpdVar;
        this.c = mx6Var;
        this.d = mx6Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jpd)) {
            return false;
        }
        jpd jpdVar = (jpd) obj;
        return this.a.equals(jpdVar.a) && this.b.equals(jpdVar.b) && e77.i(this.c, jpdVar.c) && e77.i(this.d, jpdVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fk2.d(this.c, (this.b.hashCode() + (this.a.q.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "ScreenTimeData(rangeStart=" + this.a + ", stats=" + this.b + ", dailyMinutes=" + this.c + ", peakHours=" + this.d + ")";
    }
}
