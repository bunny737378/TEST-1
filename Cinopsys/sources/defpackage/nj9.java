package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nj9 implements pj9 {
    public final List a;

    public nj9(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nj9) && this.a.equals(((nj9) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("EpisodeRun(plays=", ")", this.a);
    }
}
