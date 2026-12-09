package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wad {
    public final gce a;
    public final tge b;
    public final String c;
    public final String d;
    public final List e;
    public final String f;

    public wad(gce gceVar, tge tgeVar, String str, String str2, List list, String str3) {
        gceVar.getClass();
        tgeVar.getClass();
        this.a = gceVar;
        this.b = tgeVar;
        this.c = str;
        this.d = str2;
        this.e = list;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wad)) {
            return false;
        }
        wad wadVar = (wad) obj;
        return this.a == wadVar.a && this.b == wadVar.b && this.c.equals(wadVar.c) && e77.i(this.d, wadVar.d) && this.e.equals(wadVar.e) && e77.i(this.f, wadVar.f);
    }

    public final int hashCode() {
        int iE = bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        int iF = bjb.f((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        String str2 = this.f;
        return iF + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolvedSetting(id=");
        sb.append(this.a);
        sb.append(", screenId=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", description=", this.d, ", keywords=");
        sb.append(this.e);
        sb.append(", section=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
