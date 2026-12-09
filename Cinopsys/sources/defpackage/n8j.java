package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class n8j {
    public static final m8j Companion = new m8j();
    public final q8j a;
    public final String b;
    public final int c;

    public /* synthetic */ n8j(int i, q8j q8jVar, String str, int i2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = q8jVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = 1;
        } else {
            this.c = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8j)) {
            return false;
        }
        n8j n8jVar = (n8j) obj;
        return e77.i(this.a, n8jVar.a) && e77.i(this.b, n8jVar.b) && this.c == n8jVar.c;
    }

    public final int hashCode() {
        q8j q8jVar = this.a;
        int iHashCode = (q8jVar == null ? 0 : q8jVar.hashCode()) * 31;
        String str = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebBillingPhase(price=");
        sb.append(this.a);
        sb.append(", periodDuration=");
        sb.append(this.b);
        sb.append(", cycleCount=");
        return cg5.o(sb, this.c, ')');
    }
}
