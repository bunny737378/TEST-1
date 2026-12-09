package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class z8j {
    public static final y8j Companion = new y8j();
    public final q8j a;
    public final n8j b;
    public final n8j c;
    public final n8j d;

    public /* synthetic */ z8j(int i, q8j q8jVar, n8j n8jVar, n8j n8jVar2, n8j n8jVar3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = q8jVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = n8jVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = n8jVar2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = n8jVar3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z8j)) {
            return false;
        }
        z8j z8jVar = (z8j) obj;
        return e77.i(this.a, z8jVar.a) && e77.i(this.b, z8jVar.b) && e77.i(this.c, z8jVar.c) && e77.i(this.d, z8jVar.d);
    }

    public final int hashCode() {
        q8j q8jVar = this.a;
        int iHashCode = (q8jVar == null ? 0 : q8jVar.hashCode()) * 31;
        n8j n8jVar = this.b;
        int iHashCode2 = (iHashCode + (n8jVar == null ? 0 : n8jVar.hashCode())) * 31;
        n8j n8jVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (n8jVar2 == null ? 0 : n8jVar2.hashCode())) * 31;
        n8j n8jVar3 = this.d;
        return iHashCode3 + (n8jVar3 != null ? n8jVar3.hashCode() : 0);
    }

    public final String toString() {
        return "WebBillingPurchaseOption(basePrice=" + this.a + ", base=" + this.b + ", trial=" + this.c + ", introPrice=" + this.d + ')';
    }
}
