package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fsb {
    public static final esb Companion = new esb();
    public final int a;
    public final String b;

    public /* synthetic */ fsb(int i, int i2, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, dsb.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fsb)) {
            return false;
        }
        fsb fsbVar = (fsb) obj;
        return this.a == fsbVar.a && e77.i(this.b, fsbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProcessData(pid=");
        sb.append(this.a);
        sb.append(", uuid=");
        return tb2.p(sb, this.b, ')');
    }

    public fsb(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
