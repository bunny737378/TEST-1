package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class msh extends tca {
    public final /* synthetic */ z93 f;
    public final rt9 g;
    public final rp1 h;
    public p4g i;

    public msh(z93 z93Var, nrd nrdVar, vqd vqdVar, w04 w04Var, rt9 rt9Var) {
        super(nrdVar, vqdVar, w04Var);
        this.f = z93Var;
        this.g = rt9Var;
        this.h = rn3.d(Integer.MAX_VALUE, 6, null);
    }

    public static boolean g(long j) {
        return Float.intBitsToFloat((int) (j >> 32)) == 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) == 0.0f;
    }

    public static ksh i(rp1 rp1Var) {
        ksh kshVar = null;
        c9e c9eVarV = e9e.v(new uca(new kt9(rp1Var, (byte) 1), null));
        while (c9eVarV.hasNext()) {
            ksh kshVarA = (ksh) c9eVarV.next();
            if (kshVar != null) {
                kshVarA = kshVar.a(kshVarA);
            }
            kshVar = kshVarA;
        }
        return kshVar;
    }

    @Override // defpackage.tca
    public final boolean a(bmb bmbVar) {
        byte b = bmbVar.f;
        return b == 10 || b == 11 || b == 12;
    }

    @Override // defpackage.tca
    public final boolean c(bmb bmbVar) {
        rp1 rp1Var;
        z93 z93Var;
        long j;
        nrd nrdVar = this.g.t;
        jmb jmbVar = (jmb) ql2.M0(bmbVar.a);
        if (jmbVar == null) {
            return this.d;
        }
        long j2 = jmbVar.l;
        if (bmbVar.f == 10 && g(j2)) {
            List listC = jmbVar.c();
            int size = listC.size();
            for (int i = 0; i < size; i++) {
                if (g(((fe6) listC.get(i)).d)) {
                }
            }
            return this.d;
        }
        List listC2 = jmbVar.c();
        int size2 = listC2.size();
        int i2 = 0;
        boolean z = false;
        while (true) {
            rp1Var = this.h;
            z93Var = this.f;
            if (i2 >= size2) {
                break;
            }
            fe6 fe6Var = (fe6) listC2.get(i2);
            long j3 = fe6Var.d ^ (-9223372034707292160L);
            if (ck7.s(nrdVar, z93.b(z93Var.m(j3)))) {
                j = j2;
                z = !(rp1Var.j(new ksh(j3, fe6Var.a, false)) instanceof i42) || z;
            } else {
                j = j2;
            }
            i2++;
            j2 = j;
        }
        long j4 = j2 ^ (-9223372034707292160L);
        boolean z2 = bmbVar.f == 12;
        if (ck7.s(nrdVar, z93.b(z93Var.m(j4))) || z2) {
            z = !(rp1Var.j(new ksh(j4, jmbVar.b, z2)) instanceof i42) || z;
        }
        return z || this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d7, code lost:
    
        if (r18.b.p(r4, r3) == r9) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.ksh r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msh.f(ksh, la3):java.lang.Object");
    }

    public final void h(hc3 hc3Var) {
        if (this.i == null) {
            this.i = i53.A(hc3Var, null, null, new sec(this, null, (byte) 14), 3);
        }
    }
}
