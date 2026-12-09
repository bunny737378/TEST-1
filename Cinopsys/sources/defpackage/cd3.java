package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cd3 implements g8b {
    public static final wc3 Companion = new wc3();
    public static final zj7[] f = {null, e77.H(ip7.t, new k23(9)), null, null, null};
    public final bd3 a;
    public final yc3 b;
    public final f4g c;
    public final f4g d;
    public final f4g e;

    public /* synthetic */ cd3(int i, bd3 bd3Var, yc3 yc3Var, f4g f4gVar, f4g f4gVar2, f4g f4gVar3) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, vc3.a.e());
            throw null;
        }
        this.a = bd3Var;
        if ((i & 2) == 0) {
            this.b = yc3.DAYS;
        } else {
            this.b = yc3Var;
        }
        this.c = f4gVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = f4gVar2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = f4gVar3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cd3)) {
            return false;
        }
        cd3 cd3Var = (cd3) obj;
        return e77.i(this.a, cd3Var.a) && this.b == cd3Var.b && e77.i(this.c, cd3Var.c) && e77.i(this.d, cd3Var.d) && e77.i(this.e, cd3Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        f4g f4gVar = this.d;
        int iHashCode2 = (iHashCode + (f4gVar == null ? 0 : f4gVar.hashCode())) * 31;
        f4g f4gVar2 = this.e;
        return iHashCode2 + (f4gVar2 != null ? f4gVar2.hashCode() : 0);
    }

    public final String toString() {
        return "CountdownComponent(style=" + this.a + ", countFrom=" + this.b + ", countdownStack=" + this.c + ", endStack=" + this.d + ", fallback=" + this.e + ')';
    }
}
