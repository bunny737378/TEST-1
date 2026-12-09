package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lhd {
    public final ArrayList a;
    public final long b;
    public final pw7 c;

    /* JADX WARN: Multi-variable type inference failed */
    public lhd(long j, ArrayList arrayList) {
        ArrayList arrayListR;
        ArrayList arrayListR2;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        int i;
        rh3 rh3Var;
        rh3 rh3Var2;
        List list;
        int i2;
        this.a = arrayList;
        this.b = j;
        pw7 pw7VarW = bn1.w();
        char c6 = 5;
        char c7 = 4;
        char c8 = 3;
        char c9 = 2;
        char c10 = 1;
        int i3 = 0;
        if (arrayList.size() <= 0 || ((b85) arrayList.get(0)).a.size() != 3) {
            arrayListR = null;
            arrayListR2 = null;
        } else {
            rh3 rh3Var3 = (rh3) ((b85) arrayList.get(0)).a.get(1);
            float[] fArr = rh3Var3.a;
            long jA = kg5.a((rh3Var3.a() * 0.125f) + (fArr[4] * 0.375f) + (fArr[2] * 0.375f) + (fArr[0] * 0.125f), (rh3Var3.b() * 0.125f) + (fArr[5] * 0.375f) + (fArr[3] * 0.375f) + (fArr[1] * 0.125f));
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2] * 0.5f;
            float f4 = fArr[3] * 0.5f;
            rh3 rh3VarC = ez1.c(f, f2, f3 + (f * 0.5f), f4 + (f2 * 0.5f), (fArr[4] * 0.25f) + (f * 0.25f) + f3, (fArr[5] * 0.25f) + (f2 * 0.25f) + f4, p7b.a0(jA), p7b.b0(jA));
            rh3 rh3VarC2 = ez1.c(p7b.a0(jA), p7b.b0(jA), (rh3Var3.a() * 0.25f) + (fArr[4] * 0.5f) + (fArr[2] * 0.25f), (rh3Var3.b() * 0.25f) + (fArr[5] * 0.5f) + (fArr[3] * 0.25f), (rh3Var3.a() * 0.5f) + (fArr[4] * 0.5f), (rh3Var3.b() * 0.5f) + (fArr[5] * 0.5f), rh3Var3.a(), rh3Var3.b());
            arrayListR2 = bn1.R(((b85) arrayList.get(0)).a.get(0), rh3VarC);
            arrayListR = bn1.R(rh3VarC2, ((b85) arrayList.get(0)).a.get(2));
        }
        int size = arrayList.size();
        if (size >= 0) {
            int i4 = 0;
            rh3Var = null;
            rh3Var2 = null;
            while (true) {
                if (i4 != 0 || arrayListR == null) {
                    c = c6;
                    if (i4 == this.a.size()) {
                        c2 = c7;
                        if (arrayListR2 == null) {
                            c3 = c8;
                            c4 = c9;
                            c5 = c10;
                            i = i3;
                            break;
                        }
                        list = arrayListR2;
                    } else {
                        list = ((b85) this.a.get(i4)).a;
                        c2 = c7;
                    }
                } else {
                    c = c6;
                    c2 = c7;
                    list = arrayListR;
                }
                int size2 = list.size();
                c3 = c8;
                int i5 = i3;
                while (i5 < size2) {
                    char c11 = c9;
                    rh3 rh3Var4 = (rh3) list.get(i5);
                    char c12 = c10;
                    float[] fArr2 = rh3Var4.a;
                    if (Math.abs(fArr2[i3] - rh3Var4.a()) >= 1.0E-4f || Math.abs(fArr2[c12] - rh3Var4.b()) >= 1.0E-4f) {
                        i2 = i3;
                        if (rh3Var2 != null) {
                            pw7VarW.add(rh3Var2);
                        }
                        if (rh3Var == null) {
                            rh3Var = rh3Var4;
                            rh3Var2 = rh3Var;
                        } else {
                            rh3Var2 = rh3Var4;
                        }
                    } else if (rh3Var2 != null) {
                        float[] fArr3 = rh3Var2.a;
                        i2 = i3;
                        float[] fArrCopyOf = Arrays.copyOf(fArr3, fArr3.length);
                        rh3 rh3Var5 = new rh3(fArrCopyOf);
                        fArrCopyOf[6] = rh3Var4.a();
                        fArrCopyOf[7] = rh3Var4.b();
                        rh3Var2 = rh3Var5;
                    } else {
                        i2 = i3;
                    }
                    i5++;
                    c10 = c12;
                    c9 = c11;
                    i3 = i2;
                }
                c4 = c9;
                c5 = c10;
                i = i3;
                if (i4 == size) {
                    break;
                }
                i4++;
                c6 = c;
                c7 = c2;
                c8 = c3;
                c10 = c5;
                c9 = c4;
                i3 = i;
            }
        } else {
            c = 5;
            c2 = 4;
            c3 = 3;
            c4 = 2;
            c5 = 1;
            i = 0;
            rh3Var = null;
            rh3Var2 = null;
        }
        if (rh3Var2 == null || rh3Var == null) {
            pw7VarW.add(ez1.c(p7b.a0(this.b), p7b.b0(this.b), p7b.a0(this.b), p7b.b0(this.b), p7b.a0(this.b), p7b.b0(this.b), p7b.a0(this.b), p7b.b0(this.b)));
        } else {
            float[] fArr4 = rh3Var2.a;
            float f5 = fArr4[i];
            float f6 = fArr4[c5];
            float f7 = fArr4[c4];
            float f8 = fArr4[c3];
            float f9 = fArr4[c2];
            float f10 = fArr4[c];
            float[] fArr5 = rh3Var.a;
            pw7VarW.add(ez1.c(f5, f6, f7, f8, f9, f10, fArr5[i], fArr5[c5]));
        }
        pw7 pw7VarN = bn1.n(pw7VarW);
        this.c = pw7VarN;
        Object obj = pw7VarN.get(pw7VarN.b() - 1);
        int iB = pw7VarN.b();
        int i6 = i;
        while (i6 < iB) {
            rh3 rh3Var6 = (rh3) this.c.get(i6);
            rh3 rh3Var7 = (rh3) obj;
            if (Math.abs(rh3Var6.a[i] - rh3Var7.a()) > 1.0E-4f || Math.abs(rh3Var6.a[c5] - rh3Var7.b()) > 1.0E-4f) {
                ds.i("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
                throw null;
            }
            i6++;
            obj = rh3Var6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lhd)) {
            return false;
        }
        return this.a.equals(((lhd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[RoundedPolygon. Cubics = ");
        sb.append(ql2.R0(this.c, null, null, null, null, 63));
        sb.append(" || Features = ");
        sb.append(ql2.R0(this.a, null, null, null, null, 63));
        sb.append(" || Center = (");
        long j = this.b;
        sb.append(p7b.a0(j));
        sb.append(", ");
        sb.append(p7b.b0(j));
        sb.append(")]");
        return sb.toString();
    }
}
