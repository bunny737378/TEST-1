package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mi1 extends b74 {
    public static final int[] z = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    public final int[] v;
    public final int[] w;
    public final int[] x;
    public final gd3 y;

    public mi1(ajd ajdVar) {
        super(ajdVar);
        this.v = ajdVar.v;
        int[] iArr = ajdVar.w;
        this.w = Arrays.copyOf(iArr, iArr.length);
        int[] iArr2 = ajdVar.x;
        this.x = Arrays.copyOf(iArr2, iArr2.length);
        gd3 gd3Var = ajdVar.y;
        gd3Var.getClass();
        this.y = new gd3(gd3Var);
    }

    @Override // defpackage.b74
    public final void a(int i, byte[] bArr) {
        int i2;
        bArr.getClass();
        int i3 = i + 64;
        int[] iArr = this.w;
        iArr.getClass();
        boolean z2 = false;
        int i4 = i;
        int i5 = 0;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            iArr[i5] = (bArr[i4] << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8) | (bArr[i4 + 3] & 255);
            i4 += 4;
            i5++;
        }
        for (i2 = 16; i2 < 64; i2++) {
            int i6 = iArr[i2 - 15];
            int i7 = iArr[i2 - 2];
            iArr[i2] = lra.e(iArr[i2 - 16], (((i6 >>> 7) | (i6 << 25)) ^ ((i6 >>> 18) | (i6 << 14))) ^ (i6 >>> 3), iArr[i2 - 7], (((i7 >>> 17) | (i7 << 15)) ^ ((i7 >>> 19) | (i7 << 13))) ^ (i7 >>> 10));
        }
        int[] iArr2 = this.x;
        int i8 = iArr2[0];
        int i9 = iArr2[1];
        int i10 = iArr2[2];
        int i11 = iArr2[3];
        int i12 = iArr2[4];
        int i13 = iArr2[5];
        int i14 = iArr2[6];
        int i15 = iArr2[7];
        int i16 = 0;
        while (i16 < 64) {
            boolean z3 = z2;
            int i17 = i15 + ((((i12 >>> 6) | (i12 << 26)) ^ ((i12 >>> 11) | (i12 << 21))) ^ ((i12 >>> 25) | (i12 << 7))) + ((i12 & i13) ^ ((~i12) & i14)) + z[i16] + iArr[i16];
            int i18 = i11 + i17;
            int i19 = i17 + ((((i8 >>> 2) | (i8 << 30)) ^ ((i8 >>> 13) | (i8 << 19))) ^ ((i8 >>> 22) | (i8 << 10))) + (((i8 & i9) ^ (i8 & i10)) ^ (i9 & i10));
            i16++;
            int i20 = i9;
            i9 = i8;
            i8 = i19;
            i11 = i10;
            i10 = i20;
            i15 = i14;
            i14 = i13;
            i13 = i12;
            i12 = i18;
            z2 = z3;
        }
        boolean z4 = z2;
        iArr2[z4 ? 1 : 0] = iArr2[z4 ? 1 : 0] + i8;
        iArr2[1] = iArr2[1] + i9;
        iArr2[2] = iArr2[2] + i10;
        iArr2[3] = iArr2[3] + i11;
        iArr2[4] = iArr2[4] + i12;
        iArr2[5] = iArr2[5] + i13;
        iArr2[6] = iArr2[6] + i14;
        iArr2[7] = iArr2[7] + i15;
        gd3 gd3Var = this.y;
        int i21 = gd3Var.b + 64;
        gd3Var.b = i21;
        if (i21 == 0) {
            gd3Var.c++;
        }
    }

    @Override // defpackage.b74
    public final void c(byte[] bArr, int i, byte[] bArr2, int i2) {
        bArr2.getClass();
        gd3 gd3Var = this.y;
        int i3 = gd3Var.b;
        int i4 = gd3Var.c;
        boolean z2 = i3 < 0;
        int i5 = i3 + i2;
        if (z2 && i5 >= 0) {
            i4++;
        }
        int i6 = i5 << 3;
        int i7 = (i4 << 3) | (i5 >>> 29);
        bArr2[i2] = -128;
        if (i2 + 1 > 56) {
            a(0, bArr2);
            Arrays.fill(bArr2, 0, 56, (byte) 0);
        }
        eq4 eq4Var = eq4.j;
        eq4Var.o0(bArr2, i7, 56);
        eq4Var.o0(bArr2, i6, 60);
        a(0, bArr2);
        int i8 = this.q / 4;
        int[] iArr = this.x;
        iArr.getClass();
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = iArr[i9];
            bArr[i] = (byte) (i10 >>> 24);
            bArr[i + 1] = (byte) (i10 >>> 16);
            bArr[i + 2] = (byte) (i10 >>> 8);
            bArr[i + 3] = (byte) i10;
            i += 4;
        }
    }

    @Override // defpackage.b74
    public final byte[] d(int i, byte[] bArr) {
        bArr.getClass();
        byte[] bArr2 = new byte[this.q];
        c(bArr2, 0, bArr, i);
        return bArr2;
    }

    @Override // defpackage.b74
    public final void e() {
        ze0.I0(0, 0, 6, this.w);
        ze0.C0(0, 0, 14, this.v, this.x);
        gd3 gd3Var = this.y;
        gd3Var.b = 0;
        gd3Var.c = 0;
    }

    public mi1(int[] iArr) {
        super("SHA-256", 32);
        this.v = iArr;
        this.w = new int[64];
        this.x = Arrays.copyOf(iArr, iArr.length);
        this.y = new gd3();
    }
}
