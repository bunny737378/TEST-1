package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class if0 {
    public final List a;
    public final List b;
    public final List c;

    public if0(List list, List list2, List list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if0)) {
            return false;
        }
        if0 if0Var = (if0) obj;
        return this.a.equals(if0Var.a) && this.b.equals(if0Var.b) && this.c.equals(if0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return ee6.i(")", ee6.k("ArtworkGallery(posters=", ", backdrops=", ", logos=", this.a, this.b), this.c);
    }
}
