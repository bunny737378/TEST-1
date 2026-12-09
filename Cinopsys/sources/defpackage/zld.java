package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zld extends cmd {
    public final hai a;
    public final ixh b;
    public final String c;

    public zld(hai haiVar, ixh ixhVar, String str) {
        haiVar.getClass();
        ixhVar.getClass();
        this.a = haiVar;
        this.b = ixhVar;
        this.c = str;
    }

    @Override // defpackage.cmd
    public final String a() {
        int i = this.a.c.a;
        ixh ixhVar = this.b;
        int i2 = ixhVar.a;
        int i3 = ixhVar.b;
        String str = this.c;
        if (str == null) {
            str = "";
        }
        StringBuilder sbS = cg5.s(i, i2, "e_", "_", "_");
        sbS.append(i3);
        sbS.append("_");
        sbS.append(str);
        return sbS.toString();
    }

    public final hai b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zld)) {
            return false;
        }
        zld zldVar = (zld) obj;
        return e77.i(this.a, zldVar.a) && e77.i(this.b, zldVar.b) && e77.i(this.c, zldVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CalendarEpisode(show=");
        sb.append(this.a);
        sb.append(", episode=");
        sb.append(this.b);
        sb.append(", firstAired=");
        return tb2.q(sb, this.c, ")");
    }
}
