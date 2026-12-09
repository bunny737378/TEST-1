package defpackage;

import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class v9b {
    public static final u9b Companion = new u9b();
    public final UUID a;
    public final Date b;

    public /* synthetic */ v9b(int i, UUID uuid, Date date) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, t9b.a.e());
            throw null;
        }
        this.a = uuid;
        this.b = date;
    }

    public final Date a() {
        return this.b;
    }

    public final UUID b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9b)) {
            return false;
        }
        v9b v9bVar = (v9b) obj;
        return e77.i(this.a, v9bVar.a) && e77.i(this.b, v9bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CreationData(id=" + this.a + ", date=" + this.b + ')';
    }
}
