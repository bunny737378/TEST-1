package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class af7<T> {
    public static final ze7 Companion = new ze7();
    public final boolean a;
    public final Object b;
    public final String c;

    static {
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.klipy.KlipyResponse", null, 3);
        zlbVar.l("result", true);
        zlbVar.l("data", true);
        zlbVar.l("message", true);
    }

    public /* synthetic */ af7(int i, Object obj, String str, boolean z) {
        this.a = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = obj;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af7)) {
            return false;
        }
        af7 af7Var = (af7) obj;
        return this.a == af7Var.a && e77.i(this.b, af7Var.b) && e77.i(this.c, af7Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Object obj = this.b;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KlipyResponse(result=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", message=");
        return tb2.q(sb, this.c, ")");
    }
}
