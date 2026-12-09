package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class rqa extends jra {
    public static final rqa c = new rqa(1, 0, 2);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        int[] iArr;
        nu5 nu5Var;
        int iC;
        int iB = hj2Var.b(0);
        if (cvfVar.n != 0) {
            g13.a("Cannot move a group while inserting");
        }
        if (iB < 0) {
            g13.a("Parameter offset is out of bounds");
        }
        if (iB != 0) {
            int i = cvfVar.t;
            int i2 = cvfVar.v;
            int i3 = cvfVar.u;
            int i4 = i;
            while (true) {
                iArr = cvfVar.b;
                if (iB <= 0) {
                    break;
                }
                i4 += iArr[(cvfVar.r(i4) * 5) + 3];
                if (i4 > i3) {
                    g13.a("Parameter offset is out of bounds");
                }
                iB--;
            }
            int i5 = iArr[(cvfVar.r(i4) * 5) + 3];
            int iH = cvfVar.h(cvfVar.b, cvfVar.r(cvfVar.t));
            int iH2 = cvfVar.h(cvfVar.b, cvfVar.r(i4));
            int i6 = i4 + i5;
            int iH3 = cvfVar.h(cvfVar.b, cvfVar.r(i6));
            int i7 = iH3 - iH2;
            cvfVar.x(i7, Math.max(cvfVar.t - 1, 0));
            cvfVar.w(i5);
            int[] iArr2 = cvfVar.b;
            int iR = cvfVar.r(i6) * 5;
            ze0.y0(cvfVar.r(i) * 5, iR, (i5 * 5) + iR, iArr2, iArr2);
            if (i7 > 0) {
                Object[] objArr = cvfVar.c;
                int i8 = cvfVar.i(iH2 + i7);
                System.arraycopy(objArr, i8, objArr, iH, cvfVar.i(iH3 + i7) - i8);
            }
            int i9 = iH2 + i7;
            int i10 = i9 - iH;
            int i11 = cvfVar.k;
            int i12 = cvfVar.l;
            int length = cvfVar.c.length;
            int i13 = cvfVar.m;
            int i14 = i + i5;
            int i15 = i;
            while (i15 < i14) {
                int iR2 = cvfVar.r(i15);
                int i16 = i10;
                int[] iArr3 = iArr2;
                iArr3[(iR2 * 5) + 4] = cvf.j(cvf.j(cvfVar.h(iArr2, iR2) - i16, i13 < iR2 ? 0 : i11, i12, length), cvfVar.k, cvfVar.l, cvfVar.c.length);
                i15++;
                i10 = i16;
                iArr2 = iArr3;
                i11 = i11;
            }
            int i17 = i6 + i5;
            int iP = cvfVar.p();
            int iB2 = bvf.b(cvfVar.d, i6, iP);
            ArrayList arrayList = new ArrayList();
            if (iB2 >= 0) {
                while (iB2 < cvfVar.d.size() && (iC = cvfVar.c((nu5Var = (nu5) cvfVar.d.get(iB2)))) >= i6 && iC < i17) {
                    arrayList.add(nu5Var);
                }
            }
            int i18 = i - i6;
            int size = arrayList.size();
            for (int i19 = 0; i19 < size; i19++) {
                nu5 nu5Var2 = (nu5) arrayList.get(i19);
                int iC2 = cvfVar.c(nu5Var2) + i18;
                if (iC2 >= cvfVar.g) {
                    nu5Var2.a = -(iP - iC2);
                } else {
                    nu5Var2.a = iC2;
                }
                cvfVar.d.add(bvf.b(cvfVar.d, iC2, iP), nu5Var2);
            }
            if (cvfVar.K(i6, i5)) {
                g13.a("Unexpectedly removed anchors");
            }
            cvfVar.n(i2, cvfVar.u, i);
            if (i7 > 0) {
                cvfVar.L(i9, i7, i6 - 1);
            }
        }
    }
}
