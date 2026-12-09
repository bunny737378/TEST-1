package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rtj {
    public static final qtj Companion = new qtj();
    public final String a;
    public final Long b;
    public final String c;
    public final Long d;
    public final Integer e;
    public final Integer f;

    public /* synthetic */ rtj(int i, String str, Long l, String str2, Long l2, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num2;
        }
    }

    public final Long a() {
        return this.b;
    }

    public final Long b() {
        return this.d;
    }

    public final Integer c() {
        return this.f;
    }

    public final Integer d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rtj)) {
            return false;
        }
        rtj rtjVar = (rtj) obj;
        return e77.i(this.a, rtjVar.a) && e77.i(this.b, rtjVar.b) && e77.i(this.c, rtjVar.c) && e77.i(this.d, rtjVar.d) && e77.i(this.e, rtjVar.e) && e77.i(this.f, rtjVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrNoteTarget(type=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", mediaId=");
        sb.append(this.d);
        sb.append(", seasonNumber=");
        return fk2.o(sb, this.e, ", number=", this.f, ")");
    }

    public rtj(Long l, Long l2, Integer num, Integer num2) {
        this.a = null;
        this.b = l;
        this.c = null;
        this.d = l2;
        this.e = num;
        this.f = num2;
    }
}
