package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class sf5 {
    public final nl9 a;
    public final oki[] b;
    public final int c;
    public long[] d;
    public int e;

    public sf5(nl9 nl9Var, oki[] okiVarArr, int i) {
        this.a = nl9Var;
        this.b = okiVarArr;
        this.c = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final qv4 a() {
        int i = this.c;
        int[] iArr = new int[i];
        Object[] objArr = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = i2;
        }
        ml9 ml9Var = new ml9();
        as4.W(iArr, this.a, this.b, new ml9(), new ml9(), 0, i - 1);
        int i3 = 0;
        int iB = 0;
        int i4 = 0;
        while (i3 < i) {
            int iC = c(iArr[i3], 0, ml9Var);
            i4++;
            int i5 = i3;
            while (i5 < i && c(iArr[i5], 0, ml9Var) == iC) {
                i5++;
            }
            int i6 = i5;
            iB += b(iArr, i3, i6, 1, ml9Var);
            i3 = i6;
        }
        ml9 ml9Var2 = ml9Var;
        this.d = new long[iB];
        this.e = 0;
        if (i == 0) {
            return new qv4(new long[0], new int[0], new int[0], new int[0], new int[0]);
        }
        int[] iArr2 = new int[i4];
        int[] iArr3 = new int[i4];
        ztk ztkVar = new ztk((byte) 23, (boolean) (objArr == true ? 1 : 0));
        ztkVar.t = new int[1024];
        int i7 = 0;
        int i8 = 0;
        while (i7 < i) {
            int iC2 = c(iArr[i7], 0, ml9Var2);
            iArr2[i8] = iC2;
            int i9 = i7;
            while (i9 < i && c(iArr[i9], 0, ml9Var2) == iC2) {
                i9++;
            }
            int i10 = i9;
            ml9 ml9Var3 = ml9Var2;
            ml9Var2 = ml9Var3;
            iArr3[i8] = d(iArr, i7, i10, 1, 0, ml9Var3, ztkVar);
            i8++;
            i7 = i10;
        }
        int iMax = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            int i12 = iArr2[i11];
            if (i12 >= 127744 && i12 <= 131071) {
                iMax = Math.max(iMax, i12);
            }
        }
        int i13 = iMax >= 127744 ? iMax - 127743 : 0;
        int[] iArr4 = new int[i13];
        Arrays.fill(iArr4, -1);
        int[] iArr5 = new int[448];
        Arrays.fill(iArr5, -1);
        int i14 = 0;
        for (int i15 = 0; i15 < i4; i15++) {
            int i16 = iArr2[i15];
            int i17 = i16 - 127744;
            Object[] objArr2 = i17 >= 0 && i17 < i13;
            int i18 = i16 - 9728;
            boolean z = i18 >= 0 && i18 < 448;
            if (objArr2 == false && !z) {
                i14++;
            }
        }
        int[] iArr6 = new int[i14];
        int[] iArr7 = new int[i14];
        int i19 = 0;
        for (int i20 = 0; i20 < i4; i20++) {
            int i21 = iArr2[i20];
            int i22 = iArr3[i20];
            int i23 = i21 - 127744;
            if (i23 < 0 || i23 >= i13) {
                int i24 = i21 - 9728;
                if (i24 < 0 || i24 >= 448) {
                    iArr6[i19] = i21;
                    iArr7[i19] = i22;
                    i19++;
                } else {
                    iArr5[i24] = i22;
                }
            } else {
                iArr4[i23] = i22;
            }
        }
        return new qv4(this.d, iArr4, iArr5, iArr6, iArr7);
    }

    public final int b(int[] iArr, int i, int i2, int i3, ml9 ml9Var) {
        int iF;
        oki okiVar;
        int i4 = iArr[i];
        if (i4 >= this.c || (okiVar = this.b[i4]) == null) {
            this.a.d(ml9Var, i4);
            iF = ml9Var.f();
        } else {
            iF = okiVar.a().f();
        }
        if (iF == i3) {
            i++;
        }
        int iB = 1;
        if (i >= i2) {
            return 1;
        }
        int i5 = i;
        while (i5 < i2) {
            int iC = this.c(iArr[i5], i3, ml9Var);
            int i6 = iB + 1;
            int i7 = i5;
            while (i7 < i2 && this.c(iArr[i7], i3, ml9Var) == iC) {
                i7++;
            }
            sf5 sf5Var = this;
            iB = i6 + sf5Var.b(iArr, i5, i7, i3 + 1, ml9Var);
            this = sf5Var;
            i5 = i7;
        }
        return iB;
    }

    public final int c(int i, int i2, ml9 ml9Var) {
        oki okiVar;
        if (i < this.c && (okiVar = this.b[i]) != null) {
            return okiVar.a().d(i2);
        }
        this.a.d(ml9Var, i);
        return ml9Var.d(i2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:55:0x012b  */
    public final int d(int[] iArr, int i, int i2, int i3, int i4, ml9 ml9Var, ztk ztkVar) {
        int iF;
        int i5;
        int i6;
        char c;
        short s;
        long j;
        oki okiVar;
        oki okiVar2;
        oki okiVar3;
        int i7 = iArr[i];
        nl9 nl9Var = this.a;
        oki[] okiVarArr = this.b;
        int i8 = this.c;
        if (i7 >= i8 || (okiVar3 = okiVarArr[i7]) == null) {
            nl9Var.d(ml9Var, i7);
            iF = ml9Var.f();
        } else {
            iF = okiVar3.a().f();
        }
        if (iF == i3) {
            i5 = iArr[i];
            i6 = i + 1;
        } else {
            i5 = -1;
            i6 = i;
        }
        int i9 = i5;
        int i10 = 0;
        while (i6 < i2) {
            int iC = c(iArr[i6], i3, ml9Var);
            int i11 = i4 + (i10 << 2);
            int i12 = i11 + 4;
            int[] iArrCopyOf = (int[]) ztkVar.t;
            if (i12 > iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf((int[]) ztkVar.t, Math.max(iArrCopyOf.length << 1, i12));
                ztkVar.t = iArrCopyOf;
            }
            iArrCopyOf[i11] = iC;
            iArrCopyOf[i11 + 1] = i6;
            while (i6 < i2 && c(iArr[i6], i3, ml9Var) == iC) {
                i6++;
            }
            ((int[]) ztkVar.t)[i11 + 2] = i6;
            i10++;
        }
        int i13 = i4 + (i10 << 2);
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = i4 + (i14 << 2);
            int[] iArr2 = (int[]) ztkVar.t;
            ((int[]) ztkVar.t)[i15 + 3] = d(iArr, iArr2[i15 + 1], iArr2[i15 + 2], i3 + 1, i13, ml9Var, ztkVar);
        }
        if (i9 >= 65534) {
            ds.r(tb2.k(i9, "MetadataRepo dataIndex overflow: ", ". Flat Trie serialization supports at most 65,534 emojis."));
            return 0;
        }
        int i16 = this.e;
        long j2 = (((long) (i9 + 1)) << 16) | ((long) (65535 & i10));
        if (i9 >= 0) {
            if (i9 >= i8 || (okiVar2 = okiVarArr[i9]) == null) {
                nl9Var.d(ml9Var, i9);
                int iA = ml9Var.a(10);
                if (iA != 0) {
                    s = ((ByteBuffer) ml9Var.v).getShort(iA + ml9Var.q);
                } else {
                    s = 0;
                }
            } else {
                ml9 ml9VarA = okiVar2.a();
                int iA2 = ml9VarA.a(10);
                if (iA2 != 0) {
                    s = ((ByteBuffer) ml9VarA.v).getShort(iA2 + ml9VarA.q);
                } else {
                    s = 0;
                }
            }
            c = ' ';
            long j3 = s;
            if (i9 >= i8 || (okiVar = okiVarArr[i9]) == null) {
                nl9Var.d(ml9Var, i9);
                int iA3 = ml9Var.a(6);
                if (iA3 == 0 || ((ByteBuffer) ml9Var.v).get(iA3 + ml9Var.q) == 0) {
                    j = 0;
                } else {
                    j = 1;
                }
            } else {
                ml9 ml9VarA2 = okiVar.a();
                int iA4 = ml9VarA2.a(6);
                if (iA4 == 0 || ((ByteBuffer) ml9VarA2.v).get(iA4 + ml9VarA2.q) == 0) {
                    j = 0;
                } else {
                    j = 1;
                }
            }
            j2 = j2 | ((j3 & 65535) << 32) | (j << 48);
        } else {
            c = ' ';
        }
        long[] jArr = this.d;
        int i17 = this.e;
        this.e = i17 + 1;
        jArr[i17] = j2;
        for (int i18 = 0; i18 < i10; i18++) {
            int i19 = i4 + (i18 << 2);
            int[] iArr3 = (int[]) ztkVar.t;
            long j4 = (((long) iArr3[i19]) << c) | (((long) iArr3[i19 + 3]) & 4294967295L);
            long[] jArr2 = this.d;
            int i20 = this.e;
            this.e = i20 + 1;
            jArr2[i20] = j4;
        }
        return i16;
    }
}
