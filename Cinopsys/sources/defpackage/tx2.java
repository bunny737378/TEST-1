package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class tx2 {
    public static final sx2 Companion = new sx2();
    public static final zj7[] c;
    public final ax2 a;
    public final List b;

    static {
        fd2 fd2Var = new fd2((byte) 25);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, fd2Var), e77.H(ip7Var, new fd2((byte) 26))};
    }

    public /* synthetic */ tx2(int i, ax2 ax2Var, List list) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, rx2.a.e());
            throw null;
        }
        this.a = ax2Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx2)) {
            return false;
        }
        tx2 tx2Var = (tx2) obj;
        return this.a == tx2Var.a && e77.i(this.b, tx2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SelectedPackage(operator=" + this.a + ", packages=" + this.b + ')';
    }
}
