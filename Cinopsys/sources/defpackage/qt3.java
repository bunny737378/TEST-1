package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qt3 {
    /* JADX WARN: Code duplicated, block: B:104:0x020a  */
    /* JADX WARN: Code duplicated, block: B:209:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:211:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:214:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:221:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:223:0x0408  */
    /* JADX WARN: Code duplicated, block: B:225:0x040c  */
    /* JADX WARN: Code duplicated, block: B:262:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x045b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x044e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0441 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0436 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01bb  */
    /* JADX WARN: Instruction removed from duplicated block: B:221:0x03dd, please report this as an issue */
    public static rt3 a(String str) {
        int i;
        int i2;
        int i3;
        char upperCase;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        char c;
        char cCharAt2;
        int i7;
        int i8;
        str.getClass();
        int i9 = 0;
        char c2 = 0;
        int i10 = 1;
        int i11 = 0;
        int i12 = 0;
        boolean z = false;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i9 < str.length()) {
            if (c2 == 0) {
                int i19 = i9 + 1;
                if (i19 >= str.length() && (str.charAt(i9) == '+' || str.charAt(i9) == '-')) {
                    throw new pt3(tb2.k(i9, "Parse error at char ", ": Unexpected end of string; 'P' designator is required"), false);
                }
                char cCharAt3 = str.charAt(i9);
                if (cCharAt3 == '+' || cCharAt3 == '-') {
                    int i20 = str.charAt(i9) == '-' ? -1 : i10;
                    if (str.charAt(i19) != 'P') {
                        throw new pt3(cg5.k(i19, "Parse error at char ", ": ", "Expected 'P', got '" + str.charAt(i19) + '\''), false);
                    }
                    i9 += 2;
                    i10 = i20;
                } else {
                    if (cCharAt3 != 'P') {
                        throw new pt3(cg5.k(i9, "Parse error at char ", ": ", "Expected '+', '-', 'P', got '" + str.charAt(i9) + '\''), false);
                    }
                    i9 = i19;
                    i10 = i10;
                }
                c2 = 1;
            } else {
                int i21 = i10;
                char cCharAt4 = str.charAt(i9);
                if (cCharAt4 == '+' || cCharAt4 == '-') {
                    int i22 = str.charAt(i9) == '-' ? i21 * (-1) : i21;
                    i = i9 + 1;
                    if (i < str.length()) {
                        char cCharAt5 = str.charAt(i);
                        int i23 = i22;
                        if ('0' <= cCharAt5 && cCharAt5 < ':') {
                            i2 = i23;
                            long jAddExact = 0;
                            while (true) {
                                if (i < str.length()) {
                                    i3 = i11;
                                    break;
                                }
                                cCharAt2 = str.charAt(i);
                                i3 = i11;
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    break;
                                }
                                i7 = i13;
                                i8 = i14;
                                try {
                                    jAddExact = Math.addExact(Math.multiplyExact(jAddExact, 10L), str.charAt(i) - '0');
                                    i++;
                                    i11 = i3;
                                    i13 = i7;
                                    i14 = i8;
                                } catch (ArithmeticException unused) {
                                    throw new pt3(tb2.k(i9, "Parse error at char ", ": The number is too large"), false);
                                }
                            }
                            int i24 = i13;
                            i14 = i14;
                            long j = ((long) i2) * jAddExact;
                            if (i != str.length()) {
                                throw new pt3(tb2.k(i, "Parse error at char ", ": Expected a designator after the numerical value"), false);
                            }
                            upperCase = Character.toUpperCase(str.charAt(i));
                            i12 = i12;
                            i4 = i2;
                            int i25 = i15;
                            int i26 = i16;
                            if (upperCase != ',' || upperCase == '.') {
                                i5 = i + 1;
                                if (i5 >= str.length()) {
                                    throw new pt3(cg5.k(i5, "Parse error at char ", ": ", "Expected designator 'S' after " + str.charAt(i)), false);
                                }
                                i = i5;
                                while (i < str.length() && '0' <= (cCharAt = str.charAt(i)) && cCharAt < ':') {
                                    i++;
                                }
                                i6 = i - i5;
                                if (i6 > 9) {
                                    throw new pt3(tb2.k(i5, "Parse error at char ", ": Only the nanosecond fractions of a second are supported"), false);
                                }
                                String str2 = str.substring(i5, i) + edg.A0(9 - i6, "0");
                                jn4.y(10);
                                int i27 = Integer.parseInt(str2, 10) * i4;
                                if (str.charAt(i) != 'S') {
                                    throw new pt3(tb2.k(i, "Parse error at char ", ": Expected the 'S' designator after a fraction"), false);
                                }
                                if (c2 < '\t' || c2 < 6) {
                                    throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                }
                                if (j < -2147483648L || j > 2147483647L) {
                                    throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'S'")), false);
                                }
                                i17 = (int) j;
                                i18 = i27;
                                c2 = '\t';
                                i11 = i3;
                            } else {
                                if (upperCase != 'D') {
                                    if (upperCase != 'H') {
                                        if (upperCase == 'M') {
                                            if (c2 >= 6) {
                                                c = '\b';
                                                if (c2 >= '\b') {
                                                    throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                                }
                                                if (j < -2147483648L || j > 2147483647L) {
                                                    throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'M'")), false);
                                                }
                                                i16 = (int) j;
                                                i14 = i14;
                                            } else {
                                                c = 3;
                                                if (c2 >= 3) {
                                                    throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                                }
                                                if (j < -2147483648L || j > 2147483647L) {
                                                    throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'M'")), false);
                                                }
                                                i14 = (int) j;
                                                i16 = i26;
                                            }
                                            c2 = c;
                                            i11 = i3;
                                            i13 = i24;
                                            i12 = i12;
                                            i15 = i25;
                                        } else if (upperCase != 'S') {
                                            if (upperCase != 'W') {
                                                if (upperCase != 'Y') {
                                                    throw new pt3(tb2.k(i, "Parse error at char ", ": Expected a designator after the numerical value"), false);
                                                }
                                                if (c2 >= 2) {
                                                    throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                                }
                                                if (j < -2147483648L || j > 2147483647L) {
                                                    throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'Y'")), false);
                                                }
                                                i13 = (int) j;
                                                c2 = 2;
                                                i11 = i3;
                                                i15 = i25;
                                                i16 = i26;
                                            } else {
                                                if (c2 >= 4) {
                                                    throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                                }
                                                if (j < -2147483648L || j > 2147483647L) {
                                                    throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'W'")), false);
                                                }
                                                c2 = 4;
                                                i11 = i3;
                                                i13 = i24;
                                                i14 = i14;
                                                i15 = i25;
                                                i16 = i26;
                                                i12 = (int) j;
                                            }
                                        } else {
                                            if (c2 >= '\t' || c2 < 6) {
                                                throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                            }
                                            if (j < -2147483648L || j > 2147483647L) {
                                                throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'S'")), false);
                                            }
                                            i17 = (int) j;
                                            i11 = i3;
                                            i13 = i24;
                                            i14 = i14;
                                            i12 = i12;
                                            i15 = i25;
                                            i16 = i26;
                                            c2 = '\t';
                                        }
                                    } else {
                                        if (c2 >= 7 || c2 < 6) {
                                            throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                        }
                                        if (j < -2147483648L || j > 2147483647L) {
                                            throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'H'")), false);
                                        }
                                        i15 = (int) j;
                                        c2 = 7;
                                        i11 = i3;
                                        i13 = i24;
                                        i16 = i26;
                                    }
                                } else {
                                    if (c2 >= 5) {
                                        throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                                    }
                                    if (j < -2147483648L || j > 2147483647L) {
                                        throw new pt3(cg5.k(i9, "Parse error at char ", ": ", bjb.k(j, "Value ", " does not fit into an Int, which is required for component 'D'")), false);
                                    }
                                    i11 = (int) j;
                                    c2 = 5;
                                }
                                i9 = i + 1;
                                z = true;
                                i10 = i21;
                            }
                            i13 = i24;
                            i15 = i25;
                            i16 = i26;
                            i9 = i + 1;
                            z = true;
                            i10 = i21;
                        }
                    }
                    throw new pt3(cg5.k(i, "Parse error at char ", ": ", "A number expected after '" + str.charAt(i) + '\''), false);
                }
                if (('0' <= cCharAt4 && cCharAt4 < ':') || cCharAt4 != 'T') {
                    i = i9;
                    i2 = i21;
                    long jAddExact2 = 0;
                    while (true) {
                        if (i < str.length()) {
                            i3 = i11;
                            break;
                        }
                        cCharAt2 = str.charAt(i);
                        i3 = i11;
                        if ('0' > cCharAt2) {
                            break;
                        }
                        break;
                        break;
                        i++;
                        i11 = i3;
                        i13 = i7;
                        i14 = i8;
                    }
                    int i28 = i13;
                    i14 = i14;
                    long j2 = ((long) i2) * jAddExact2;
                    if (i != str.length()) {
                        throw new pt3(tb2.k(i, "Parse error at char ", ": Expected a designator after the numerical value"), false);
                    }
                    upperCase = Character.toUpperCase(str.charAt(i));
                    i12 = i12;
                    i4 = i2;
                    int i29 = i15;
                    int i210 = i16;
                    if (upperCase != ',') {
                        i5 = i + 1;
                        if (i5 >= str.length()) {
                            throw new pt3(cg5.k(i5, "Parse error at char ", ": ", "Expected designator 'S' after " + str.charAt(i)), false);
                        }
                        i = i5;
                        while (i < str.length()) {
                            i++;
                        }
                        i6 = i - i5;
                        if (i6 > 9) {
                            throw new pt3(tb2.k(i5, "Parse error at char ", ": Only the nanosecond fractions of a second are supported"), false);
                        }
                        String str3 = str.substring(i5, i) + edg.A0(9 - i6, "0");
                        jn4.y(10);
                        int i211 = Integer.parseInt(str3, 10) * i4;
                        if (str.charAt(i) != 'S') {
                            throw new pt3(tb2.k(i, "Parse error at char ", ": Expected the 'S' designator after a fraction"), false);
                        }
                        if (c2 < '\t') {
                        }
                        throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                    }
                    i5 = i + 1;
                    if (i5 >= str.length()) {
                        throw new pt3(cg5.k(i5, "Parse error at char ", ": ", "Expected designator 'S' after " + str.charAt(i)), false);
                    }
                    i = i5;
                    while (i < str.length()) {
                        i++;
                    }
                    i6 = i - i5;
                    if (i6 > 9) {
                        throw new pt3(tb2.k(i5, "Parse error at char ", ": Only the nanosecond fractions of a second are supported"), false);
                    }
                    String str4 = str.substring(i5, i) + edg.A0(9 - i6, "0");
                    jn4.y(10);
                    int i212 = Integer.parseInt(str4, 10) * i4;
                    if (str.charAt(i) != 'S') {
                        throw new pt3(tb2.k(i, "Parse error at char ", ": Expected the 'S' designator after a fraction"), false);
                    }
                    if (c2 < '\t') {
                    }
                    throw new pt3(tb2.k(i, "Parse error at char ", ": Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'"), false);
                    i9 = i + 1;
                    z = true;
                    i10 = i21;
                } else {
                    if (c2 >= 6) {
                        throw new pt3(tb2.k(i9, "Parse error at char ", ": Only one 'T' designator is allowed"), false);
                    }
                    i9++;
                    i10 = i21;
                    c2 = 6;
                }
            }
        }
        if (c2 == 0) {
            throw new pt3(tb2.k(i9, "Parse error at char ", ": Unexpected end of input; 'P' designator is required"), false);
        }
        if (c2 == 6) {
            throw new pt3(tb2.k(i9, "Parse error at char ", ": Unexpected end of input; at least one time component is required after 'T'"), false);
        }
        long j3 = ((long) i11) + ((long) (i12 * 7));
        if (-2147483648L > j3 || j3 > 2147483647L) {
            throw new pt3("Parse error at char 0: The total number of days under 'D' and 'W' designators should fit into an Int", false);
        }
        int i30 = (int) j3;
        if (!z) {
            throw new pt3("Parse error at char 0: At least one component is required, but none were found", false);
        }
        long j4 = i18;
        long jI = nal.I(i13, i14);
        try {
            long jX = lyb.x((j4 / 1000000000) + (((((long) i15) * 60) + ((long) i16)) * 60) + ((long) i17), j4 % 1000000000);
            return jX != 0 ? new st3(i30, jI, jX) : new zq3(i30, jI);
        } catch (ArithmeticException unused2) {
            StringBuilder sbS = cg5.s(i15, i16, "The total number of nanoseconds in ", " hours, ", " minutes, ");
            sbS.append(i17);
            sbS.append(" seconds, and ");
            sbS.append(j4);
            sbS.append(" nanoseconds overflows a Long");
            throw new IllegalArgumentException(sbS.toString());
        }
    }

    public final id7 serializer() {
        return ut3.a;
    }
}
