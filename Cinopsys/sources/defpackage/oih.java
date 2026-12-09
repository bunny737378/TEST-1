package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class oih {
    public static final nih Companion = new nih();
    public static final zj7[] b = {e77.H(ip7.t, new bdh(21))};
    public final List a;

    public /* synthetic */ oih(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            n7b.c0(i, 1, mih.a.e());
            throw null;
        }
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oih) && e77.i(this.a, ((oih) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("TmdbGenreListResponse(genres=", ")", this.a);
    }
}
