package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qj4 implements rj4 {
    public final List a;

    public qj4(List list) {
        list.getClass();
        this.a = list;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qj4) && e77.i(this.a, ((qj4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("Ok(entries=", ")", this.a);
    }
}
