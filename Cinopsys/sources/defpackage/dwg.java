package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dwg {
    public static final cwg Companion = new cwg();
    public static final zj7[] g;
    public final th9 a;
    public final a1a b;
    public final i1f c;
    public final String d;
    public final Integer e;
    public final Integer f;

    static {
        w9e w9eVar = new w9e((byte) 18);
        ip7 ip7Var = ip7.t;
        g = new zj7[]{e77.H(ip7Var, w9eVar), e77.H(ip7Var, new w9e((byte) 19)), e77.H(ip7Var, new w9e((byte) 20)), null, null, null};
    }

    public /* synthetic */ dwg(int i, th9 th9Var, a1a a1aVar, i1f i1fVar, String str, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = th9Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = a1aVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = i1fVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dwg)) {
            return false;
        }
        dwg dwgVar = (dwg) obj;
        return this.a == dwgVar.a && this.b == dwgVar.b && this.c == dwgVar.c && e77.i(this.d, dwgVar.d) && e77.i(this.e, dwgVar.e) && e77.i(this.f, dwgVar.f);
    }

    public final int hashCode() {
        th9 th9Var = this.a;
        int iHashCode = (th9Var == null ? 0 : th9Var.hashCode()) * 31;
        a1a a1aVar = this.b;
        int iHashCode2 = (iHashCode + (a1aVar == null ? 0 : a1aVar.hashCode())) * 31;
        i1f i1fVar = this.c;
        int iHashCode3 = (iHashCode2 + (i1fVar == null ? 0 : i1fVar.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabLaunchArgs(media=");
        sb.append(this.a);
        sb.append(", movieSubTab=");
        sb.append(this.b);
        sb.append(", showSubTab=");
        sb.append(this.c);
        sb.append(", expandShowBackendId=");
        sb.append(this.d);
        sb.append(", expandSeasonNumber=");
        return fk2.o(sb, this.e, ", expandEpisodeNumber=", this.f, ")");
    }

    public dwg(th9 th9Var, a1a a1aVar, i1f i1fVar, String str, Integer num, Integer num2) {
        this.a = th9Var;
        this.b = a1aVar;
        this.c = i1fVar;
        this.d = str;
        this.e = num;
        this.f = num2;
    }

    public /* synthetic */ dwg(th9 th9Var) {
        this(th9Var, null, null, null, null, null);
    }
}
