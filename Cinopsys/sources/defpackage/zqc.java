package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zqc implements jrc {
    public final Set a;

    public zqc(Set set) {
        this.a = set;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zqc) && this.a.equals(((zqc) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ApplyRatingFilter(ratings=" + this.a + ")";
    }
}
