package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tdj {
    public static final sdj Companion = new sdj();
    public final rej a;
    public final rej b;
    public final rej c;
    public final rej d;
    public final rej e;
    public final String f;
    public final boolean g;
    public final naj h;

    public /* synthetic */ tdj(int i, rej rejVar, rej rejVar2, rej rejVar3, rej rejVar4, rej rejVar5, String str, boolean z, naj najVar) {
        if (32 != (i & 32)) {
            n7b.c0(i, 32, rdj.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = rejVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = rejVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = rejVar3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = rejVar4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = rejVar5;
        }
        this.f = str;
        if ((i & 64) == 0) {
            this.g = false;
        } else {
            this.g = z;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = najVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tdj)) {
            return false;
        }
        tdj tdjVar = (tdj) obj;
        return e77.i(this.a, tdjVar.a) && e77.i(this.b, tdjVar.b) && e77.i(this.c, tdjVar.c) && e77.i(this.d, tdjVar.d) && e77.i(this.e, tdjVar.e) && e77.i(this.f, tdjVar.f) && this.g == tdjVar.g && e77.i(this.h, tdjVar.h);
    }

    public final int hashCode() {
        rej rejVar = this.a;
        int iHashCode = (rejVar == null ? 0 : Long.hashCode(rejVar.a)) * 31;
        rej rejVar2 = this.b;
        int iHashCode2 = (iHashCode + (rejVar2 == null ? 0 : Long.hashCode(rejVar2.a))) * 31;
        rej rejVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (rejVar3 == null ? 0 : Long.hashCode(rejVar3.a))) * 31;
        rej rejVar4 = this.d;
        int iHashCode4 = (iHashCode3 + (rejVar4 == null ? 0 : Long.hashCode(rejVar4.a))) * 31;
        rej rejVar5 = this.e;
        int iD = tb2.d(bjb.e((iHashCode4 + (rejVar5 == null ? 0 : Long.hashCode(rejVar5.a))) * 31, 31, this.f), 31, this.g);
        naj najVar = this.h;
        return iD + (najVar != null ? najVar.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrCommentPost(movie=" + this.a + ", show=" + this.b + ", season=" + this.c + ", episode=" + this.d + ", list=" + this.e + ", text=" + this.f + ", spoiler=" + this.g + ", attachment=" + this.h + ")";
    }

    public tdj(rej rejVar, rej rejVar2, rej rejVar3, rej rejVar4, rej rejVar5, String str, boolean z, naj najVar, int i) {
        rejVar = (i & 1) != 0 ? null : rejVar;
        rejVar2 = (i & 2) != 0 ? null : rejVar2;
        rejVar3 = (i & 4) != 0 ? null : rejVar3;
        rejVar4 = (i & 8) != 0 ? null : rejVar4;
        rejVar5 = (i & 16) != 0 ? null : rejVar5;
        str.getClass();
        this.a = rejVar;
        this.b = rejVar2;
        this.c = rejVar3;
        this.d = rejVar4;
        this.e = rejVar5;
        this.f = str;
        this.g = z;
        this.h = najVar;
    }
}
