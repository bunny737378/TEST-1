package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qf6 implements bh6 {
    public final List a;

    public qf6(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qf6) && this.a.equals(((qf6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("ChangeMovieGenres(genres=", ")", this.a);
    }
}
