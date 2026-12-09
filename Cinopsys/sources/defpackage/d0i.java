package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d0i {
    public static final c0i Companion = new c0i();
    public final Long a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final l1i f;
    public final hai g;
    public final p8i h;
    public final zwh i;
    public final h3i j;

    public /* synthetic */ d0i(int i, Long l, Long l2, String str, String str2, String str3, l1i l1iVar, hai haiVar, p8i p8iVar, zwh zwhVar, h3i h3iVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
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
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l1iVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = haiVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = p8iVar;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = zwhVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = h3iVar;
        }
    }

    public final zwh a() {
        return this.i;
    }

    public final Long b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final l1i d() {
        return this.f;
    }

    public final h3i e() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0i)) {
            return false;
        }
        d0i d0iVar = (d0i) obj;
        return e77.i(this.a, d0iVar.a) && e77.i(this.b, d0iVar.b) && e77.i(this.c, d0iVar.c) && e77.i(this.d, d0iVar.d) && e77.i(this.e, d0iVar.e) && e77.i(this.f, d0iVar.f) && e77.i(this.g, d0iVar.g) && e77.i(this.h, d0iVar.h) && e77.i(this.i, d0iVar.i) && e77.i(this.j, d0iVar.j);
    }

    public final Long f() {
        return this.a;
    }

    public final p8i g() {
        return this.h;
    }

    public final hai h() {
        return this.g;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        l1i l1iVar = this.f;
        int iHashCode6 = (iHashCode5 + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.g;
        int iHashCode7 = (iHashCode6 + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        p8i p8iVar = this.h;
        int iHashCode8 = (iHashCode7 + (p8iVar == null ? 0 : p8iVar.hashCode())) * 31;
        zwh zwhVar = this.i;
        int iHashCode9 = (iHashCode8 + (zwhVar == null ? 0 : zwhVar.hashCode())) * 31;
        h3i h3iVar = this.j;
        return iHashCode9 + (h3iVar != null ? h3iVar.hashCode() : 0);
    }

    public final String i() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraktListItem(rank=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", listedAt=");
        tb2.A(sb, this.c, ", notes=", this.d, ", type=");
        sb.append(this.e);
        sb.append(", movie=");
        sb.append(this.f);
        sb.append(", show=");
        sb.append(this.g);
        sb.append(", season=");
        sb.append(this.h);
        sb.append(", episode=");
        sb.append(this.i);
        sb.append(", person=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
