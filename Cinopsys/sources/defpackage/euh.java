package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class euh {
    public static final duh Companion = new duh();
    public final String a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ euh(int i, Integer num, Integer num2, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, cuh.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
    }

    public final Integer a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final Integer c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euh)) {
            return false;
        }
        euh euhVar = (euh) obj;
        return e77.i(this.a, euhVar.a) && e77.i(this.b, euhVar.b) && e77.i(this.c, euhVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return fk2.n(b3.o("TraktCommentGif(url=", this.a, ", width=", this.b, ", height="), this.c, ")");
    }

    public euh(Integer num, Integer num2, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = num2;
    }
}
