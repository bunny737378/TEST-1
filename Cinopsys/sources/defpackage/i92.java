package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i92 {
    public static final h92 Companion = new h92();
    public final List a;

    public /* synthetic */ i92(int i, List list) {
        if ((i & 1) == 0) {
            this.a = mp4.q;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i92) && e77.i(this.a, ((i92) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CheckpointResponse(rules=" + this.a + ')';
    }
}
