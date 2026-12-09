package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hmj {
    public static final gmj Companion = new gmj();
    public final Long a;
    public final String b;

    public /* synthetic */ hmj(int i, Long l, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final Long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hmj)) {
            return false;
        }
        hmj hmjVar = (hmj) obj;
        return e77.i(this.a, hmjVar.a) && e77.i(this.b, hmjVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrLikedListRef(id=" + this.a + ", name=" + this.b + ")";
    }
}
