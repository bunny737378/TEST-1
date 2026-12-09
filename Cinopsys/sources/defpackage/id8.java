package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class id8 {
    public static final hd8 Companion = new hd8();
    public static final zj7[] f = {null, null, null, e77.H(ip7.t, new n08(26)), null};
    public final String a;
    public final rzc b;
    public final gab c;
    public final qjc d;
    public final gek e;

    public /* synthetic */ id8(int i, String str, rzc rzcVar, gab gabVar, qjc qjcVar, gek gekVar) {
        if (11 != (i & 11)) {
            n7b.c0(i, 11, gd8.a.e());
            throw null;
        }
        this.a = str;
        this.b = rzcVar;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = gabVar;
        }
        this.d = qjcVar;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = gekVar;
        }
    }

    public final gab a() {
        return this.c;
    }

    public final qjc b() {
        return this.d;
    }

    public final rzc c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final gek e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id8)) {
            return false;
        }
        id8 id8Var = (id8) obj;
        return e77.i(this.a, id8Var.a) && e77.i(this.b, id8Var.b) && e77.i(this.c, id8Var.c) && this.d == id8Var.d && e77.i(this.e, id8Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        gab gabVar = this.c;
        int iHashCode2 = (this.d.hashCode() + ((iHashCode + (gabVar == null ? 0 : gabVar.hashCode())) * 31)) * 31;
        gek gekVar = this.e;
        return iHashCode2 + (gekVar != null ? gekVar.hashCode() : 0);
    }

    public final String toString() {
        return "LocalTransactionMetadata(token=" + this.a + ", receiptInfo=" + this.b + ", paywallPostReceiptData=" + this.c + ", purchasesAreCompletedBy=" + this.d + ", workflowMetadata=" + this.e + ')';
    }

    public id8(String str, rzc rzcVar, gab gabVar, qjc qjcVar, gek gekVar) {
        str.getClass();
        qjcVar.getClass();
        this.a = str;
        this.b = rzcVar;
        this.c = gabVar;
        this.d = qjcVar;
        this.e = gekVar;
    }
}
