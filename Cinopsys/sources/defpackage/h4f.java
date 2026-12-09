package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h4f {
    public static final g4f Companion = new g4f();
    public static final hb7 d = dtk.b(new rne(24));
    public final String a;
    public final Integer b;
    public final String c;

    public /* synthetic */ h4f(int i, Integer num, String str, String str2) {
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
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4f)) {
            return false;
        }
        h4f h4fVar = (h4f) obj;
        return e77.i(this.a, h4fVar.a) && e77.i(this.b, h4fVar.b) && e77.i(this.c, h4fVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return tb2.q(b3.o("SimklApiError(error=", this.a, ", code=", this.b, ", message="), this.c, ")");
    }
}
