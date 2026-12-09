package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c3j {
    public final List a;
    public final String b;

    public c3j(List list, String str) {
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3j)) {
            return false;
        }
        c3j c3jVar = (c3j) obj;
        return e77.i(this.a, c3jVar.a) && e77.i(this.b, c3jVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "WatchProvidersResult(providers=" + this.a + ", link=" + this.b + ")";
    }

    public /* synthetic */ c3j() {
        this(mp4.q, null);
    }
}
