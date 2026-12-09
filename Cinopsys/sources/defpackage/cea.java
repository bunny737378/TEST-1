package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cea {
    public final long a;
    public final String b;
    public final wh9 c;
    public final String d;
    public final int e;
    public final int f;
    public final String g;
    public final String h;
    public final String i;
    public final long j;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ cea(long j, String str, wh9 wh9Var, String str2, int i, int i2, String str3, String str4, String str5, long j2, int i3) {
        long jA;
        long j3 = (i3 & 1) != 0 ? 0L : j;
        String str6 = (i3 & 2) != 0 ? null : str;
        int i4 = (i3 & 16) != 0 ? -1 : i;
        int i5 = (i3 & 32) != 0 ? -1 : i2;
        String str7 = (i3 & 128) != 0 ? null : str4;
        String str8 = (i3 & 256) != 0 ? null : str5;
        if ((i3 & 512) != 0) {
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
        } else {
            jA = j2;
        }
        this(j3, str6, wh9Var, str2, i4, i5, str3, str7, str8, jA);
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.h;
    }

    public final int d() {
        return this.f;
    }

    public final long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cea)) {
            return false;
        }
        cea ceaVar = (cea) obj;
        return this.a == ceaVar.a && e77.i(this.b, ceaVar.b) && this.c == ceaVar.c && e77.i(this.d, ceaVar.d) && this.e == ceaVar.e && this.f == ceaVar.f && e77.i(this.g, ceaVar.g) && e77.i(this.h, ceaVar.h) && e77.i(this.i, ceaVar.i) && this.j == ceaVar.j;
    }

    public final long f() {
        return this.j;
    }

    public final wh9 g() {
        return this.c;
    }

    public final String h() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iE = bjb.e(bjb.b(this.f, bjb.b(this.e, bjb.e(fk2.e(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.d), 31), 31), 31, this.g);
        String str2 = this.h;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.i;
        return Long.hashCode(this.j) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final int i() {
        return this.e;
    }

    public final String j() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "NoteEntity(id=", ", backendNoteId=", this.b);
        sbJ.append(", mediaType=");
        sbJ.append(this.c);
        sbJ.append(", backendId=");
        sbJ.append(this.d);
        lra.C(sbJ, ", seasonNumber=", this.e, ", episodeNumber=", this.f);
        tb2.A(sbJ, ", noteText=", this.g, ", createdAt=", this.h);
        sbJ.append(", updatedAt=");
        sbJ.append(this.i);
        sbJ.append(", localUpdatedAt=");
        return cg5.q(sbJ, this.j, ")");
    }

    public cea(long j, String str, wh9 wh9Var, String str2, int i, int i2, String str3, String str4, String str5, long j2) {
        wh9Var.getClass();
        str2.getClass();
        str3.getClass();
        this.a = j;
        this.b = str;
        this.c = wh9Var;
        this.d = str2;
        this.e = i;
        this.f = i2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = j2;
    }
}
