package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lyh {
    public static final kyh Companion = new kyh();
    public final String a;
    public final oei b;

    public /* synthetic */ lyh(int i, String str, oei oeiVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, jyh.a.e());
            throw null;
        }
        this.a = str;
        this.b = oeiVar;
    }

    public final oei a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyh)) {
            return false;
        }
        lyh lyhVar = (lyh) obj;
        return e77.i(this.a, lyhVar.a) && e77.i(this.b, lyhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TraktFriend(friendsAt=" + this.a + ", user=" + this.b + ")";
    }
}
