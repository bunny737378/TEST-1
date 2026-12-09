package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class lf6 implements bh6 {
    public final List a;

    public lf6(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof lf6) && this.a.equals(((lf6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("ChangeAnimeNetworks(networkIds=", ")", this.a);
    }
}
