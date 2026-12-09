package defpackage;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class imk extends znk {
    public static final Set x;
    public static final mlk y;
    public static final gmk z;
    public final String t;
    public final Level u;
    public final Set v;
    public final mlk w;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(xgl.a, alk.a, blk.a)));
        x = setUnmodifiableSet;
        mlk mlkVar = new mlk(bn1.p0(setUnmodifiableSet));
        y = mlkVar;
        z = new gmk(Level.ALL, setUnmodifiableSet, mlkVar);
    }

    public /* synthetic */ imk(String str, Level level, Set set, mlk mlkVar) {
        super(str);
        this.t = bv3.X(str);
        this.u = level;
        this.v = set;
        this.w = mlkVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018e  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:117:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:134:0x0202  */
    /* JADX WARN: Code duplicated, block: B:136:0x020c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0219  */
    /* JADX WARN: Code duplicated, block: B:147:0x025c A[LOOP:2: B:100:0x0188->B:147:0x025c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x0277  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:183:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:188:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:208:0x0334  */
    /* JADX WARN: Code duplicated, block: B:210:0x0338  */
    /* JADX WARN: Code duplicated, block: B:212:0x033c  */
    /* JADX WARN: Code duplicated, block: B:214:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118 A[LOOP:1: B:62:0x00f2->B:68:0x0118, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131  */
    /* JADX WARN: Code duplicated, block: B:77:0x0139  */
    /* JADX WARN: Code duplicated, block: B:79:0x0141  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:89:0x0164  */
    /* JADX WARN: Code duplicated, block: B:91:0x0167  */
    /* JADX WARN: Code duplicated, block: B:93:0x016d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    public static void a0(tgl tglVar, String str, Level level, Set set, mlk mlkVar) {
        vlk qlkVar;
        StringBuilder sb;
        okk okkVar;
        zlk zlkVar;
        Level level2;
        boolean z2;
        Object[] objArr;
        hlk hlkVar;
        clk clkVar;
        boolean z3;
        String str2;
        Object[] objArr2;
        String str3;
        String str4;
        int iB;
        int i;
        int i2;
        StringBuilder sb2;
        int i3;
        int i4;
        int i5;
        int i6;
        Level level3;
        String str5;
        char cCharAt;
        int i7;
        char c;
        String str6;
        int i8;
        int i9;
        char cCharAt2;
        boolean z4;
        glk glkVarA;
        flk flkVarA;
        int i10;
        int i11;
        rmk rmkVarA;
        tmk tmkVarD;
        int i12;
        int i13;
        String string;
        rn3 rn3VarD = tglVar.d();
        Level level4 = tglVar.a;
        Boolean bool = (Boolean) rn3VarD.p0(blk.a);
        if (bool == null || !bool.booleanValue()) {
            ((amk) wlk.a).getClass();
            rn3 rn3VarC = fmk.b.c();
            rn3 rn3VarD2 = tglVar.d();
            int iJ0 = rn3VarD2.j0();
            if (iJ0 == 0) {
                qlkVar = vlk.a;
            } else {
                qlkVar = iJ0 <= 28 ? new qlk(rn3VarC, rn3VarD2) : new ulk(rn3VarC, rn3VarD2);
            }
            int i14 = 0;
            boolean z5 = level4.intValue() < level.intValue();
            if (z5) {
                sb = new StringBuilder();
                okkVar = tglVar.d;
                if (okkVar != null) {
                    ds.r("cannot request log site information prior to postProcess()");
                    return;
                }
                if (bf3.k0(2, okkVar, sb)) {
                    sb.append(' ');
                }
                if (z5) {
                    zlkVar = tglVar.f;
                    if (zlkVar != null) {
                        if (zlkVar != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        str2 = "cannot get arguments unless a template context exists";
                        if (!z3) {
                            ds.r("cannot get arguments unless a template context exists");
                            return;
                        }
                        objArr2 = tglVar.g;
                        str3 = "cannot get arguments before calling log()";
                        if (objArr2 == null) {
                            ds.r("cannot get arguments before calling log()");
                            return;
                        }
                        clkVar = new clk(zlkVar, objArr2, sb);
                        zlk zlkVar2 = clkVar.a;
                        zlkVar2.getClass();
                        wmk wmkVar = wmk.b;
                        str4 = zlkVar2.a;
                        iB = xmk.b(0, str4);
                        i = 0;
                        i2 = -1;
                        while (true) {
                            sb2 = clkVar.e;
                            if (iB < 0) {
                                level2 = level4;
                                String str7 = str2;
                                String str8 = str3;
                                i3 = clkVar.b;
                                if (((i3 + 1) & i3) == 0) {
                                }
                                throw at3.d(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i3))));
                            }
                            i4 = iB + 1;
                            i5 = i14;
                            i6 = i4;
                            while (true) {
                                level3 = level4;
                                if (i6 >= str4.length()) {
                                    throw at3.c(iB, "unterminated parameter", str4);
                                }
                                i4 = i6 + 1;
                                str5 = str2;
                                cCharAt = str4.charAt(i6);
                                i7 = i6;
                                c = (char) (cCharAt - '0');
                                str6 = str3;
                                if (c < '\n') {
                                    i13 = (i5 * 10) + c;
                                    if (i13 >= 1000000) {
                                        throw at3.a(iB, i4, "index too large", str4);
                                    }
                                    i5 = i13;
                                    i6 = i4;
                                    level4 = level3;
                                    str2 = str5;
                                    str3 = str6;
                                }
                            }
                            if (cCharAt != '$') {
                                if (cCharAt != '<') {
                                    i2 = i;
                                    i++;
                                } else {
                                    if (i2 == -1) {
                                        throw at3.a(iB, i4, "invalid relative parameter", str4);
                                    }
                                    if (i4 == str4.length()) {
                                        throw at3.c(iB, "unterminated parameter", str4);
                                    }
                                    i8 = i7 + 2;
                                    str4.charAt(i4);
                                }
                                i9 = i4 - 1;
                                while (true) {
                                    if (i9 < str4.length()) {
                                        throw at3.c(iB, "unterminated parameter", str4);
                                    }
                                    if (((char) ((str4.charAt(i9) & (-33)) - 65)) < 26) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                cCharAt2 = str4.charAt(i9);
                                if ((cCharAt2 & ' ') == 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                glkVarA = glk.a(i4, i9, str4, z4);
                                flkVarA = flk.a(cCharAt2);
                                i10 = i9 + 1;
                                if (flkVarA != null) {
                                    if (glkVarA.e(flkVarA)) {
                                        throw at3.a(iB, i10, "invalid format specifier", str4);
                                    }
                                    tmkVarD = umk.d(i2, flkVarA, glkVarA);
                                } else if (cCharAt2 != 't') {
                                    if (!glkVarA.d(160, false)) {
                                        throw at3.a(iB, i10, "invalid format specification", str4);
                                    }
                                    i11 = i9 + 2;
                                    if (i11 > str4.length()) {
                                        throw at3.b(iB, "truncated format specifier", str4);
                                    }
                                    rmkVarA = rmk.a(str4.charAt(i10));
                                    if (rmkVarA == null) {
                                        throw at3.b(i10, "illegal date/time conversion", str4);
                                    }
                                    tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                    i10 = i11;
                                } else {
                                    if (!glkVarA.d(160, false)) {
                                        throw at3.a(iB, i10, "invalid format specification", str4);
                                    }
                                    i11 = i9 + 2;
                                    if (i11 > str4.length()) {
                                        throw at3.b(iB, "truncated format specifier", str4);
                                    }
                                    rmkVarA = rmk.a(str4.charAt(i10));
                                    if (rmkVarA == null) {
                                        throw at3.b(i10, "illegal date/time conversion", str4);
                                    }
                                    tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                    i10 = i11;
                                }
                                if (tmkVarD.b() < 32) {
                                    clkVar.b |= 1 << tmkVarD.b();
                                }
                                clkVar.c = Math.max(clkVar.c, tmkVarD.b());
                                xmk.a(clkVar.f, iB, str4, sb2);
                                tmkVarD.c(clkVar, clkVar.d);
                                clkVar.f = i10;
                                iB = xmk.b(i10, str4);
                                level4 = level3;
                                str2 = str5;
                                str3 = str6;
                                i14 = 0;
                            } else {
                                if (i7 - i4 == 0) {
                                    throw at3.a(iB, i4, "missing index", str4);
                                }
                                if (str4.charAt(i4) == '0') {
                                    throw at3.a(iB, i4, "index has leading zero", str4);
                                }
                                i12 = i5 - 1;
                                if (i4 == str4.length()) {
                                    throw at3.c(iB, "unterminated parameter", str4);
                                }
                                i8 = i7 + 2;
                                str4.charAt(i4);
                                i2 = i12;
                            }
                            i4 = i8;
                            i9 = i4 - 1;
                            while (true) {
                                if (i9 < str4.length()) {
                                    throw at3.c(iB, "unterminated parameter", str4);
                                }
                                if (((char) ((str4.charAt(i9) & (-33)) - 65)) < 26) {
                                    break;
                                } else {
                                    i9++;
                                }
                            }
                            cCharAt2 = str4.charAt(i9);
                            if ((cCharAt2 & ' ') == 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            glkVarA = glk.a(i4, i9, str4, z4);
                            flkVarA = flk.a(cCharAt2);
                            i10 = i9 + 1;
                            if (flkVarA != null) {
                                if (glkVarA.e(flkVarA)) {
                                    throw at3.a(iB, i10, "invalid format specifier", str4);
                                }
                                tmkVarD = umk.d(i2, flkVarA, glkVarA);
                            } else if (cCharAt2 != 't') {
                                if (!glkVarA.d(160, false)) {
                                    throw at3.a(iB, i10, "invalid format specification", str4);
                                }
                                i11 = i9 + 2;
                                if (i11 > str4.length()) {
                                    throw at3.b(iB, "truncated format specifier", str4);
                                }
                                rmkVarA = rmk.a(str4.charAt(i10));
                                if (rmkVarA == null) {
                                    throw at3.b(i10, "illegal date/time conversion", str4);
                                }
                                tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                i10 = i11;
                            } else {
                                if (!glkVarA.d(160, false)) {
                                    throw at3.a(iB, i10, "invalid format specification", str4);
                                }
                                i11 = i9 + 2;
                                if (i11 > str4.length()) {
                                    throw at3.b(iB, "truncated format specifier", str4);
                                }
                                rmkVarA = rmk.a(str4.charAt(i10));
                                if (rmkVarA == null) {
                                    throw at3.b(i10, "illegal date/time conversion", str4);
                                }
                                tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                i10 = i11;
                            }
                            if (tmkVarD.b() < 32) {
                                clkVar.b |= 1 << tmkVarD.b();
                            }
                            clkVar.c = Math.max(clkVar.c, tmkVarD.b());
                            xmk.a(clkVar.f, iB, str4, sb2);
                            tmkVarD.c(clkVar, clkVar.d);
                            clkVar.f = i10;
                            iB = xmk.b(i10, str4);
                            level4 = level3;
                            str2 = str5;
                            str3 = str6;
                            i14 = 0;
                        }
                    } else {
                        level2 = level4;
                        if (zlkVar == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            ds.r("cannot get literal argument if a template context exists");
                            return;
                        }
                        objArr = tglVar.g;
                        if (objArr == null) {
                            ds.r("cannot get literal argument before calling log()");
                            return;
                        }
                        sb.append(ilk.a(objArr[0]));
                    }
                    int i15 = ylk.a;
                    hlkVar = new hlk(sb);
                    qlkVar.a(mlkVar, hlkVar);
                    if (hlkVar.b) {
                        sb.append(" ]");
                    }
                } else {
                    zlkVar = tglVar.f;
                    if (zlkVar != null) {
                        if (zlkVar != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        str2 = "cannot get arguments unless a template context exists";
                        if (!z3) {
                            ds.r("cannot get arguments unless a template context exists");
                            return;
                        }
                        objArr2 = tglVar.g;
                        str3 = "cannot get arguments before calling log()";
                        if (objArr2 == null) {
                            ds.r("cannot get arguments before calling log()");
                            return;
                        }
                        clkVar = new clk(zlkVar, objArr2, sb);
                        zlk zlkVar3 = clkVar.a;
                        zlkVar3.getClass();
                        wmk wmkVar2 = wmk.b;
                        str4 = zlkVar3.a;
                        iB = xmk.b(0, str4);
                        i = 0;
                        i2 = -1;
                        while (true) {
                            sb2 = clkVar.e;
                            if (iB < 0) {
                                level2 = level4;
                                String str9 = str2;
                                String str10 = str3;
                                i3 = clkVar.b;
                                if (((i3 + 1) & i3) == 0) {
                                }
                                throw at3.d(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i3))));
                            }
                            i4 = iB + 1;
                            i5 = i14;
                            i6 = i4;
                            while (true) {
                                level3 = level4;
                                if (i6 >= str4.length()) {
                                    throw at3.c(iB, "unterminated parameter", str4);
                                }
                                i4 = i6 + 1;
                                str5 = str2;
                                cCharAt = str4.charAt(i6);
                                i7 = i6;
                                c = (char) (cCharAt - '0');
                                str6 = str3;
                                if (c < '\n') {
                                    i13 = (i5 * 10) + c;
                                    if (i13 >= 1000000) {
                                        throw at3.a(iB, i4, "index too large", str4);
                                    }
                                    i5 = i13;
                                    i6 = i4;
                                    level4 = level3;
                                    str2 = str5;
                                    str3 = str6;
                                }
                            }
                            if (cCharAt != '$') {
                                if (cCharAt != '<') {
                                    i2 = i;
                                    i++;
                                } else {
                                    if (i2 == -1) {
                                        throw at3.a(iB, i4, "invalid relative parameter", str4);
                                    }
                                    if (i4 == str4.length()) {
                                        throw at3.c(iB, "unterminated parameter", str4);
                                    }
                                    i8 = i7 + 2;
                                    str4.charAt(i4);
                                }
                                i9 = i4 - 1;
                                while (true) {
                                    if (i9 < str4.length()) {
                                        throw at3.c(iB, "unterminated parameter", str4);
                                    }
                                    if (((char) ((str4.charAt(i9) & (-33)) - 65)) < 26) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                cCharAt2 = str4.charAt(i9);
                                if ((cCharAt2 & ' ') == 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                glkVarA = glk.a(i4, i9, str4, z4);
                                flkVarA = flk.a(cCharAt2);
                                i10 = i9 + 1;
                                if (flkVarA != null) {
                                    if (glkVarA.e(flkVarA)) {
                                        throw at3.a(iB, i10, "invalid format specifier", str4);
                                    }
                                    tmkVarD = umk.d(i2, flkVarA, glkVarA);
                                } else if (cCharAt2 != 't') {
                                    if (!glkVarA.d(160, false)) {
                                        throw at3.a(iB, i10, "invalid format specification", str4);
                                    }
                                    i11 = i9 + 2;
                                    if (i11 > str4.length()) {
                                        throw at3.b(iB, "truncated format specifier", str4);
                                    }
                                    rmkVarA = rmk.a(str4.charAt(i10));
                                    if (rmkVarA == null) {
                                        throw at3.b(i10, "illegal date/time conversion", str4);
                                    }
                                    tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                    i10 = i11;
                                } else {
                                    if (!glkVarA.d(160, false)) {
                                        throw at3.a(iB, i10, "invalid format specification", str4);
                                    }
                                    i11 = i9 + 2;
                                    if (i11 > str4.length()) {
                                        throw at3.b(iB, "truncated format specifier", str4);
                                    }
                                    rmkVarA = rmk.a(str4.charAt(i10));
                                    if (rmkVarA == null) {
                                        throw at3.b(i10, "illegal date/time conversion", str4);
                                    }
                                    tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                    i10 = i11;
                                }
                                if (tmkVarD.b() < 32) {
                                    clkVar.b |= 1 << tmkVarD.b();
                                }
                                clkVar.c = Math.max(clkVar.c, tmkVarD.b());
                                xmk.a(clkVar.f, iB, str4, sb2);
                                tmkVarD.c(clkVar, clkVar.d);
                                clkVar.f = i10;
                                iB = xmk.b(i10, str4);
                                level4 = level3;
                                str2 = str5;
                                str3 = str6;
                                i14 = 0;
                            } else {
                                if (i7 - i4 == 0) {
                                    throw at3.a(iB, i4, "missing index", str4);
                                }
                                if (str4.charAt(i4) == '0') {
                                    throw at3.a(iB, i4, "index has leading zero", str4);
                                }
                                i12 = i5 - 1;
                                if (i4 == str4.length()) {
                                    throw at3.c(iB, "unterminated parameter", str4);
                                }
                                i8 = i7 + 2;
                                str4.charAt(i4);
                                i2 = i12;
                            }
                            i4 = i8;
                            i9 = i4 - 1;
                            while (true) {
                                if (i9 < str4.length()) {
                                    throw at3.c(iB, "unterminated parameter", str4);
                                }
                                if (((char) ((str4.charAt(i9) & (-33)) - 65)) < 26) {
                                    break;
                                } else {
                                    i9++;
                                }
                            }
                            cCharAt2 = str4.charAt(i9);
                            if ((cCharAt2 & ' ') == 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            glkVarA = glk.a(i4, i9, str4, z4);
                            flkVarA = flk.a(cCharAt2);
                            i10 = i9 + 1;
                            if (flkVarA != null) {
                                if (glkVarA.e(flkVarA)) {
                                    throw at3.a(iB, i10, "invalid format specifier", str4);
                                }
                                tmkVarD = umk.d(i2, flkVarA, glkVarA);
                            } else if (cCharAt2 != 't') {
                                if (!glkVarA.d(160, false)) {
                                    throw at3.a(iB, i10, "invalid format specification", str4);
                                }
                                i11 = i9 + 2;
                                if (i11 > str4.length()) {
                                    throw at3.b(iB, "truncated format specifier", str4);
                                }
                                rmkVarA = rmk.a(str4.charAt(i10));
                                if (rmkVarA == null) {
                                    throw at3.b(i10, "illegal date/time conversion", str4);
                                }
                                tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                i10 = i11;
                            } else {
                                if (!glkVarA.d(160, false)) {
                                    throw at3.a(iB, i10, "invalid format specification", str4);
                                }
                                i11 = i9 + 2;
                                if (i11 > str4.length()) {
                                    throw at3.b(iB, "truncated format specifier", str4);
                                }
                                rmkVarA = rmk.a(str4.charAt(i10));
                                if (rmkVarA == null) {
                                    throw at3.b(i10, "illegal date/time conversion", str4);
                                }
                                tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                i10 = i11;
                            }
                            if (tmkVarD.b() < 32) {
                                clkVar.b |= 1 << tmkVarD.b();
                            }
                            clkVar.c = Math.max(clkVar.c, tmkVarD.b());
                            xmk.a(clkVar.f, iB, str4, sb2);
                            tmkVarD.c(clkVar, clkVar.d);
                            clkVar.f = i10;
                            iB = xmk.b(i10, str4);
                            level4 = level3;
                            str2 = str5;
                            str3 = str6;
                            i14 = 0;
                        }
                    } else {
                        level2 = level4;
                        if (zlkVar == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            ds.r("cannot get literal argument if a template context exists");
                            return;
                        }
                        objArr = tglVar.g;
                        if (objArr == null) {
                            ds.r("cannot get literal argument before calling log()");
                            return;
                        }
                        sb.append(ilk.a(objArr[0]));
                    }
                    int i16 = ylk.a;
                    hlkVar = new hlk(sb);
                    qlkVar.a(mlkVar, hlkVar);
                    if (hlkVar.b) {
                        sb.append(" ]");
                    }
                }
                string = sb.toString();
            } else {
                int i17 = ylk.a;
                if (tglVar.f == null && qlkVar.b() <= set.size() && set.containsAll(qlkVar.c())) {
                    if (!(tglVar.f == null)) {
                        ds.r("cannot get literal argument if a template context exists");
                        return;
                    }
                    Object[] objArr3 = tglVar.g;
                    if (objArr3 == null) {
                        ds.r("cannot get literal argument before calling log()");
                        return;
                    } else {
                        string = ilk.a(objArr3[0]);
                        level2 = level4;
                    }
                } else {
                    sb = new StringBuilder();
                    okkVar = tglVar.d;
                    if (okkVar != null) {
                        ds.r("cannot request log site information prior to postProcess()");
                        return;
                    }
                    if (bf3.k0(2, okkVar, sb)) {
                        sb.append(' ');
                    }
                    if (z5 || tglVar.f == null) {
                        zlkVar = tglVar.f;
                        if (zlkVar != null) {
                            if (zlkVar != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            str2 = "cannot get arguments unless a template context exists";
                            if (!z3) {
                                ds.r("cannot get arguments unless a template context exists");
                                return;
                            }
                            objArr2 = tglVar.g;
                            str3 = "cannot get arguments before calling log()";
                            if (objArr2 == null) {
                                ds.r("cannot get arguments before calling log()");
                                return;
                            }
                            clkVar = new clk(zlkVar, objArr2, sb);
                            zlk zlkVar4 = clkVar.a;
                            zlkVar4.getClass();
                            wmk wmkVar3 = wmk.b;
                            str4 = zlkVar4.a;
                            iB = xmk.b(0, str4);
                            i = 0;
                            i2 = -1;
                            while (true) {
                                sb2 = clkVar.e;
                                if (iB < 0) {
                                    level2 = level4;
                                    String str11 = str2;
                                    String str12 = str3;
                                    i3 = clkVar.b;
                                    if (((i3 + 1) & i3) == 0 || (clkVar.c > 31 && i3 != -1)) {
                                        throw at3.d(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i3))));
                                    }
                                    xmk.a(clkVar.f, str4.length(), str4, sb2);
                                    if (!(tglVar.f != null)) {
                                        ds.r(str11);
                                        return;
                                    }
                                    Object[] objArr4 = tglVar.g;
                                    if (objArr4 == null) {
                                        ds.r(str12);
                                        return;
                                    } else {
                                        if (objArr4.length <= clkVar.c + 1) {
                                            break;
                                        }
                                        sb2.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                                        break;
                                    }
                                }
                                i4 = iB + 1;
                                i5 = i14;
                                i6 = i4;
                                while (true) {
                                    level3 = level4;
                                    if (i6 >= str4.length()) {
                                        throw at3.c(iB, "unterminated parameter", str4);
                                    }
                                    i4 = i6 + 1;
                                    str5 = str2;
                                    cCharAt = str4.charAt(i6);
                                    i7 = i6;
                                    c = (char) (cCharAt - '0');
                                    str6 = str3;
                                    if (c < '\n') {
                                        i13 = (i5 * 10) + c;
                                        if (i13 >= 1000000) {
                                            throw at3.a(iB, i4, "index too large", str4);
                                        }
                                        i5 = i13;
                                        i6 = i4;
                                        level4 = level3;
                                        str2 = str5;
                                        str3 = str6;
                                    }
                                }
                                if (cCharAt != '$') {
                                    if (cCharAt != '<') {
                                        i2 = i;
                                        i++;
                                    } else {
                                        if (i2 == -1) {
                                            throw at3.a(iB, i4, "invalid relative parameter", str4);
                                        }
                                        if (i4 == str4.length()) {
                                            throw at3.c(iB, "unterminated parameter", str4);
                                        }
                                        i8 = i7 + 2;
                                        str4.charAt(i4);
                                    }
                                    i9 = i4 - 1;
                                    while (true) {
                                        if (i9 < str4.length()) {
                                            throw at3.c(iB, "unterminated parameter", str4);
                                        }
                                        if (((char) ((str4.charAt(i9) & (-33)) - 65)) < 26) {
                                            break;
                                        } else {
                                            i9++;
                                        }
                                    }
                                    cCharAt2 = str4.charAt(i9);
                                    if ((cCharAt2 & ' ') == 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    glkVarA = glk.a(i4, i9, str4, z4);
                                    flkVarA = flk.a(cCharAt2);
                                    i10 = i9 + 1;
                                    if (flkVarA != null) {
                                        if (glkVarA.e(flkVarA)) {
                                            throw at3.a(iB, i10, "invalid format specifier", str4);
                                        }
                                        tmkVarD = umk.d(i2, flkVarA, glkVarA);
                                    } else if (cCharAt2 != 't' || cCharAt2 == 'T') {
                                        if (!glkVarA.d(160, false)) {
                                            throw at3.a(iB, i10, "invalid format specification", str4);
                                        }
                                        i11 = i9 + 2;
                                        if (i11 > str4.length()) {
                                            throw at3.b(iB, "truncated format specifier", str4);
                                        }
                                        rmkVarA = rmk.a(str4.charAt(i10));
                                        if (rmkVarA == null) {
                                            throw at3.b(i10, "illegal date/time conversion", str4);
                                        }
                                        tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                        i10 = i11;
                                    } else {
                                        if (cCharAt2 != 'h' && cCharAt2 != 'H') {
                                            throw at3.a(iB, i10, "invalid format specification", str4);
                                        }
                                        if (!glkVarA.d(160, false)) {
                                            throw at3.a(iB, i10, "invalid format specification", str4);
                                        }
                                        tmkVarD = new vmk(glkVarA, i2);
                                    }
                                    if (tmkVarD.b() < 32) {
                                        clkVar.b |= 1 << tmkVarD.b();
                                    }
                                    clkVar.c = Math.max(clkVar.c, tmkVarD.b());
                                    xmk.a(clkVar.f, iB, str4, sb2);
                                    tmkVarD.c(clkVar, clkVar.d);
                                    clkVar.f = i10;
                                    iB = xmk.b(i10, str4);
                                    level4 = level3;
                                    str2 = str5;
                                    str3 = str6;
                                    i14 = 0;
                                } else {
                                    if (i7 - i4 == 0) {
                                        throw at3.a(iB, i4, "missing index", str4);
                                    }
                                    if (str4.charAt(i4) == '0') {
                                        throw at3.a(iB, i4, "index has leading zero", str4);
                                    }
                                    i12 = i5 - 1;
                                    if (i4 == str4.length()) {
                                        throw at3.c(iB, "unterminated parameter", str4);
                                    }
                                    i8 = i7 + 2;
                                    str4.charAt(i4);
                                    i2 = i12;
                                }
                                i4 = i8;
                                i9 = i4 - 1;
                                while (true) {
                                    if (i9 < str4.length()) {
                                        throw at3.c(iB, "unterminated parameter", str4);
                                    }
                                    if (((char) ((str4.charAt(i9) & (-33)) - 65)) < 26) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                                cCharAt2 = str4.charAt(i9);
                                if ((cCharAt2 & ' ') == 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                glkVarA = glk.a(i4, i9, str4, z4);
                                flkVarA = flk.a(cCharAt2);
                                i10 = i9 + 1;
                                if (flkVarA != null) {
                                    if (glkVarA.e(flkVarA)) {
                                        throw at3.a(iB, i10, "invalid format specifier", str4);
                                    }
                                    tmkVarD = umk.d(i2, flkVarA, glkVarA);
                                } else if (cCharAt2 != 't') {
                                    if (!glkVarA.d(160, false)) {
                                        throw at3.a(iB, i10, "invalid format specification", str4);
                                    }
                                    i11 = i9 + 2;
                                    if (i11 > str4.length()) {
                                        throw at3.b(iB, "truncated format specifier", str4);
                                    }
                                    rmkVarA = rmk.a(str4.charAt(i10));
                                    if (rmkVarA == null) {
                                        throw at3.b(i10, "illegal date/time conversion", str4);
                                    }
                                    tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                    i10 = i11;
                                } else {
                                    if (!glkVarA.d(160, false)) {
                                        throw at3.a(iB, i10, "invalid format specification", str4);
                                    }
                                    i11 = i9 + 2;
                                    if (i11 > str4.length()) {
                                        throw at3.b(iB, "truncated format specifier", str4);
                                    }
                                    rmkVarA = rmk.a(str4.charAt(i10));
                                    if (rmkVarA == null) {
                                        throw at3.b(i10, "illegal date/time conversion", str4);
                                    }
                                    tmkVarD = smk.d(i2, glkVarA, rmkVarA);
                                    i10 = i11;
                                }
                                if (tmkVarD.b() < 32) {
                                    clkVar.b |= 1 << tmkVarD.b();
                                }
                                clkVar.c = Math.max(clkVar.c, tmkVarD.b());
                                xmk.a(clkVar.f, iB, str4, sb2);
                                tmkVarD.c(clkVar, clkVar.d);
                                clkVar.f = i10;
                                iB = xmk.b(i10, str4);
                                level4 = level3;
                                str2 = str5;
                                str3 = str6;
                                i14 = 0;
                            }
                        } else {
                            level2 = level4;
                            if (zlkVar == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                ds.r("cannot get literal argument if a template context exists");
                                return;
                            }
                            objArr = tglVar.g;
                            if (objArr == null) {
                                ds.r("cannot get literal argument before calling log()");
                                return;
                            }
                            sb.append(ilk.a(objArr[0]));
                        }
                        int i18 = ylk.a;
                        hlkVar = new hlk(sb);
                        qlkVar.a(mlkVar, hlkVar);
                        if (hlkVar.b) {
                            sb.append(" ]");
                        }
                    } else {
                        sb.append("(REDACTED) ");
                        sb.append(tglVar.f.a);
                        level2 = level4;
                    }
                    string = sb.toString();
                }
            }
            Throwable th = (Throwable) tglVar.d().p0(xgl.a);
            int iY = bv3.Y(level2);
            if (iY == 2) {
                Log.v(str, string, th);
                return;
            }
            if (iY == 3) {
                Log.d(str, string, th);
                return;
            }
            if (iY == 4) {
                Log.i(str, string, th);
            } else if (iY != 5) {
                Log.e(str, string, th);
            } else {
                Log.w(str, string, th);
            }
        }
    }

    @Override // defpackage.znk
    public final boolean E(Level level) {
        int iY = bv3.Y(level);
        return Log.isLoggable(this.t, iY) || Log.isLoggable("all", iY);
    }

    @Override // defpackage.znk
    public final void G(tgl tglVar) {
        a0(tglVar, this.t, this.u, this.v, this.w);
    }
}
