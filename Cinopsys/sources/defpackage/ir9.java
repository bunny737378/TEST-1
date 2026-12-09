package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ir9 {
    public static final hr9 Companion = new hr9();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;
    public final String g;
    public final boolean h;
    public final Integer i;

    public /* synthetic */ ir9(int i, long j, String str, String str2, String str3, String str4, Long l, String str5, boolean z, Integer num) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, gr9.a.e());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir9)) {
            return false;
        }
        ir9 ir9Var = (ir9) obj;
        return this.a == ir9Var.a && e77.i(this.b, ir9Var.b) && e77.i(this.c, ir9Var.c) && e77.i(this.d, ir9Var.d) && e77.i(this.e, ir9Var.e) && e77.i(this.f, ir9Var.f) && e77.i(this.g, ir9Var.g) && this.h == ir9Var.h && e77.i(this.i, ir9Var.i);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.f;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.g;
        int iD = tb2.d((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.h);
        Integer num = this.i;
        return iD + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "ModerationReportComment(id=", ", text=", this.b);
        tb2.A(sbJ, ", url=", this.c, ", linkType=", this.d);
        sbJ.append(", createdAt=");
        sbJ.append(this.e);
        sbJ.append(", parentId=");
        sbJ.append(this.f);
        sbJ.append(", language=");
        sbJ.append(this.g);
        sbJ.append(", spoiler=");
        sbJ.append(this.h);
        sbJ.append(", likes=");
        sbJ.append(this.i);
        sbJ.append(")");
        return sbJ.toString();
    }

    public ir9(long j, String str, String str2, String str3, String str4, Long l, String str5, boolean z, Integer num) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = l;
        this.g = str5;
        this.h = z;
        this.i = num;
    }
}
