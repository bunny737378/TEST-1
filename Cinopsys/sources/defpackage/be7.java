package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class be7 implements vk4 {
    public final ae7 a;

    public be7(ae7 ae7Var) {
        this.a = ae7Var;
    }

    @Override // defpackage.vk4, defpackage.b30
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final kxi a(zji zjiVar) {
        int[] iArr;
        Object[] objArr;
        ae7 ae7Var = this.a;
        a3a a3aVar = ae7Var.b;
        z2a z2aVar = new z2a(a3aVar.e + 2);
        a3a a3aVar2 = new a3a(a3aVar.e);
        int[] iArr2 = a3aVar.b;
        Object[] objArr2 = a3aVar.c;
        long[] jArr = a3aVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr2[i5];
                            zd7 zd7Var = (zd7) objArr2[i5];
                            z2aVar.a(i6);
                            a3aVar2.j(i6, new jxi((j30) zjiVar.a.j(zd7Var.a), zd7Var.b));
                        }
                        j >>= i2;
                        i4++;
                        i2 = i2;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i3 != i2) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i == length) {
                    break;
                }
                i++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!a3aVar.a(0)) {
            int i7 = z2aVar.b;
            if (i7 < 0) {
                p7b.p0("Index must be between 0 and size");
                throw null;
            }
            z2aVar.b(i7 + 1);
            int[] iArr3 = z2aVar.a;
            int i8 = z2aVar.b;
            if (i8 != 0) {
                ze0.y0(1, 0, i8, iArr3, iArr3);
            }
            iArr3[0] = 0;
            z2aVar.b++;
        }
        if (!a3aVar.a(ae7Var.a)) {
            z2aVar.a(ae7Var.a);
        }
        int i9 = z2aVar.b;
        if (i9 != 0) {
            int[] iArr4 = z2aVar.a;
            iArr4.getClass();
            Arrays.sort(iArr4, 0, i9);
        }
        return new kxi(z2aVar, a3aVar2, ae7Var.a, ol4.d);
    }
}
