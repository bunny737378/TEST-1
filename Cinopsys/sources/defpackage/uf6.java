package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class uf6 implements bh6 {
    public final List a;

    public uf6(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof uf6) && this.a.equals(((uf6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("ChangeShowNetworks(networkIds=", ")", this.a);
    }
}
