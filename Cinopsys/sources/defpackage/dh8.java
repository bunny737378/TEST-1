package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class dh8 extends b74 {
    public final int[] v;
    public final int[] w;
    public final gd3 x;
    public static final int[] y = {1732584193, -271733879, -1732584194, 271733878};
    public static final int[] z = {7, 12, 17, 22, 7, 12, 17, 22, 7, 12, 17, 22, 7, 12, 17, 22, 5, 9, 14, 20, 5, 9, 14, 20, 5, 9, 14, 20, 5, 9, 14, 20, 4, 11, 16, 23, 4, 11, 16, 23, 4, 11, 16, 23, 4, 11, 16, 23, 6, 10, 15, 21, 6, 10, 15, 21, 6, 10, 15, 21, 6, 10, 15, 21};
    public static final int[] A = {-680876936, -389564586, 606105819, -1044525330, -176418897, 1200080426, -1473231341, -45705983, 1770035416, -1958414417, -42063, -1990404162, 1804603682, -40341101, -1502002290, 1236535329, -165796510, -1069501632, 643717713, -373897302, -701558691, 38016083, -660478335, -405537848, 568446438, -1019803690, -187363961, 1163531501, -1444681467, -51403784, 1735328473, -1926607734, -378558, -2022574463, 1839030562, -35309556, -1530992060, 1272893353, -155497632, -1094730640, 681279174, -358537222, -722521979, 76029189, -640364487, -421815835, 530742520, -995338651, -198630844, 1126891415, -1416354905, -57434055, 1700485571, -1894986606, -1051523, -2054922799, 1873313359, -30611744, -1560198380, 1309151649, -145523070, -1120210379, 718787259, -343485551};

    public dh8(dh8 dh8Var) {
        super(dh8Var);
        int[] iArr = dh8Var.v;
        this.v = Arrays.copyOf(iArr, iArr.length);
        int[] iArr2 = dh8Var.w;
        this.w = Arrays.copyOf(iArr2, iArr2.length);
        gd3 gd3Var = dh8Var.x;
        gd3Var.getClass();
        this.x = new gd3(gd3Var);
    }

    @Override // defpackage.b74
    public final void a(int i, byte[] bArr) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int i2;
        int i3;
        bArr.getClass();
        int[] iArr4 = this.w;
        boolean z2 = false;
        int i4 = iArr4[0];
        boolean z3 = true;
        int i5 = iArr4[1];
        char c = 2;
        int i6 = iArr4[2];
        int i7 = i4;
        int i8 = iArr4[3];
        int i9 = i6;
        int i10 = i5;
        int i11 = 0;
        while (true) {
            iArr = A;
            iArr2 = z;
            iArr3 = this.v;
            if (i11 >= 16) {
                break;
            }
            int i12 = (i11 << 2) + i;
            boolean z4 = z2;
            int i13 = (bArr[i12] & 255) | ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12 + 2] & 255) << 16) | (bArr[i12 + 3] << 24);
            iArr3[i11] = i13;
            int iRotateLeft = Integer.rotateLeft(((i10 & i9) | ((~i10) & i8)) + i7 + iArr[i11] + i13, iArr2[i11]) + i10;
            i11++;
            i7 = i8;
            i8 = i9;
            i9 = i10;
            i10 = iRotateLeft;
            z2 = z4;
            z3 = z3;
            c = c;
        }
        boolean z5 = z2;
        boolean z6 = z3;
        char c2 = c;
        int i14 = 16;
        while (true) {
            i2 = 32;
            if (i14 >= 32) {
                break;
            }
            int iRotateLeft2 = Integer.rotateLeft(((i8 & i10) | ((~i8) & i9)) + i7 + iArr[i14] + iArr3[((i14 * 5) + 1) % 16], iArr2[i14]) + i10;
            i14++;
            i7 = i8;
            i8 = i9;
            i9 = i10;
            i10 = iRotateLeft2;
        }
        int i15 = i8;
        int i16 = i9;
        while (true) {
            i3 = 48;
            if (i2 >= 48) {
                break;
            }
            int iRotateLeft3 = Integer.rotateLeft(((i10 ^ i16) ^ i15) + i7 + iArr[i2] + iArr3[((i2 * 3) + 5) % 16], iArr2[i2]) + i10;
            i2++;
            i7 = i15;
            i15 = i16;
            i16 = i10;
            i10 = iRotateLeft3;
        }
        int i17 = i16;
        int i18 = i10;
        while (i3 < 64) {
            int iRotateLeft4 = Integer.rotateLeft((((~i15) | i18) ^ i17) + i7 + iArr[i3] + iArr3[(i3 * 7) % 16], iArr2[i3]) + i18;
            i3++;
            i7 = i15;
            i15 = i17;
            i17 = i18;
            i18 = iRotateLeft4;
        }
        iArr4[z5 ? 1 : 0] = iArr4[z5 ? 1 : 0] + i7;
        iArr4[z6 ? 1 : 0] = iArr4[z6 ? 1 : 0] + i18;
        iArr4[c2] = iArr4[c2] + i17;
        iArr4[3] = iArr4[3] + i15;
        gd3 gd3Var = this.x;
        int i19 = gd3Var.b + 64;
        gd3Var.b = i19;
        if (i19 == 0) {
            gd3Var.c++;
        }
    }

    @Override // defpackage.b74
    public final Object b() {
        return new dh8(this);
    }

    @Override // defpackage.b74
    public final void c(byte[] bArr, int i, byte[] bArr2, int i2) {
        bArr2.getClass();
        gd3 gd3Var = this.x;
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
        fq4 fq4Var = fq4.j;
        fq4Var.o0(bArr2, i6, 56);
        fq4Var.o0(bArr2, i7, 60);
        a(0, bArr2);
        for (int i8 : this.w) {
            bArr[i] = (byte) i8;
            bArr[i + 1] = (byte) (i8 >>> 8);
            bArr[i + 2] = (byte) (i8 >>> 16);
            bArr[i + 3] = (byte) (i8 >>> 24);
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
        ze0.I0(0, 0, 6, this.v);
        ze0.C0(0, 0, 14, y, this.w);
        gd3 gd3Var = this.x;
        gd3Var.b = 0;
        gd3Var.c = 0;
    }

    public dh8() {
        super("MD5", 16);
        this.v = new int[16];
        this.w = Arrays.copyOf(y, 4);
        this.x = new gd3();
    }
}
