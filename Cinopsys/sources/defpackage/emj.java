package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class emj {
    public static final dmj Companion = new dmj();
    public final hmj a;
    public final String b;

    public /* synthetic */ emj(int i, hmj hmjVar, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = hmjVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final String a() {
        return this.b;
    }

    public final hmj b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof emj)) {
            return false;
        }
        emj emjVar = (emj) obj;
        return e77.i(this.a, emjVar.a) && e77.i(this.b, emjVar.b);
    }

    public final int hashCode() {
        hmj hmjVar = this.a;
        int iHashCode = (hmjVar == null ? 0 : hmjVar.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrLikedListPointer(list=" + this.a + ", likeAddedAt=" + this.b + ")";
    }
}
