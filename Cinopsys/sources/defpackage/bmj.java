package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bmj {
    public static final amj Companion = new amj();
    public final kmj a;
    public final String b;

    public /* synthetic */ bmj(int i, kmj kmjVar, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = kmjVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final kmj a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bmj)) {
            return false;
        }
        bmj bmjVar = (bmj) obj;
        return e77.i(this.a, bmjVar.a) && e77.i(this.b, bmjVar.b);
    }

    public final int hashCode() {
        kmj kmjVar = this.a;
        int iHashCode = (kmjVar == null ? 0 : kmjVar.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrLikedList(list=" + this.a + ", likeAddedAt=" + this.b + ")";
    }
}
