package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class doh {
    public final List a;

    public doh(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof doh) && this.a.equals(((doh) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("TodaysMemories(buckets=", ")", this.a);
    }
}
