package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class zb1 {
    public static final xb1 f;
    public static final byte[] g;
    public static final zb1 h;
    public static final zb1 i;
    public final boolean a;
    public final boolean b;
    public final int c;
    public final yb1 d;
    public final int e;

    static {
        yb1 yb1Var = yb1.q;
        f = new xb1(false, false, -1, yb1Var);
        g = new byte[]{13, 10};
        h = new zb1(true, false, -1, yb1Var);
        i = new zb1(false, true, 76, yb1Var);
        new zb1(false, true, 64, yb1Var);
    }

    public zb1(boolean z, boolean z2, int i2, yb1 yb1Var) {
        this.a = z;
        this.b = z2;
        this.c = i2;
        this.d = yb1Var;
        if (z && z2) {
            ds.i("Failed requirement.");
            throw null;
        }
        this.e = i2 / 4;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0140 A[EDGE_INSN: B:133:0x0140->B:73:0x0140 BREAK  A[LOOP:2: B:69:0x0131->B:72:0x013d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0125  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x012d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0131 A[ADDED_TO_REGION, LOOP:2: B:69:0x0131->B:72:0x013d, LOOP_START, PHI: r14
      0x0131: PHI (r14v15 int) = (r14v12 int), (r14v16 int) binds: [B:68:0x012f, B:72:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0133  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d A[LOOP:2: B:69:0x0131->B:72:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:81:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0165  */
    /* JADX WARN: Code duplicated, block: B:86:0x016d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ca  */
    public static byte[] a(zb1 zb1Var, CharSequence charSequence, int i2, int i3) {
        byte[] bytes;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        yb1 yb1Var;
        int i11;
        int i12 = 0;
        int i13 = (i3 & 2) != 0 ? 0 : i2;
        int length = charSequence.length();
        zb1Var.getClass();
        yb1 yb1Var2 = zb1Var.d;
        boolean z = zb1Var.b;
        charSequence.getClass();
        if (charSequence instanceof String) {
            String str = (String) charSequence;
            e9e.g(i13, length, str.length());
            bytes = str.substring(i13, length).getBytes(g52.b);
            bytes.getClass();
        } else {
            e9e.g(i13, length, charSequence.length());
            byte[] bArr = new byte[length - i13];
            int i14 = 0;
            while (i13 < length) {
                char cCharAt = charSequence.charAt(i13);
                if (cCharAt <= 255) {
                    bArr[i14] = (byte) cCharAt;
                    i14++;
                } else {
                    bArr[i14] = 63;
                    i14++;
                }
                i13++;
            }
            bytes = bArr;
        }
        int length2 = bytes.length;
        e9e.g(0, length2, bytes.length);
        int i15 = 1;
        int i16 = -2;
        if (length2 == 0) {
            i5 = 0;
        } else {
            if (length2 == 1) {
                ds.i(bjb.C(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                return null;
            }
            if (z) {
                i4 = length2;
                for (int i17 = 0; i17 < length2; i17++) {
                    int i18 = ac1.b[bytes[i17] & 255];
                    if (i18 < 0) {
                        if (i18 == -2) {
                            i4 -= length2 - i17;
                            break;
                        }
                        i4--;
                    }
                }
            } else if (bytes[length2 - 1] == 61) {
                i4 = length2 - 1;
                if (bytes[length2 - 2] == 61) {
                    i4 = length2 - 2;
                }
            } else {
                i4 = length2;
            }
            i5 = (int) ((((long) i4) * 6) / 8);
        }
        byte[] bArr2 = new byte[i5];
        int[] iArr2 = zb1Var.a ? ac1.d : ac1.b;
        int i19 = -8;
        int i20 = 0;
        int i21 = 0;
        int i22 = -8;
        while (true) {
            i15 = i15;
            if (i20 >= length2) {
                i6 = 0;
                break;
            }
            if (i22 == i19) {
                i7 = 8;
                int i23 = i20 + 3;
                if (i23 < length2) {
                    iArr = iArr2;
                    int i24 = i20 + 4;
                    int i25 = (iArr2[bytes[i20] & 255] << 18) | (iArr2[bytes[i20 + 1] & 255] << 12) | (iArr[bytes[i20 + 2] & 255] << 6) | iArr[bytes[i23] & 255];
                    if (i25 >= 0) {
                        bArr2[i12] = (byte) (i25 >> 16);
                        int i26 = i12 + 2;
                        bArr2[i12 + 1] = (byte) (i25 >> 8);
                        i12 += 3;
                        bArr2[i26] = (byte) i25;
                        i15 = i15;
                        iArr2 = iArr;
                        i20 = i24;
                    }
                    i16 = -2;
                    i19 = -8;
                }
                i8 = bytes[i20] & 255;
                i9 = iArr[i8];
                if (i9 < 0) {
                    i20++;
                    i21 = (i21 << 6) | i9;
                    i10 = i22 + 6;
                    if (i10 >= 0) {
                        bArr2[i12] = (byte) (i21 >>> i10);
                        i21 &= (i15 << i10) - 1;
                        i22 -= 2;
                        i12++;
                    } else {
                        i22 = i10;
                    }
                } else {
                    if (i9 == -2) {
                        if (i22 != -8) {
                            ds.i(bjb.C(i20, "Redundant pad character at index "));
                            return null;
                        }
                        yb1Var = yb1.t;
                        if (i22 != -6) {
                            if (i22 != -4) {
                                if (yb1Var2 != yb1Var) {
                                    ds.i(bjb.C(i20, "The padding option is set to ABSENT, but the input has a pad character at index "));
                                    return null;
                                }
                                i11 = i20 + 1;
                                if (z) {
                                    while (i11 < length2) {
                                        if (ac1.b[bytes[i11] & 255] == -1) {
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                                if (i11 != length2 || bytes[i11] != 61) {
                                    ds.i(bjb.C(i11, "Missing one pad character at index "));
                                    return null;
                                }
                                i20 = i11 + 1;
                            } else if (i22 != -2) {
                                ds.r("Unreachable");
                                return null;
                            }
                            i6 = i15;
                            i16 = -2;
                            break;
                        }
                        if (yb1Var2 == yb1Var) {
                            ds.i(bjb.C(i20, "The padding option is set to ABSENT, but the input has a pad character at index "));
                            return null;
                        }
                        i20++;
                        i6 = i15;
                        i16 = -2;
                        break;
                    }
                    if (z) {
                        char c = (char) i8;
                        jn4.y(i7);
                        String string = Integer.toString(i8, i7);
                        string.getClass();
                        throw new IllegalArgumentException("Invalid symbol '" + c + "'(" + string + ") at index " + i20);
                    }
                    i20++;
                }
                iArr2 = iArr;
                i16 = -2;
                i19 = -8;
            } else {
                i7 = 8;
            }
            iArr = iArr2;
            i8 = bytes[i20] & 255;
            i9 = iArr[i8];
            if (i9 < 0) {
                i20++;
                i21 = (i21 << 6) | i9;
                i10 = i22 + 6;
                if (i10 >= 0) {
                    bArr2[i12] = (byte) (i21 >>> i10);
                    i21 &= (i15 << i10) - 1;
                    i22 -= 2;
                    i12++;
                } else {
                    i22 = i10;
                }
            } else {
                if (i9 == -2) {
                    if (i22 != -8) {
                        ds.i(bjb.C(i20, "Redundant pad character at index "));
                        return null;
                    }
                    yb1Var = yb1.t;
                    if (i22 != -6) {
                        if (i22 != -4) {
                            if (yb1Var2 != yb1Var) {
                                ds.i(bjb.C(i20, "The padding option is set to ABSENT, but the input has a pad character at index "));
                                return null;
                            }
                            i11 = i20 + 1;
                            if (z) {
                                while (i11 < length2) {
                                    if (ac1.b[bytes[i11] & 255] == -1) {
                                        break;
                                        break;
                                    }
                                    i11++;
                                }
                            }
                            if (i11 != length2) {
                            }
                            ds.i(bjb.C(i11, "Missing one pad character at index "));
                            return null;
                        }
                        if (i22 != -2) {
                            ds.r("Unreachable");
                            return null;
                        }
                        i6 = i15;
                        i16 = -2;
                        break;
                    }
                    if (yb1Var2 == yb1Var) {
                        ds.i(bjb.C(i20, "The padding option is set to ABSENT, but the input has a pad character at index "));
                        return null;
                    }
                    i20++;
                    i6 = i15;
                    i16 = -2;
                    break;
                }
                if (z) {
                    char c2 = (char) i8;
                    jn4.y(i7);
                    String string2 = Integer.toString(i8, i7);
                    string2.getClass();
                    throw new IllegalArgumentException("Invalid symbol '" + c2 + "'(" + string2 + ") at index " + i20);
                }
                i20++;
            }
            iArr2 = iArr;
            i16 = -2;
            i19 = -8;
        }
        if (i22 == i16) {
            ds.i("The last unit of input does not have enough bits");
            return null;
        }
        if (i22 != -8 && i6 == 0 && yb1Var2 == yb1.q) {
            ds.i("The padding option is set to PRESENT, but the input is not properly padded");
            return null;
        }
        if (i21 != 0) {
            ds.i("The pad bits must be zeros");
            return null;
        }
        if (z) {
            while (i20 < length2) {
                if (ac1.b[bytes[i20] & 255] != -1) {
                    break;
                }
                i20++;
            }
        }
        if (i20 >= length2) {
            if (i12 == i5) {
                return bArr2;
            }
            ds.r("Check failed.");
            return null;
        }
        int i27 = bytes[i20] & 255;
        StringBuilder sb = new StringBuilder("Symbol '");
        sb.append((char) i27);
        sb.append("'(");
        jn4.y(8);
        String string3 = Integer.toString(i27, 8);
        string3.getClass();
        sb.append(string3);
        sb.append(") at index ");
        ds.i(bjb.r(sb, i20 - 1, " is prohibited after the pad character"));
        return null;
    }

    public static String b(zb1 zb1Var, byte[] bArr) {
        int i2;
        int length = bArr.length;
        zb1Var.getClass();
        yb1 yb1Var = zb1Var.d;
        bArr.getClass();
        e9e.g(0, length, bArr.length);
        int iC = zb1Var.c(length);
        byte[] bArr2 = new byte[iC];
        e9e.g(0, length, bArr.length);
        int iC2 = zb1Var.c(length);
        if (iC < 0) {
            ds.l(bjb.C(iC, "destination offset: 0, destination size: "));
            return null;
        }
        if (iC2 < 0 || iC2 > iC) {
            ds.l(bjb.i(iC, iC2, "The destination array does not have enough capacity, destination offset: 0, destination size: ", ", capacity needed: "));
            return null;
        }
        byte[] bArr3 = zb1Var.a ? ac1.c : ac1.a;
        int i3 = zb1Var.b ? zb1Var.e : Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i2 = i4 + 2;
            if (i2 >= length) {
                break;
            }
            int iMin = Math.min((length - i4) / 3, i3);
            for (int i6 = 0; i6 < iMin; i6++) {
                int i7 = bArr[i4] & 255;
                int i8 = i4 + 2;
                int i9 = bArr[i4 + 1] & 255;
                i4 += 3;
                int i10 = (i7 << 16) | (i9 << 8) | (bArr[i8] & 255);
                bArr2[i5] = bArr3[i10 >>> 18];
                bArr2[i5 + 1] = bArr3[(i10 >>> 12) & 63];
                int i11 = i5 + 3;
                bArr2[i5 + 2] = bArr3[(i10 >>> 6) & 63];
                i5 += 4;
                bArr2[i11] = bArr3[i10 & 63];
            }
            if (iMin == i3 && i4 != length) {
                int i12 = i5 + 1;
                byte[] bArr4 = g;
                bArr2[i5] = bArr4[0];
                i5 += 2;
                bArr2[i12] = bArr4[1];
            }
        }
        int i13 = length - i4;
        yb1 yb1Var2 = yb1.u;
        yb1 yb1Var3 = yb1.q;
        if (i13 == 1) {
            int i14 = i4 + 1;
            int i15 = (bArr[i4] & 255) << 4;
            bArr2[i5] = bArr3[i15 >>> 6];
            int i16 = i5 + 2;
            bArr2[i5 + 1] = bArr3[i15 & 63];
            if (yb1Var == yb1Var3 || yb1Var == yb1Var2) {
                bArr2[i16] = 61;
                bArr2[i5 + 3] = 61;
            }
            i4 = i14;
        } else if (i13 == 2) {
            int i17 = ((bArr[i4] & 255) << 10) | ((bArr[i4 + 1] & 255) << 2);
            bArr2[i5] = bArr3[i17 >>> 12];
            int i18 = i5 + 2;
            bArr2[i5 + 1] = bArr3[(i17 >>> 6) & 63];
            int i19 = i5 + 3;
            bArr2[i18] = bArr3[i17 & 63];
            if (yb1Var == yb1Var3 || yb1Var == yb1Var2) {
                bArr2[i19] = 61;
            }
            i4 = i2;
        }
        if (i4 == length) {
            return new String(bArr2, g52.b);
        }
        ds.r("Check failed.");
        return null;
    }

    public final int c(int i2) {
        int i3 = i2 / 3;
        int i4 = i2 % 3;
        int i5 = i3 << 2;
        if (i4 != 0) {
            yb1 yb1Var = yb1.q;
            yb1 yb1Var2 = this.d;
            i5 += (yb1Var2 == yb1Var || yb1Var2 == yb1.u) ? 4 : i4 + 1;
        }
        if (i5 < 0) {
            ds.i("Input is too big");
            return 0;
        }
        if (this.b) {
            i5 += ((i5 - 1) / this.c) << 1;
        }
        if (i5 >= 0) {
            return i5;
        }
        ds.i("Input is too big");
        return 0;
    }

    public final zb1 d(yb1 yb1Var) {
        if (this.d == yb1Var) {
            return this;
        }
        return new zb1(this.a, this.b, this.c, yb1Var);
    }
}
