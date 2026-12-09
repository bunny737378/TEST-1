package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e8i {
    public static final d8i Companion = new d8i();
    public final Integer a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;

    public /* synthetic */ e8i(int i, Integer num, Integer num2, String str, String str2, String str3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8i)) {
            return false;
        }
        e8i e8iVar = (e8i) obj;
        return e77.i(this.a, e8iVar.a) && e77.i(this.b, e8iVar.b) && e77.i(this.c, e8iVar.c) && e77.i(this.d, e8iVar.d) && e77.i(this.e, e8iVar.e);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraktRottenTomatoesRating(rating=");
        sb.append(this.a);
        sb.append(", state=");
        sb.append(this.b);
        sb.append(", userRating=");
        fk2.v(this.c, ", userState=", this.d, ", link=", sb);
        return tb2.q(sb, this.e, ")");
    }
}
