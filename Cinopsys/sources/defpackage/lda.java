package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lda {
    public static final kda Companion = new kda();
    public static final zj7[] k = {null, null, e77.H(ip7.t, new gq9(5)), null, null, null, null, null, null, null};
    public final String a;
    public final Integer b;
    public final wh9 c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final String h;
    public final String i;
    public final String j;

    public /* synthetic */ lda(int i, String str, Integer num, wh9 wh9Var, String str2, Integer num2, Integer num3, Integer num4, String str3, String str4, String str5) {
        if (132 != (i & 132)) {
            n7b.c0(i, 132, jda.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.c = wh9Var;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num4;
        }
        this.h = str3;
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str4;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lda)) {
            return false;
        }
        lda ldaVar = (lda) obj;
        return e77.i(this.a, ldaVar.a) && e77.i(this.b, ldaVar.b) && this.c == ldaVar.c && e77.i(this.d, ldaVar.d) && e77.i(this.e, ldaVar.e) && e77.i(this.f, ldaVar.f) && e77.i(this.g, ldaVar.g) && e77.i(this.h, ldaVar.h) && e77.i(this.i, ldaVar.i) && e77.i(this.j, ldaVar.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iE = fk2.e(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str2 = this.d;
        int iHashCode2 = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int iE2 = bjb.e((iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.h);
        String str3 = this.i;
        int iHashCode5 = (iE2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("NoteBackup(backendNoteId=", this.a, ", traktNoteId=", this.b, ", mediaType=");
        sbO.append(this.c);
        sbO.append(", backendId=");
        sbO.append(this.d);
        sbO.append(", traktId=");
        fk2.y(sbO, this.e, ", seasonNumber=", this.f, ", episodeNumber=");
        fk2.v(this.g, ", noteText=", this.h, ", createdAt=", sbO);
        return cg5.r(sbO, this.i, ", updatedAt=", this.j, ")");
    }

    public lda(String str, wh9 wh9Var, String str2, Integer num, Integer num2, String str3, String str4, String str5) {
        wh9Var.getClass();
        str3.getClass();
        this.a = str;
        this.b = null;
        this.c = wh9Var;
        this.d = str2;
        this.e = null;
        this.f = num;
        this.g = num2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
    }
}
