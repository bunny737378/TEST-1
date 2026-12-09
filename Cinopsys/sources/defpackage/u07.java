package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class u07 implements w07 {
    public final String a;

    public u07(String str) {
        this.a = str;
    }

    @Override // defpackage.w07
    public final int a() {
        return R.string.info_website;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof u07) && this.a.equals(((u07) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() + (Integer.hashCode(R.string.info_website) * 31);
    }

    public final String toString() {
        return tb2.l("Link(labelRes=", R.string.info_website, ", url=", this.a, ")");
    }
}
