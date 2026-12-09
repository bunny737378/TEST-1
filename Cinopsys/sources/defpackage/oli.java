package defpackage;

import java.nio.charset.CharacterCodingException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class oli {
    public static final List a = bn1.N("");

    public static final int a(int i, int i2, String str) {
        boolean z = false;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int b(nli nliVar, String str, int i, int i2) {
        int i3;
        x3b x3bVarA0;
        int i4 = i + 1;
        if (i4 == i2) {
            nliVar.b = true;
            return i2;
        }
        int iT0 = xcg.T0(str, '#', i4, 4);
        Integer numValueOf = Integer.valueOf(iT0);
        if (iT0 <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i2 = numValueOf.intValue();
        }
        String strSubstring = str.substring(i4, i2);
        if (strSubstring.length() - 1 < 0) {
            x3b.b.getClass();
            x3bVarA0 = w3b.b;
        } else {
            w3b w3bVar = x3b.b;
            ra6 ra6Var = new ra6((byte) 1);
            int length = strSubstring.length() - 1;
            int i5 = 0;
            int i6 = -1;
            if (length >= 0) {
                int i7 = 0;
                i3 = 0;
                int i8 = -1;
                while (true) {
                    if (i5 != 1000) {
                        char cCharAt = strSubstring.charAt(i7);
                        if (cCharAt == '&') {
                            ick.u(ra6Var, strSubstring, i3, i8, i7);
                            i3 = i7 + 1;
                            i5++;
                            i8 = -1;
                        } else if (cCharAt == '=' && i8 == -1) {
                            i8 = i7;
                        }
                        if (i7 != length) {
                            i7++;
                        } else {
                            i6 = i8;
                        }
                    }
                    x3bVarA0 = ra6Var.a0();
                }
            } else {
                i3 = 0;
            }
            if (i5 != 1000) {
                ick.u(ra6Var, strSubstring, i3, i6, strSubstring.length());
            }
            x3bVarA0 = ra6Var.a0();
        }
        x3bVarA0.b(new m0(nliVar, (byte) 13));
        return i2;
    }

    public static final void c(nli nliVar, String str) {
        str.getClass();
        if (xcg.X0(str)) {
            return;
        }
        try {
            d(nliVar, str);
        } catch (Throwable th) {
            throw new uh2(str, th, (byte) 8);
        }
    }

    public static final void d(nli nliVar, String str) throws CharacterCodingException {
        int i;
        int i2;
        int i3;
        int iB;
        int iIntValue;
        str.getClass();
        int length = str.length();
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                i4 = -1;
                break;
            } else if (!jn4.P(str.charAt(i4))) {
                break;
            } else {
                i4++;
            }
        }
        int length2 = str.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i5 = length2 - 1;
            if (!jn4.P(str.charAt(length2))) {
                break;
            }
            if (i5 < 0) {
                length2 = -1;
                break;
            }
            length2 = i5;
        }
        int i6 = length2 + 1;
        char cCharAt = str.charAt(i4);
        char c = 'A';
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i = i4;
            i2 = i;
        } else {
            i = i4;
            i2 = -1;
        }
        while (true) {
            if (i < i6) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == ':') {
                    if (i2 == -1) {
                        i3 = i - i4;
                        break;
                    } else {
                        ds.i(bjb.C(i2, "Illegal character in scheme at position "));
                        return;
                    }
                }
                if (cCharAt2 != '#' && cCharAt2 != '/' && cCharAt2 != '?') {
                    if (i2 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                        i2 = i;
                    }
                    i++;
                }
            }
            i3 = -1;
            break;
        }
        if (i3 > 0) {
            String strSubstring = str.substring(i4, i4 + i3);
            pli pliVar = pli.u;
            int length3 = strSubstring.length();
            int i7 = 0;
            while (true) {
                if (i7 >= length3) {
                    i7 = -1;
                    break;
                }
                char cCharAt3 = strSubstring.charAt(i7);
                if ((('A' > cCharAt3 || cCharAt3 >= '[') ? (cCharAt3 < 0 || cCharAt3 >= 128) ? Character.toLowerCase(cCharAt3) : cCharAt3 : (char) (cCharAt3 + ' ')) != cCharAt3) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                StringBuilder sb = new StringBuilder(strSubstring.length());
                sb.append((CharSequence) strSubstring, 0, i7);
                int length4 = strSubstring.length() - 1;
                if (i7 <= length4) {
                    while (true) {
                        char cCharAt4 = strSubstring.charAt(i7);
                        if (c <= cCharAt4 && cCharAt4 < '[') {
                            cCharAt4 = (char) (cCharAt4 + ' ');
                        } else if (cCharAt4 < 0 || cCharAt4 >= 128) {
                            cCharAt4 = Character.toLowerCase(cCharAt4);
                        }
                        sb.append(cCharAt4);
                        if (i7 == length4) {
                            break;
                        }
                        i7++;
                        c = 'A';
                    }
                }
                strSubstring = sb.toString();
            }
            pli pliVar2 = (pli) pli.v.get(strSubstring);
            if (pliVar2 == null) {
                pliVar2 = new pli(strSubstring, 0);
            }
            nliVar.d = pliVar2;
            i4 += i3 + 1;
        }
        if (nliVar.d().q.equals("data")) {
            nliVar.a = str.substring(i4, i6);
            return;
        }
        int i8 = 0;
        while (true) {
            iB = i4 + i8;
            if (iB >= i6 || str.charAt(iB) != '/') {
                break;
            } else {
                i8++;
            }
        }
        if (nliVar.d().q.equals("file")) {
            if (i8 == 1) {
                nliVar.a = "";
            } else if (i8 == 2) {
                int iW0 = xcg.W0(str, v76.e0("/?#"), iB, 4);
                Integer numValueOf = Integer.valueOf(iW0);
                if (iB > iW0 || iW0 >= i6) {
                    numValueOf = null;
                }
                int iIntValue2 = numValueOf != null ? numValueOf.intValue() : i6;
                nliVar.a = str.substring(iB, iIntValue2);
                iB = iIntValue2;
            } else {
                if (i8 != 3) {
                    ds.i("Invalid file url: ".concat(str));
                    return;
                }
                nliVar.a = "";
            }
            int iW1 = xcg.W0(str, v76.e0("?#"), iB, 4);
            Integer numValueOf2 = iW1 >= 0 ? Integer.valueOf(iW1) : null;
            int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : i6;
            String strG = cj2.g(1, str.substring(iB, iIntValue3));
            if (i8 == 3) {
                strG = "/".concat(strG);
            }
            bf3.e0(nliVar, strG);
            if (iIntValue3 < i6 && str.charAt(iIntValue3) == '?') {
                iIntValue3 = b(nliVar, str, iIntValue3, i6);
            }
            if (iIntValue3 >= i6 || str.charAt(iIntValue3) != '#') {
                return;
            }
            nliVar.g = str.substring(iIntValue3 + 1, i6);
            return;
        }
        if (nliVar.d().q.equals("mailto")) {
            if (i8 != 0) {
                ds.i("Failed requirement.");
                return;
            }
            int iU0 = xcg.U0(str, "@", iB, false, 4);
            if (iU0 == -1) {
                ds.i(lra.p("Invalid mailto url: ", str, ", it should contain '@'."));
                return;
            }
            String strD = cj2.d(str.substring(iB, iU0));
            nliVar.e = strD != null ? cj2.f(strD, false) : null;
            nliVar.a = str.substring(iU0 + 1, i6);
            return;
        }
        if (nliVar.d().q.equals("about")) {
            if (i8 == 0) {
                nliVar.a = str.substring(iB, i6);
                return;
            } else {
                ds.i("Failed requirement.");
                return;
            }
        }
        if (nliVar.d().q.equals("tel")) {
            if (i8 == 0) {
                nliVar.a = str.substring(iB, i6);
                return;
            } else {
                ds.i("Failed requirement.");
                return;
            }
        }
        if (i8 >= 2) {
            while (true) {
                int iW2 = xcg.W0(str, v76.e0("@/\\?#"), iB, 4);
                Integer numValueOf3 = Integer.valueOf(iW2);
                if (iW2 <= 0) {
                    numValueOf3 = null;
                }
                iIntValue = numValueOf3 != null ? numValueOf3.intValue() : i6;
                if (iIntValue >= i6 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iA = a(iB, iIntValue, str);
                if (iA != -1) {
                    nliVar.e = str.substring(iB, iA);
                    nliVar.f = str.substring(iA + 1, iIntValue);
                } else {
                    nliVar.e = str.substring(iB, iIntValue);
                }
                iB = iIntValue + 1;
            }
            int iA2 = a(iB, iIntValue, str);
            Integer numValueOf4 = Integer.valueOf(iA2);
            if (iA2 <= 0) {
                numValueOf4 = null;
            }
            int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : iIntValue;
            String strSubstring2 = str.substring(iB, iIntValue4);
            for (int i9 = 0; i9 < strSubstring2.length(); i9++) {
                if (jn4.P(strSubstring2.charAt(i9))) {
                    ds.g(bjb.h('\"', "Host cannot contain whitespace characters: \"", strSubstring2));
                    return;
                }
            }
            nliVar.a = strSubstring2;
            int i10 = iIntValue4 + 1;
            nliVar.e(i10 < iIntValue ? Integer.parseInt(str.substring(i10, iIntValue)) : 0);
            iB = iIntValue;
        }
        List list = a;
        mp4 mp4Var = mp4.q;
        if (iB >= i6) {
            if (str.charAt(length2) != '/') {
                list = mp4Var;
            }
            list.getClass();
            nliVar.h = list;
            return;
        }
        int iW3 = xcg.W0(str, v76.e0("?#"), iB, 4);
        Integer numValueOf5 = iW3 >= 0 ? Integer.valueOf(iW3) : null;
        int iIntValue5 = numValueOf5 != null ? numValueOf5.intValue() : i6;
        if (iIntValue5 > iB) {
            nliVar.h = i8 == 0 ? ql2.H0(nliVar.h) : mp4Var;
            String strG2 = cj2.g(1, str.substring(iB, iIntValue5));
            List list2 = (nliVar.h.size() == 1 && ((CharSequence) ql2.K0(nliVar.h)).length() == 0) ? mp4Var : nliVar.h;
            List listL1 = strG2.equals("/") ? list : xcg.l1(strG2, new char[]{'/'}, 6);
            if (i8 != 1) {
                list = mp4Var;
            }
            nliVar.h = ql2.f1(list2, ql2.f1(list, listL1));
            iB = iIntValue5;
        } else if (i8 == 0 && nliVar.h.isEmpty() && str.charAt(iB) == '?') {
            list.getClass();
            nliVar.h = list;
        } else if (i8 > 0) {
            nliVar.h = mp4Var;
        }
        if (iB < i6 && str.charAt(iB) == '?') {
            iB = b(nliVar, str, iB, i6);
        }
        if (iB >= i6 || str.charAt(iB) != '#') {
            return;
        }
        nliVar.g = str.substring(iB + 1, i6);
    }
}
