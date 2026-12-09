package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vdh implements zdh {
    public static final udh Companion = new udh();
    public final int a;
    public final int b;

    public /* synthetic */ vdh(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, tdh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vdh)) {
            return false;
        }
        vdh vdhVar = (vdh) obj;
        return this.a == vdhVar.a && this.b == vdhVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "Season(number=", ", episodeCount=", ")");
    }

    public vdh(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
