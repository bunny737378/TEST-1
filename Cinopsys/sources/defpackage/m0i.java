package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m0i {
    public static final l0i Companion = new l0i();
    public final int a;
    public final int b;
    public final nzh c;

    public /* synthetic */ m0i(int i, int i2, int i3, nzh nzhVar) {
        if (4 != (i & 4)) {
            n7b.c0(i, 4, k0i.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = 0;
        } else {
            this.a = i2;
        }
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        this.c = nzhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0i)) {
            return false;
        }
        m0i m0iVar = (m0i) obj;
        return this.a == m0iVar.a && this.b == m0iVar.b && e77.i(this.c, m0iVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "TraktListResponse(likeCount=", ", commentCount=", ", list=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
