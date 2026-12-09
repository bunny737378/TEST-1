package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zfk implements oa5 {
    public final u0 a;
    public final Integer b;
    public final Integer c;
    public final k1b d;

    public zfk(k1b k1bVar) {
        zv5 zv5Var = igk.a;
        Integer numValueOf = Integer.valueOf(k1bVar != k1b.t ? 1 : 4);
        Integer num = k1bVar != k1b.u ? null : 4;
        zv5Var.getClass();
        this.a = zv5Var;
        this.b = numValueOf;
        this.c = num;
        this.d = k1bVar;
    }

    @Override // defpackage.oa5
    public final c23 a() {
        int iIntValue = this.b.intValue();
        c23 c23Var = new c23();
        if (iIntValue < 0) {
            ds.g(tb2.k(iIntValue, "The minimum number of digits (", ") is negative"));
            return null;
        }
        if (iIntValue <= 9) {
            return this.c != null ? new c23() : c23Var;
        }
        ds.g(tb2.k(iIntValue, "The minimum number of digits (", ") exceeds the length of an Int"));
        return null;
    }

    @Override // defpackage.oa5
    public final v4b b() {
        u0 u0Var = this.a;
        nfc nfcVarA = u0Var.a();
        String strC = u0Var.c();
        nfcVarA.getClass();
        strC.getClass();
        Integer num = this.b;
        Integer num2 = this.c;
        ArrayList arrayListR = bn1.R(uh7.b0(num, null, num2, nfcVarA, strC, true));
        arrayListR.add(uh7.b0(num, 4, num2, nfcVarA, strC, false));
        List listO = bn1.O(new xib("+"), new lka(bn1.N(new hqi(5, null, nfcVarA, strC, false))));
        mp4 mp4Var = mp4.q;
        arrayListR.add(new v4b(listO, mp4Var));
        return new v4b(mp4Var, arrayListR);
    }

    @Override // defpackage.oa5
    public final u0 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zfk) {
            return this.d == ((zfk) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + 1237;
    }
}
