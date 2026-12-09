package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sje implements uc2 {
    public static final rje Companion = new rje();
    public final wne a;
    public final boolean b;
    public final String c;
    public final String d;

    public /* synthetic */ sje(int i, wne wneVar, boolean z, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = wneVar;
        }
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sje)) {
            return false;
        }
        sje sjeVar = (sje) obj;
        return e77.i(this.a, sjeVar.a) && this.b == sjeVar.b && e77.i(this.c, sjeVar.c) && e77.i(this.d, sjeVar.d);
    }

    public final int hashCode() {
        wne wneVar = this.a;
        int iD = tb2.d((wneVar == null ? 0 : wneVar.hashCode()) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareCardKey(title=");
        sb.append(this.a);
        sb.append(", systemDark=");
        sb.append(this.b);
        sb.append(", appIcon=");
        return cg5.r(sb, this.c, ", link=", this.d, ")");
    }

    public sje(wne wneVar, boolean z, String str, String str2) {
        this.a = wneVar;
        this.b = z;
        this.c = str;
        this.d = str2;
    }
}
