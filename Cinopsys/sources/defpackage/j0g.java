package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j0g {
    public final i0g a;
    public final tdb b;
    public final deb c;
    public final tdb d;
    public final String e;
    public final String f;
    public final boolean g;
    public final String h;
    public final boolean i;

    public j0g(i0g i0gVar, tdb tdbVar, deb debVar, tdb tdbVar2, String str, String str2, boolean z, String str3, boolean z2) {
        tdbVar.getClass();
        debVar.getClass();
        this.a = i0gVar;
        this.b = tdbVar;
        this.c = debVar;
        this.d = tdbVar2;
        this.e = str;
        this.f = str2;
        this.g = z;
        this.h = str3;
        this.i = z2;
    }

    public static j0g a(j0g j0gVar, i0g i0gVar, tdb tdbVar, deb debVar, tdb tdbVar2, String str, String str2, boolean z, String str3, boolean z2, int i) {
        if ((i & 1) != 0) {
            i0gVar = j0gVar.a;
        }
        i0g i0gVar2 = i0gVar;
        if ((i & 2) != 0) {
            tdbVar = j0gVar.b;
        }
        tdb tdbVar3 = tdbVar;
        if ((i & 4) != 0) {
            debVar = j0gVar.c;
        }
        deb debVar2 = debVar;
        if ((i & 8) != 0) {
            tdbVar2 = j0gVar.d;
        }
        tdb tdbVar4 = tdbVar2;
        if ((i & 16) != 0) {
            str = j0gVar.e;
        }
        String str4 = str;
        String str5 = (i & 32) != 0 ? j0gVar.f : str2;
        boolean z3 = (i & 64) != 0 ? j0gVar.g : z;
        String str6 = (i & 128) != 0 ? j0gVar.h : str3;
        boolean z4 = (i & 256) != 0 ? j0gVar.i : z2;
        j0gVar.getClass();
        i0gVar2.getClass();
        tdbVar3.getClass();
        debVar2.getClass();
        tdbVar4.getClass();
        str5.getClass();
        return new j0g(i0gVar2, tdbVar3, debVar2, tdbVar4, str4, str5, z3, str6, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0g)) {
            return false;
        }
        j0g j0gVar = (j0g) obj;
        return this.a == j0gVar.a && e77.i(this.b, j0gVar.b) && e77.i(this.c, j0gVar.c) && this.d.equals(j0gVar.d) && e77.i(this.e, j0gVar.e) && this.f.equals(j0gVar.f) && this.g == j0gVar.g && e77.i(this.h, j0gVar.h) && this.i == j0gVar.i;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ee6.f(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31;
        String str = this.e;
        int iD = tb2.d(bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31, this.g);
        String str2 = this.h;
        return Boolean.hashCode(this.i) + ((iD + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SocialListUiState(activeTab=");
        sb.append(this.a);
        sb.append(", tabStates=");
        sb.append(this.b);
        sb.append(", followingSlugs=");
        sb.append(this.c);
        sb.append(", transientFollowStatuses=");
        sb.append(this.d);
        sb.append(", actionError=");
        tb2.A(sb, this.e, ", userSlug=", this.f, ", isLoggedIn=");
        bjb.A(", currentUserSlug=", this.h, ", canRemoveFollower=", sb, this.g);
        return lra.r(sb, this.i, ")");
    }
}
