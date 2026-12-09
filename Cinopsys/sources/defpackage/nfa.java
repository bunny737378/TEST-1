package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nfa {
    public static final mfa Companion = new mfa();
    public final String a;
    public final iea b;
    public final iea c;
    public final qfa d;
    public final fea e;
    public final iea f;

    public /* synthetic */ nfa(int i, String str, iea ieaVar, iea ieaVar2, qfa qfaVar, fea feaVar, iea ieaVar3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, lfa.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = ieaVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = ieaVar2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = qfaVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = feaVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = ieaVar3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nfa)) {
            return false;
        }
        nfa nfaVar = (nfa) obj;
        return e77.i(this.a, nfaVar.a) && e77.i(this.b, nfaVar.b) && e77.i(this.c, nfaVar.c) && e77.i(this.d, nfaVar.d) && e77.i(this.e, nfaVar.e) && e77.i(this.f, nfaVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        iea ieaVar = this.b;
        int iHashCode2 = (iHashCode + (ieaVar == null ? 0 : ieaVar.hashCode())) * 31;
        iea ieaVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (ieaVar2 == null ? 0 : ieaVar2.hashCode())) * 31;
        qfa qfaVar = this.d;
        int iHashCode4 = (iHashCode3 + (qfaVar == null ? 0 : qfaVar.hashCode())) * 31;
        fea feaVar = this.e;
        int iHashCode5 = (iHashCode4 + (feaVar == null ? 0 : feaVar.hashCode())) * 31;
        iea ieaVar3 = this.f;
        return iHashCode5 + (ieaVar3 != null ? ieaVar3.hashCode() : 0);
    }

    public final String toString() {
        return "NoteRequest(notes=" + this.a + ", movie=" + this.b + ", show=" + this.c + ", season=" + this.d + ", episode=" + this.e + ", person=" + this.f + ")";
    }

    public nfa(String str, iea ieaVar, iea ieaVar2, qfa qfaVar, fea feaVar, iea ieaVar3, int i) {
        ieaVar = (i & 2) != 0 ? null : ieaVar;
        ieaVar2 = (i & 4) != 0 ? null : ieaVar2;
        qfaVar = (i & 8) != 0 ? null : qfaVar;
        feaVar = (i & 16) != 0 ? null : feaVar;
        ieaVar3 = (i & 32) != 0 ? null : ieaVar3;
        str.getClass();
        this.a = str;
        this.b = ieaVar;
        this.c = ieaVar2;
        this.d = qfaVar;
        this.e = feaVar;
        this.f = ieaVar3;
    }
}
