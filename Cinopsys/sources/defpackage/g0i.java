package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g0i {
    public static final f0i Companion = new f0i();
    public final int a;
    public final int b;

    public /* synthetic */ g0i(int i, int i2, int i3) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0i)) {
            return false;
        }
        g0i g0iVar = (g0i) obj;
        return this.a == g0iVar.a && this.b == g0iVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "TraktListLimits(count=", ", itemCount=", ")");
    }
}
