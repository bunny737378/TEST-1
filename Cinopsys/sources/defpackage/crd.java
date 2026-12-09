package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class crd {
    public static final crd e = new crd(zqd.t, 0.0f, ard.t, new brd(1, null, (byte) 0));
    public final zqd a;
    public final float b;
    public final et5 c;
    public final gt5 d;

    public crd(zqd zqdVar, float f, et5 et5Var, gt5 gt5Var) {
        this.a = zqdVar;
        this.b = f;
        this.c = et5Var;
        this.d = gt5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof crd)) {
            return false;
        }
        crd crdVar = (crd) obj;
        return this.a == crdVar.a && Float.compare(this.b, crdVar.b) == 0 && this.c.equals(crdVar.c) && this.d.equals(crdVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fk2.c(fk2.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "ScrollInfo(direction=" + this.a + ", speedMultiplier=" + this.b + ", maxScrollDistanceProvider=" + this.c + ", onScroll=" + this.d + ')';
    }
}
