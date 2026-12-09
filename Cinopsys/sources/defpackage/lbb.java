package defpackage;

import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lbb implements cla, imc {
    public static final char[] v = {'+'};
    public static final char[] w = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final /* synthetic */ byte q;
    public boolean t;
    public final Object u;

    public lbb(String str, boolean z) {
        this.q = (byte) 0;
        if (str.matches(".*[0-9A-Za-z].*")) {
            ds.i("Alphanumeric ASCII characters are always 'safe' and should not be escaped.");
            throw null;
        }
        if (z && str.contains(" ")) {
            ds.i("plusForSpace cannot be specified when space is a 'safe' character");
            throw null;
        }
        if (str.contains("%")) {
            ds.i("The '%' character cannot be specified as 'safe'");
            throw null;
        }
        this.t = z;
        char[] charArray = str.toCharArray();
        int iMax = 122;
        for (char c : charArray) {
            iMax = Math.max((int) c, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (int i = 48; i <= 57; i++) {
            zArr[i] = true;
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 97; i3 <= 122; i3++) {
            zArr[i3] = true;
        }
        for (char c2 : charArray) {
            zArr[c2] = true;
        }
        this.u = zArr;
    }

    @Override // defpackage.imc
    public final void a(hmc hmcVar, int i) {
        StringBuilder sb = (StringBuilder) this.u;
        if (this.t) {
            this.t = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final scd b() {
        return new scd((ArrayList) this.u, this.t);
    }

    public final String c(String str) {
        int i;
        char[] cArr;
        boolean[] zArr = (boolean[]) this.u;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                int length2 = str.length();
                char[] cArr2 = (char[]) zib.a.get();
                int i3 = 0;
                int length3 = 0;
                while (i2 < length2) {
                    if (i2 >= length2) {
                        ds.l("Index exceeds specified range");
                        return null;
                    }
                    int i4 = i2 + 1;
                    char cCharAt2 = str.charAt(i2);
                    int codePoint = cCharAt2;
                    if (cCharAt2 >= 55296) {
                        codePoint = cCharAt2;
                        if (cCharAt2 <= 57343) {
                            if (cCharAt2 > 56319) {
                                throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt2 + "' with value " + ((int) cCharAt2) + " at index " + i2);
                            }
                            if (i4 == length2) {
                                codePoint = -cCharAt2;
                            } else {
                                char cCharAt3 = str.charAt(i4);
                                if (!Character.isLowSurrogate(cCharAt3)) {
                                    throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i4);
                                }
                                codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            }
                        }
                    }
                    if (codePoint < 0) {
                        ds.i("Trailing high surrogate at end of input");
                        return null;
                    }
                    if (codePoint >= zArr.length || !zArr[codePoint]) {
                        if (codePoint == 32 && this.t) {
                            cArr = v;
                        } else {
                            char[] cArr3 = w;
                            if (codePoint <= 127) {
                                cArr = new char[]{'%', cArr3[codePoint >>> 4], cArr3[codePoint & 15]};
                            } else {
                                i = 1;
                                if (codePoint <= 2047) {
                                    cArr = new char[]{'%', cArr3[(codePoint >>> 10) | 12], cArr3[(codePoint >>> 6) & 15], '%', cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                                } else if (codePoint <= 65535) {
                                    cArr = new char[]{'%', 'E', cArr3[codePoint >>> 12], '%', cArr3[((codePoint >>> 10) & 3) | 8], cArr3[(codePoint >>> 6) & 15], '%', cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                                } else {
                                    if (codePoint > 1114111) {
                                        ds.i(bjb.C(codePoint, "Invalid unicode character value "));
                                        return null;
                                    }
                                    cArr = new char[]{'%', 'F', cArr3[(codePoint >>> 18) & 7], '%', cArr3[((codePoint >>> 16) & 3) | 8], cArr3[(codePoint >>> 12) & 15], '%', cArr3[((codePoint >>> 10) & 3) | 8], cArr3[(codePoint >>> 6) & 15], '%', cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                                }
                            }
                        }
                        i = 1;
                    } else {
                        i = 1;
                        cArr = null;
                    }
                    int i5 = (Character.isSupplementaryCodePoint(codePoint) ? 2 : i) + i2;
                    if (cArr != null) {
                        int i6 = i2 - i3;
                        int i7 = length3 + i6;
                        int length4 = cArr.length + i7;
                        if (cArr2.length < length4) {
                            char[] cArr4 = new char[((length4 + length2) - i2) + 32];
                            if (length3 > 0) {
                                System.arraycopy(cArr2, 0, cArr4, 0, length3);
                            }
                            cArr2 = cArr4;
                        }
                        if (i6 > 0) {
                            str.getChars(i3, i2, cArr2, length3);
                            length3 = i7;
                        }
                        if (cArr.length > 0) {
                            System.arraycopy(cArr, 0, cArr2, length3, cArr.length);
                            length3 += cArr.length;
                        }
                        i3 = i5;
                    }
                    i2 = i5;
                    while (i2 < length2) {
                        char cCharAt4 = str.charAt(i2);
                        if (cCharAt4 >= zArr.length || !zArr[cCharAt4]) {
                            break;
                        }
                        i2++;
                    }
                }
                int i8 = length2 - i3;
                if (i8 > 0) {
                    int i9 = i8 + length3;
                    if (cArr2.length < i9) {
                        char[] cArr5 = new char[i9];
                        if (length3 > 0) {
                            System.arraycopy(cArr2, 0, cArr5, 0, length3);
                        }
                        cArr2 = cArr5;
                    }
                    str.getChars(i3, length2, cArr2, length3);
                    length3 = i9;
                }
                return new String(cArr2, 0, length3);
            }
            i2++;
        }
        return str;
    }

    public final void d() {
        this.t = true;
    }

    @Override // defpackage.cla
    public final void m(Object obj) {
        this.t = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((vmb) this.u).t;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    public final String toString() {
        switch (this.q) {
            case 3:
                return ((vmb) this.u).toString();
            default:
                return super.toString();
        }
    }

    public lbb(s3h s3hVar, boolean z) {
        this.q = (byte) 6;
        this.u = s3hVar;
        this.t = z;
    }

    public lbb(byte b) {
        this.q = b;
        switch (b) {
            case 5:
                this.u = new ArrayList();
                this.t = false;
                break;
            default:
                this.u = new Object();
                break;
        }
    }

    public lbb(fi2 fi2Var) {
        this.q = (byte) 1;
        this.u = fi2Var;
    }

    public lbb(kjk kjkVar, vmb vmbVar) {
        this.q = (byte) 3;
        this.t = false;
        this.u = vmbVar;
    }

    public lbb(StringBuilder sb) {
        this.q = (byte) 4;
        this.u = sb;
        this.t = true;
    }
}
