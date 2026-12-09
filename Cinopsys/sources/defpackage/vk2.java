package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vk2 {
    public static final uk2 Companion = new uk2();
    public static final zj7[] c = {null, e77.H(ip7.t, new fd2(5))};
    public final int a;
    public final List b;

    public /* synthetic */ vk2(int i, int i2, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, tk2.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = mp4.q;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk2)) {
            return false;
        }
        vk2 vk2Var = (vk2) obj;
        return this.a == vk2Var.a && e77.i(this.b, vk2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CollectedSeasonData(number=" + this.a + ", episodes=" + this.b + ")";
    }
}
