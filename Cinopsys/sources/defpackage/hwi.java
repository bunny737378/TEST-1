package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hwi implements id7 {
    public static final hwi a = new hwi();
    public static final crb b = new crb("kotlin.uuid.Uuid", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        String strU = jv3Var.u();
        strU.getClass();
        int length = strU.length();
        int i = 0;
        if (length != 32) {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(strU.length() <= 64 ? strU : strU.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(strU.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long j = 0;
            while (i < 8) {
                long j2 = j << 4;
                char cCharAt = strU.charAt(i);
                if ((cCharAt >>> '\b') == 0) {
                    long j3 = yb6.b[cCharAt];
                    if (j3 >= 0) {
                        j = j2 | j3;
                        i++;
                    }
                }
                bn1.d0(i, strU, "a hexadecimal digit");
                throw null;
            }
            if (strU.charAt(8) != '-') {
                bn1.d0(8, strU, "'-' (hyphen)");
                throw null;
            }
            int i2 = 9;
            long j4 = 0;
            while (true) {
                int i3 = 13;
                if (i2 >= 13) {
                    if (strU.charAt(13) == '-') {
                        i2 = 14;
                        long j5 = 0;
                        while (true) {
                            i3 = 18;
                            if (i2 < 18) {
                                long j6 = j5 << 4;
                                char cCharAt2 = strU.charAt(i2);
                                if ((cCharAt2 >>> '\b') != 0) {
                                    break;
                                }
                                long j7 = yb6.b[cCharAt2];
                                if (j7 < 0) {
                                    break;
                                }
                                j5 = j6 | j7;
                                i2++;
                            } else if (strU.charAt(18) == '-') {
                                i2 = 19;
                                long j8 = 0;
                                while (true) {
                                    i3 = 23;
                                    if (i2 < 23) {
                                        long j9 = j8 << 4;
                                        char cCharAt3 = strU.charAt(i2);
                                        if ((cCharAt3 >>> '\b') != 0) {
                                            break;
                                        }
                                        long j10 = yb6.b[cCharAt3];
                                        if (j10 < 0) {
                                            break;
                                        }
                                        j8 = j9 | j10;
                                        i2++;
                                    } else if (strU.charAt(23) == '-') {
                                        i2 = 24;
                                        long j11 = 0;
                                        while (i2 < 36) {
                                            long j12 = j11 << 4;
                                            char cCharAt4 = strU.charAt(i2);
                                            if ((cCharAt4 >>> '\b') != 0) {
                                                break;
                                            }
                                            long j13 = yb6.b[cCharAt4];
                                            if (j13 < 0) {
                                                break;
                                            }
                                            j11 = j12 | j13;
                                            i2++;
                                        }
                                        long j14 = (j << 32) | (j4 << 16) | j5;
                                        long j15 = (j8 << 48) | j11;
                                        if (j14 != 0 || j15 != 0) {
                                            return new fwi(j14, j15);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    bn1.d0(i3, strU, "'-' (hyphen)");
                    throw null;
                }
                long j16 = j4 << 4;
                char cCharAt5 = strU.charAt(i2);
                if ((cCharAt5 >>> '\b') != 0) {
                    break;
                }
                long j17 = yb6.b[cCharAt5];
                if (j17 < 0) {
                    break;
                }
                j4 = j16 | j17;
                i2++;
            }
            bn1.d0(i2, strU, "a hexadecimal digit");
            throw null;
        }
        long j18 = 0;
        while (i < 16) {
            long j19 = j18 << 4;
            char cCharAt6 = strU.charAt(i);
            if ((cCharAt6 >>> '\b') == 0) {
                long j20 = yb6.b[cCharAt6];
                if (j20 >= 0) {
                    j18 = j19 | j20;
                    i++;
                }
            }
            bn1.d0(i, strU, "a hexadecimal digit");
            throw null;
        }
        long j21 = 0;
        for (int i4 = 16; i4 < 32; i4++) {
            long j22 = j21 << 4;
            char cCharAt7 = strU.charAt(i4);
            if ((cCharAt7 >>> '\b') == 0) {
                long j23 = yb6.b[cCharAt7];
                if (j23 >= 0) {
                    j21 = j22 | j23;
                }
            }
            bn1.d0(i4, strU, "a hexadecimal digit");
            throw null;
        }
        if (j18 != 0 || j21 != 0) {
            return new fwi(j18, j21);
        }
        return fwi.u;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fwi fwiVar = (fwi) obj;
        fwiVar.getClass();
        yp4Var.D(fwiVar.toString());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
