package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class tf6 implements bh6 {
    public final List a;

    public tf6(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof tf6) && this.a.equals(((tf6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("ChangeShowGenres(genres=", ")", this.a);
    }
}
