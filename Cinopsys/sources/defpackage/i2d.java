package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i2d implements Map, Serializable {
    public static final i2d A;
    public static final i2d z;
    public final /* synthetic */ byte q;
    public final transient Object t;
    public final transient Object[] u;
    public final transient int v;
    public transient AbstractCollection w;
    public transient AbstractCollection x;
    public transient AbstractCollection y;

    static {
        int i = 0;
        Object obj = null;
        z = new i2d(obj, new Object[0], i, (byte) 0);
        A = new i2d(obj, new Object[0], i, (byte) 1);
    }

    public /* synthetic */ i2d(Object obj, Object[] objArr, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = objArr;
        this.v = i;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b0 A[PHI: r5 r16 r17
      0x00b0: PHI (r5v6 ??) = (r5v2 ??), (r5v4 short[]), (r5v8 ??) binds: [B:66:0x0170, B:50:0x0110, B:32:0x00a4] A[DONT_GENERATE, DONT_INLINE]
      0x00b0: PHI (r16v1 int) = (r16v0 int), (r16v0 int), (r16v3 int) binds: [B:66:0x0170, B:50:0x0110, B:32:0x00a4] A[DONT_GENERATE, DONT_INLINE]
      0x00b0: PHI (r17v1 char) = (r17v0 char), (r17v0 char), (r17v3 char) binds: [B:66:0x0170, B:50:0x0110, B:32:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static i2d a(int i, Object[] objArr, px6 px6Var) {
        int i2;
        char c;
        short[] sArr;
        ?? r6;
        int i3;
        int i4 = i;
        Object[] objArrCopyOf = objArr;
        if (i4 == 0) {
            return z;
        }
        ox6 ox6Var = null;
        ?? r3 = 0;
        ox6 ox6Var2 = null;
        ox6 ox6Var3 = null;
        byte b = 0;
        int i5 = 1;
        if (i4 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new i2d(ox6Var, objArrCopyOf, i5, b);
        }
        qgl.z(i4, objArrCopyOf.length >> 1);
        int iM = rx6.m(i4);
        if (i4 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            i2 = 1;
            c = 2;
        } else {
            int i6 = iM - 1;
            byte b2 = -1;
            if (iM <= 128) {
                byte[] bArr = new byte[iM];
                Arrays.fill(bArr, (byte) -1);
                int i7 = 0;
                int i8 = 0;
                while (i7 < i4) {
                    int i9 = i7 << 1;
                    int i10 = i8 << 1;
                    Object obj = objArrCopyOf[i9];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i9 ^ i5];
                    Objects.requireNonNull(obj2);
                    int iF0 = bf3.f0(obj.hashCode());
                    while (true) {
                        int i11 = iF0 & i6;
                        i3 = i5;
                        int i12 = bArr[i11] & 255;
                        if (i12 == 255) {
                            bArr[i11] = (byte) i10;
                            if (i8 < i7) {
                                objArrCopyOf[i10] = obj;
                                objArrCopyOf[i10 ^ 1] = obj2;
                            }
                            i8++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i12 == true ? 1 : 0])) {
                            int i13 = ~i12;
                            Object obj3 = objArrCopyOf[i13 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            ox6Var2 = new ox6(obj, obj2, obj3);
                            objArrCopyOf[i13 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iF0 = i11 + 1;
                        i5 = i3;
                    }
                    i7++;
                    i5 = i3;
                }
                i2 = i5;
                c = 2;
                r6 = bArr;
                if (i8 == i4) {
                    r3 = r6;
                } else {
                    sArr = new Object[3];
                    sArr[0] = bArr;
                    sArr[i2] = Integer.valueOf(i8);
                    sArr[2] = ox6Var2;
                    r3 = sArr;
                }
            } else {
                i2 = 1;
                c = 2;
                if (iM <= 32768) {
                    sArr = new short[iM];
                    Arrays.fill(sArr, (short) -1);
                    int i14 = 0;
                    for (int i15 = 0; i15 < i4; i15++) {
                        int i16 = i15 << 1;
                        int i17 = i14 << 1;
                        Object obj4 = objArrCopyOf[i16];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i16 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iF1 = bf3.f0(obj4.hashCode());
                        while (true) {
                            int i18 = iF1 & i6;
                            int i19 = sArr[i18] & 65535;
                            if (i19 == 65535) {
                                sArr[i18] = (short) i17;
                                if (i14 < i15) {
                                    objArrCopyOf[i17] = obj4;
                                    objArrCopyOf[i17 ^ 1] = obj5;
                                }
                                i14++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[i19 == true ? 1 : 0])) {
                                int i20 = ~i19;
                                Object obj6 = objArrCopyOf[i20 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                ox6Var3 = new ox6(obj4, obj5, obj6);
                                objArrCopyOf[i20 == true ? 1 : 0] = obj5;
                                break;
                            }
                            iF1 = i18 + 1;
                        }
                    }
                    if (i14 != i4) {
                        r6 = new Object[]{sArr, Integer.valueOf(i14), ox6Var3};
                        r3 = r6;
                    } else {
                        r3 = sArr;
                    }
                } else {
                    sArr = new int[iM];
                    Arrays.fill((int[]) sArr, -1);
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i4) {
                        int i23 = i21 << 1;
                        int i24 = i22 << 1;
                        Object obj7 = objArrCopyOf[i23];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i23 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iF2 = bf3.f0(obj7.hashCode());
                        while (true) {
                            int i25 = iF2 & i6;
                            ?? r15 = sArr[i25];
                            if (r15 == b2) {
                                sArr[i25] = i24;
                                if (i22 < i21) {
                                    objArrCopyOf[i24] = obj7;
                                    objArrCopyOf[i24 ^ 1] = obj8;
                                }
                                i22++;
                                break;
                            }
                            if (obj7.equals(objArrCopyOf[r15])) {
                                int i26 = r15 ^ 1;
                                Object obj9 = objArrCopyOf[i26 == true ? 1 : 0];
                                Objects.requireNonNull(obj9);
                                ox6Var = new ox6(obj7, obj8, obj9);
                                objArrCopyOf[i26 == true ? 1 : 0] = obj8;
                                break;
                            }
                            iF2 = i25 + 1;
                            b2 = -1;
                        }
                        i21++;
                        b2 = -1;
                    }
                    if (i22 == i4) {
                        r3 = sArr;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i22), ox6Var};
                        r3 = r6;
                    }
                }
            }
        }
        boolean z2 = r3 instanceof Object[];
        ?? r4 = r3;
        if (z2) {
            Object[] objArr2 = (Object[]) r3;
            ox6 ox6Var4 = (ox6) objArr2[c];
            if (px6Var == null) {
                throw ox6Var4.a();
            }
            px6Var.d = ox6Var4;
            Object obj10 = objArr2[0];
            int iIntValue = ((Integer) objArr2[i2]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue << 1);
            r4 = obj10;
            i4 = iIntValue;
        }
        return new i2d(r4, objArrCopyOf, i4, b);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[PHI: r4 r16 r17
      0x00b1: PHI (r4v6 ??) = (r4v2 ??), (r4v4 short[]), (r4v8 ??) binds: [B:66:0x0171, B:50:0x0111, B:32:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r16v1 boolean) = (r16v0 boolean), (r16v0 boolean), (r16v3 boolean) binds: [B:66:0x0171, B:50:0x0111, B:32:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x00b1: PHI (r17v1 char) = (r17v0 char), (r17v0 char), (r17v3 char) binds: [B:66:0x0171, B:50:0x0111, B:32:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static i2d c(int i, Object[] objArr, iv ivVar) {
        boolean z2;
        char c;
        short[] sArr;
        boolean z3;
        ?? r6;
        boolean z4;
        ?? r16;
        int i2 = i;
        Object[] objArrCopyOf = objArr;
        if (i2 == 0) {
            return A;
        }
        ruk rukVar = null;
        ?? r3 = 0;
        ruk rukVar2 = null;
        ruk rukVar3 = null;
        boolean z5 = false;
        byte b = 1;
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new i2d(rukVar, objArrCopyOf, b, b);
        }
        tl8.Z(i2, objArrCopyOf.length >> 1);
        int iL = wuk.l(i2);
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            r16 = 0;
            i2 = 1;
            c = 2;
        } else {
            int i3 = iL - 1;
            byte b2 = -1;
            if (iL <= 128) {
                byte[] bArr = new byte[iL];
                Arrays.fill(bArr, (byte) -1);
                int i4 = 0;
                int i5 = 0;
                while (i4 < i2) {
                    int i6 = i5 << 1;
                    int i7 = i4 << 1;
                    Object obj = objArrCopyOf[i7];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i7 ^ 1];
                    Objects.requireNonNull(obj2);
                    int iR0 = ayc.r0(obj.hashCode());
                    while (true) {
                        int i8 = iR0 & i3;
                        z4 = z5;
                        int i9 = bArr[i8] & 255;
                        if (i9 == 255) {
                            bArr[i8] = (byte) i6;
                            if (i5 < i4) {
                                objArrCopyOf[i6] = obj;
                                objArrCopyOf[i6 ^ 1] = obj2;
                            }
                            i5++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i9 == true ? 1 : 0])) {
                            int i10 = ~i9;
                            Object obj3 = objArrCopyOf[i10 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            rukVar2 = new ruk(obj, obj2, obj3);
                            objArrCopyOf[i10 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iR0 = i8 + 1;
                        z5 = z4;
                    }
                    i4++;
                    z5 = z4;
                }
                z2 = z5;
                c = 2;
                r6 = bArr;
                z3 = z2;
                if (i5 == i2) {
                    r3 = r6;
                    r16 = z3;
                } else {
                    sArr = new Object[3];
                    sArr[z2 ? 1 : 0] = bArr;
                    sArr[1] = Integer.valueOf(i5);
                    sArr[2] = rukVar2;
                    r3 = sArr;
                    r16 = z2;
                }
            } else {
                z2 = false;
                c = 2;
                if (iL <= 32768) {
                    sArr = new short[iL];
                    Arrays.fill(sArr, (short) -1);
                    int i11 = 0;
                    for (int i12 = 0; i12 < i2; i12++) {
                        int i13 = i11 << 1;
                        int i14 = i12 << 1;
                        Object obj4 = objArrCopyOf[i14];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i14 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iR1 = ayc.r0(obj4.hashCode());
                        while (true) {
                            int i15 = iR1 & i3;
                            char c2 = (char) sArr[i15];
                            if (c2 == 65535) {
                                sArr[i15] = (short) i13;
                                if (i11 < i12) {
                                    objArrCopyOf[i13] = obj4;
                                    objArrCopyOf[i13 ^ 1] = obj5;
                                }
                                i11++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c2])) {
                                int i16 = c2 ^ 1;
                                Object obj6 = objArrCopyOf[i16 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                rukVar3 = new ruk(obj4, obj5, obj6);
                                objArrCopyOf[i16 == true ? 1 : 0] = obj5;
                                break;
                            }
                            iR1 = i15 + 1;
                        }
                    }
                    if (i11 != i2) {
                        r6 = new Object[]{sArr, Integer.valueOf(i11), rukVar3};
                        z3 = z2;
                        r3 = r6;
                        r16 = z3;
                    } else {
                        r3 = sArr;
                        r16 = z2;
                    }
                } else {
                    sArr = new int[iL];
                    Arrays.fill((int[]) sArr, -1);
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < i2) {
                        int i19 = i18 << 1;
                        int i20 = i17 << 1;
                        Object obj7 = objArrCopyOf[i20];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i20 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iR2 = ayc.r0(obj7.hashCode());
                        while (true) {
                            int i21 = iR2 & i3;
                            ?? r15 = sArr[i21];
                            if (r15 == b2) {
                                sArr[i21] = i19;
                                if (i18 < i17) {
                                    objArrCopyOf[i19] = obj7;
                                    objArrCopyOf[i19 ^ 1] = obj8;
                                }
                                i18++;
                                break;
                            }
                            if (obj7.equals(objArrCopyOf[r15])) {
                                int i22 = r15 ^ 1;
                                Object obj9 = objArrCopyOf[i22 == true ? 1 : 0];
                                Objects.requireNonNull(obj9);
                                rukVar = new ruk(obj7, obj8, obj9);
                                objArrCopyOf[i22 == true ? 1 : 0] = obj8;
                                break;
                            }
                            iR2 = i21 + 1;
                            b2 = -1;
                        }
                        i17++;
                        b2 = -1;
                    }
                    if (i18 == i2) {
                        r3 = sArr;
                        r16 = z2;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i18), rukVar};
                        z3 = z2;
                        r3 = r6;
                        r16 = z3;
                    }
                }
            }
        }
        boolean z6 = r3 instanceof Object[];
        ?? r4 = r3;
        if (z6) {
            Object[] objArr2 = (Object[]) r3;
            ruk rukVar4 = (ruk) objArr2[c];
            if (ivVar == null) {
                throw rukVar4.a();
            }
            ivVar.c = rukVar4;
            Object obj10 = objArr2[r16];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue << 1);
            r4 = obj10;
            i2 = iIntValue;
        }
        return new i2d(r4, objArrCopyOf, i2, b);
    }

    public final rx6 b() {
        f2d f2dVar = (f2d) this.w;
        if (f2dVar != null) {
            return f2dVar;
        }
        f2d f2dVar2 = new f2d(this, this.u, this.v);
        this.w = f2dVar2;
        return f2dVar2;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.q) {
            case 0:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.q) {
            case 0:
                h2d h2dVar = (h2d) this.y;
                if (h2dVar == null) {
                    h2dVar = new h2d(this.u, 1, this.v);
                    this.y = h2dVar;
                }
                return h2dVar.contains(obj);
            default:
                hvk hvkVar = (hvk) this.y;
                if (hvkVar == null) {
                    hvkVar = new hvk(this.u, 1, this.v);
                    this.y = hvkVar;
                }
                return hvkVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.q) {
            case 0:
                f2d f2dVar = (f2d) this.w;
                if (f2dVar != null) {
                    return f2dVar;
                }
                f2d f2dVar2 = new f2d(this, this.u, this.v);
                this.w = f2dVar2;
                return f2dVar2;
            default:
                dvk dvkVar = (dvk) this.w;
                if (dvkVar != null) {
                    return dvkVar;
                }
                dvk dvkVar2 = new dvk(this, this.u, this.v);
                this.w = dvkVar2;
                return dvkVar2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.q) {
            case 0:
                return k2a.A(this, obj);
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0114  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        byte b = this.q;
        Object obj4 = this.t;
        Object[] objArr = this.u;
        int i = this.v;
        switch (b) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else if (i == 1) {
                    Object obj5 = objArr[0];
                    Objects.requireNonNull(obj5);
                    if (obj5.equals(obj)) {
                        obj2 = objArr[1];
                        Objects.requireNonNull(obj2);
                    } else {
                        obj2 = null;
                    }
                } else if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iF0 = bf3.f0(obj.hashCode());
                    while (true) {
                        int i2 = iF0 & length;
                        int i3 = bArr[i2] & 255;
                        if (i3 != 255) {
                            if (obj.equals(objArr[i3])) {
                                obj2 = objArr[i3 ^ 1];
                            } else {
                                iF0 = i2 + 1;
                            }
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iF1 = bf3.f0(obj.hashCode());
                    while (true) {
                        int i4 = iF1 & length2;
                        int i5 = sArr[i4] & 65535;
                        if (i5 != 65535) {
                            if (obj.equals(objArr[i5])) {
                                obj2 = objArr[i5 ^ 1];
                            } else {
                                iF1 = i4 + 1;
                            }
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iF2 = bf3.f0(obj.hashCode());
                    while (true) {
                        int i6 = iF2 & length3;
                        int i7 = iArr[i6];
                        if (i7 != -1) {
                            if (obj.equals(objArr[i7])) {
                                obj2 = objArr[i7 ^ 1];
                            } else {
                                iF2 = i6 + 1;
                            }
                        }
                    }
                    obj2 = null;
                }
                if (obj2 != null) {
                    return obj2;
                }
                return null;
            default:
                if (obj == null) {
                    obj3 = null;
                } else if (i == 1) {
                    Object obj6 = objArr[0];
                    Objects.requireNonNull(obj6);
                    if (obj6.equals(obj)) {
                        obj3 = objArr[1];
                        Objects.requireNonNull(obj3);
                    } else {
                        obj3 = null;
                    }
                } else if (obj4 == null) {
                    obj3 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj4;
                    int length4 = bArr2.length - 1;
                    int iR0 = ayc.r0(obj.hashCode());
                    while (true) {
                        int i8 = iR0 & length4;
                        int i9 = bArr2[i8] & 255;
                        if (i9 == 255) {
                            obj3 = null;
                        } else if (obj.equals(objArr[i9])) {
                            obj3 = objArr[i9 ^ 1];
                        } else {
                            iR0 = i8 + 1;
                        }
                    }
                } else if (obj4 instanceof short[]) {
                    short[] sArr2 = (short[]) obj4;
                    int length5 = sArr2.length - 1;
                    int iR1 = ayc.r0(obj.hashCode());
                    while (true) {
                        int i10 = iR1 & length5;
                        char c = (char) sArr2[i10];
                        if (c != 65535) {
                            if (obj.equals(objArr[c])) {
                                obj3 = objArr[c ^ 1];
                            } else {
                                iR1 = i10 + 1;
                            }
                        }
                    }
                    obj3 = null;
                } else {
                    int[] iArr2 = (int[]) obj4;
                    int length6 = iArr2.length - 1;
                    int iR2 = ayc.r0(obj.hashCode());
                    while (true) {
                        int i11 = iR2 & length6;
                        int i12 = iArr2[i11];
                        if (i12 == -1) {
                            obj3 = null;
                        } else if (obj.equals(objArr[i12])) {
                            obj3 = objArr[i12 ^ 1];
                        } else {
                            iR2 = i11 + 1;
                        }
                    }
                }
                if (obj3 != null) {
                    return obj3;
                }
                return null;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.q) {
            case 0:
                f2d f2dVar = (f2d) this.w;
                if (f2dVar == null) {
                    f2dVar = new f2d(this, this.u, this.v);
                    this.w = f2dVar;
                }
                return h6e.m0(f2dVar);
            default:
                dvk dvkVar = (dvk) this.w;
                if (dvkVar == null) {
                    dvkVar = new dvk(this, this.u, this.v);
                    this.w = dvkVar;
                }
                return qsh.R(dvkVar);
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.q) {
            case 0:
                return size() == 0;
            default:
                return size() == 0;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.q) {
            case 0:
                g2d g2dVar = (g2d) this.x;
                if (g2dVar != null) {
                    return g2dVar;
                }
                g2d g2dVar2 = new g2d(this, new h2d(this.u, 0, this.v));
                this.x = g2dVar2;
                return g2dVar2;
            default:
                evk evkVar = (evk) this.x;
                if (evkVar != null) {
                    return evkVar;
                }
                evk evkVar2 = new evk(this, new hvk(this.u, 0, this.v));
                this.x = evkVar2;
                return evkVar2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.q) {
            case 0:
                break;
        }
        return this.v;
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return k2a.a0(this);
            default:
                int i = this.v;
                if (i < 0) {
                    ds.i(bjb.C(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(((long) i) << 3, 1073741824L));
                sb.append('{');
                boolean z2 = true;
                for (Map.Entry entry : (dvk) entrySet()) {
                    if (!z2) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z2 = false;
                }
                sb.append('}');
                return sb.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.q) {
            case 0:
                h2d h2dVar = (h2d) this.y;
                if (h2dVar != null) {
                    return h2dVar;
                }
                h2d h2dVar2 = new h2d(this.u, 1, this.v);
                this.y = h2dVar2;
                return h2dVar2;
            default:
                hvk hvkVar = (hvk) this.y;
                if (hvkVar != null) {
                    return hvkVar;
                }
                hvk hvkVar2 = new hvk(this.u, 1, this.v);
                this.y = hvkVar2;
                return hvkVar2;
        }
    }
}
