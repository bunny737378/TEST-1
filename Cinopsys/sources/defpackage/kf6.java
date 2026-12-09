package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kf6 implements bh6 {
    public final List a;

    public kf6(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof kf6) && this.a.equals(((kf6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("ChangeAnimeGenres(genres=", ")", this.a);
    }
}
