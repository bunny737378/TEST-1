package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pfg implements qfg {
    public final List a;

    public pfg(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof pfg) && this.a.equals(((pfg) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("Unsure(results=", ")", this.a);
    }
}
