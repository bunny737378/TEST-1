package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class awg implements g8b {
    public static final zvg Companion = new zvg();
    public final boolean a;
    public final String b;
    public final bn2 c;
    public final bn2 d;
    public final bn2 e;
    public final bn2 f;

    public /* synthetic */ awg(int i, boolean z, String str, bn2 bn2Var, bn2 bn2Var2, bn2 bn2Var3, bn2 bn2Var4) {
        if (61 != (i & 61)) {
            n7b.c0(i, 61, yvg.a.e());
            throw null;
        }
        this.a = z;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        this.c = bn2Var;
        this.d = bn2Var2;
        this.e = bn2Var3;
        this.f = bn2Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof awg)) {
            return false;
        }
        awg awgVar = (awg) obj;
        return this.a == awgVar.a && e77.i(this.b, awgVar.b) && e77.i(this.c, awgVar.c) && e77.i(this.d, awgVar.d) && e77.i(this.e, awgVar.e) && e77.i(this.f, awgVar.f);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TabControlToggleComponent(defaultValue=" + this.a + ", name=" + this.b + ", thumbColorOn=" + this.c + ", thumbColorOff=" + this.d + ", trackColorOn=" + this.e + ", trackColorOff=" + this.f + ')';
    }
}
