package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class s11 implements t11 {
    public static final r11 Companion = new r11();
    public final t7h a;
    public final n6h b;
    public final boolean c;
    public final boolean d;
    public final jf5 e;
    public final bn2 f;

    public /* synthetic */ s11(int i, t7h t7hVar, n6h n6hVar, boolean z, boolean z2, jf5 jf5Var, bn2 bn2Var) {
        if (15 != (i & 15)) {
            n7b.c0(i, 15, q11.a.e());
            throw null;
        }
        this.a = t7hVar;
        this.b = n6hVar;
        this.c = z;
        this.d = z2;
        if ((i & 16) == 0) {
            this.e = jf5.FILL;
        } else {
            this.e = jf5Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bn2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s11)) {
            return false;
        }
        s11 s11Var = (s11) obj;
        return e77.i(this.a, s11Var.a) && e77.i(this.b, s11Var.b) && this.c == s11Var.c && this.d == s11Var.d && this.e == s11Var.e && e77.i(this.f, s11Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + tb2.d(tb2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31;
        bn2 bn2Var = this.f;
        return iHashCode + (bn2Var == null ? 0 : bn2Var.hashCode());
    }

    public final String toString() {
        return "Video(value=" + this.a + ", fallbackImage=" + this.b + ", loop=" + this.c + ", muteAudio=" + this.d + ", fitMode=" + this.e + ", colorOverlay=" + this.f + ')';
    }
}
