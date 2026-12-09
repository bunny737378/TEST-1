package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v2i {
    public static final u2i Companion = new u2i();
    public final ida a;
    public final String b;
    public final s2i c;
    public final l1i d;
    public final hai e;
    public final b9i f;
    public final ixh g;
    public final h3i h;

    public /* synthetic */ v2i(int i, ida idaVar, String str, s2i s2iVar, l1i l1iVar, hai haiVar, b9i b9iVar, ixh ixhVar, h3i h3iVar) {
        if (6 != (i & 6)) {
            n7b.c0(i, 6, t2i.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = idaVar;
        }
        this.b = str;
        this.c = s2iVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l1iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = haiVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = b9iVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = ixhVar;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = h3iVar;
        }
    }

    public final ixh a() {
        return this.g;
    }

    public final l1i b() {
        return this.d;
    }

    public final s2i c() {
        return this.c;
    }

    public final h3i d() {
        return this.h;
    }

    public final b9i e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2i)) {
            return false;
        }
        v2i v2iVar = (v2i) obj;
        return e77.i(this.a, v2iVar.a) && e77.i(this.b, v2iVar.b) && e77.i(this.c, v2iVar.c) && e77.i(this.d, v2iVar.d) && e77.i(this.e, v2iVar.e) && e77.i(this.f, v2iVar.f) && e77.i(this.g, v2iVar.g) && e77.i(this.h, v2iVar.h);
    }

    public final hai f() {
        return this.e;
    }

    public final boolean g() {
        return e77.i(this.b, "episode");
    }

    public final boolean h() {
        return e77.i(this.b, "movie");
    }

    public final int hashCode() {
        ida idaVar = this.a;
        int iHashCode = (this.c.hashCode() + bjb.e((idaVar == null ? 0 : idaVar.hashCode()) * 31, 31, this.b)) * 31;
        l1i l1iVar = this.d;
        int iHashCode2 = (iHashCode + (l1iVar == null ? 0 : l1iVar.hashCode())) * 31;
        hai haiVar = this.e;
        int iHashCode3 = (iHashCode2 + (haiVar == null ? 0 : haiVar.hashCode())) * 31;
        b9i b9iVar = this.f;
        int iHashCode4 = (iHashCode3 + (b9iVar == null ? 0 : b9iVar.hashCode())) * 31;
        ixh ixhVar = this.g;
        int iHashCode5 = (iHashCode4 + (ixhVar == null ? 0 : ixhVar.hashCode())) * 31;
        h3i h3iVar = this.h;
        return iHashCode5 + (h3iVar != null ? h3iVar.hashCode() : 0);
    }

    public final boolean i() {
        return e77.i(this.b, "person");
    }

    public final boolean j() {
        return e77.i(this.b, "season");
    }

    public final boolean k() {
        return e77.i(this.b, "show");
    }

    public final String toString() {
        return "TraktNoteItem(attachedTo=" + this.a + ", type=" + this.b + ", note=" + this.c + ", movie=" + this.d + ", show=" + this.e + ", season=" + this.f + ", episode=" + this.g + ", person=" + this.h + ")";
    }
}
